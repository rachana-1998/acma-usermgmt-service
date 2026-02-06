package com.acma.properties.outbound;

import com.acma.properties.exception.UserException;
import com.acma.properties.model.UserResponse;
import com.acma.properties.model.Users;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;


@Slf4j
@Component
public class AcmaUsersOutBoundApi {


    private final RestTemplate restTemplate;

    public AcmaUsersOutBoundApi(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Value("${acma.iam.userApi}")
    private String acmaUsersApiUrl;

    @Value("${acma.iam.groupsApi}")
    private String acmaGroupsApiUrl;

    @Value("${acma.iam.groups.property_owners}")
    private String propertyOwnersGroupId;


    public List<Users> getAllUsersOFGroup(String groupId, String accessToken) throws
            RestClientException, UserException {
       String acma_groups_api_url = acmaGroupsApiUrl + "/" + groupId + "/" + "members";
        log.info("iam users api", acma_groups_api_url);
        HttpEntity<String> requestBody = AcmaUsersOutBoundApi.getRequestEntity(accessToken);

        try {
            ResponseEntity<List<Users>> responseEntity =
                    restTemplate.exchange(acma_groups_api_url, HttpMethod.GET, requestBody, new ParameterizedTypeReference<List<Users>>() {
                    });
            log.info("responseEntity", responseEntity.getStatusCode().value());
            if (HttpStatus.OK.value() == responseEntity.getStatusCode().value()) {
                List<Users> usersList =  responseEntity.getBody();

                log.info("count of users", usersList.size());

                return usersList;
            } else {
                throw new UserException(responseEntity.getBody().toString() , responseEntity.getStatusCode().value());
            }
        } catch (Exception e) {
            throw new UserException(e.getLocalizedMessage() ,HttpStatus.INTERNAL_SERVER_ERROR.value());
        }

    }

    public List<Users> getAllUsers(String accessToken) throws UserException {

        log.info("i am groups api", acmaGroupsApiUrl);
        HttpEntity<String> requestBody = AcmaUsersOutBoundApi.getRequestEntity(accessToken);

        try {

            ResponseEntity<List<Users>> responseEntity = restTemplate.exchange(acmaGroupsApiUrl, HttpMethod.GET, requestBody, new ParameterizedTypeReference<List<Users>>() {
            });
            log.info("responseEntity", responseEntity.getStatusCode().value());
            if (responseEntity.getStatusCode().value() == HttpStatus.OK.value()) {
                List<Users> usersRepList =  responseEntity.getBody();

                log.info("count of groups", usersRepList.size());

                return usersRepList;

            } else {

                throw new UserException(responseEntity.getBody().toString(), responseEntity.getStatusCode().value());
            }

        } catch (RuntimeException e) {
            e.printStackTrace();
            log.error("exception ", e.getLocalizedMessage());
            throw new UserException(e.getLocalizedMessage(),HttpStatus.INTERNAL_SERVER_ERROR.value());
        }


    }


    public Users createUser(Users users, String accessToken) throws UserException {
        HttpEntity<String> requestBody = AcmaUsersOutBoundApi.getRequestEntity(accessToken);

        try {
            ResponseEntity<List<Users>> responseEntity = restTemplate.postForEntity(acmaUsersApiUrl, requestBody, null);
            log.info(" API responce code is ", responseEntity.getStatusCode().value());
            if (HttpStatus.OK.value() == responseEntity.getStatusCode().value()) {
                HttpHeaders headers = responseEntity.getHeaders();
                if (headers.containsKey("Location")) {
                    String locationHeader = headers.getFirst("Location");
                    log.info("locationHeader", locationHeader);
                    String userId = locationHeader.replace(acmaUsersApiUrl, "");
                    log.info("uswer id from the location header ", userId);

                    String groupId = null;
                    if (StringUtils.hasLength(users.getGroupId())) {
                        groupId = propertyOwnersGroupId;
                    } else {
                        groupId = users.getGroupId();
                    }
                    boolean isGroupProvisioned = provisioningUserUnderGroup(userId, groupId, accessToken);
                    if (isGroupProvisioned) {
                        users.setGroupId(groupId);
                        users.setId(userId);

                    } else {
                        //delete user
                    }

                }
            } else {
                throw new UserException(responseEntity.getBody().toString(), responseEntity.getStatusCode().value());
            }
        } catch (RuntimeException e) {
            throw new UserException(e.getLocalizedMessage(),HttpStatus.INTERNAL_SERVER_ERROR.value());
        }

        return users;
    }

    public boolean provisioningUserUnderGroup(String userId, String groupId, String acessToken) {
        String provisioningapi = acmaUsersApiUrl + "/" + userId + "/groups" + groupId;
        HttpEntity<String> requestBody = AcmaUsersOutBoundApi.getRequestEntity(acessToken);

        boolean groupProvisioned = false;
        Map<String, String> param = new HashMap<>();
        try {
            ResponseEntity responseEntity = restTemplate.exchange(provisioningapi, HttpMethod.PUT, requestBody, RequestEntity.class, param);
            if (HttpStatus.NO_CONTENT.value() == responseEntity.getStatusCode().value()) {
                groupProvisioned = true;
            } else {
                throw new RuntimeException("HttpStatusCode" + responseEntity.getStatusCode().value());
            }
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }

        return groupProvisioned;

    }

    public boolean deprovisioningUserUnderGroup(String userId, String groupId, String acessToken) {
        String deprovisioningapi = acmaUsersApiUrl + "/" + userId + "/groups" + groupId;
        HttpEntity<String> requestBody = AcmaUsersOutBoundApi.getRequestEntity(acessToken);
        boolean groupdeProvisioned = false;
        Map<String, String> param = new HashMap<>();
        try {
            ResponseEntity responseEntity = restTemplate.exchange(deprovisioningapi, HttpMethod.DELETE, requestBody, RequestEntity.class, param);
            if (HttpStatus.NO_CONTENT.value() == responseEntity.getStatusCode().value()) {
                groupdeProvisioned = true;
            } else {
                throw new RuntimeException("HttpStatusCode" + responseEntity.getStatusCode().value());
            }
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
        return groupdeProvisioned;

    }

    public Users getUserByUserId(String accessToken, String userId) {
        log.info("get user by id:: UserId is {}", userId);
        String getapi = acmaUsersApiUrl + "/" + userId + "/users/" + userId;
        log.info("get user by id:: getapi is {}", getapi);
        HttpEntity<String> requestBody = AcmaUsersOutBoundApi.getRequestEntity(accessToken);
        try {
            ResponseEntity<?> responseEntity = restTemplate.exchange(getapi, HttpMethod.GET, requestBody, Users.class);
            log.info("getUserByUserId()::Response code is{}", responseEntity.getStatusCode().value());
            if (HttpStatus.OK.value() == responseEntity.getStatusCode().value()) {
                return (Users) responseEntity.getBody();
            } else {
                throw new RuntimeException("HttpStatusCode" + responseEntity.getStatusCode().value());
            }
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }

    }

    public boolean deleteUserByUserId(String accessToken, String userId) {
        log.info("delete user by id:: userId is {}", userId);
        String deleteapi = acmaUsersApiUrl + "/" + userId + "/users/" + userId;
        log.info("delete user by id:: deleteapi is {}", deleteapi);
        boolean isdeleteduser = false;
        HttpEntity<String> requestBody = AcmaUsersOutBoundApi.getRequestEntity(accessToken);
        try {
            ResponseEntity responseEntity = restTemplate.exchange(deleteapi, HttpMethod.DELETE, requestBody, RequestEntity.class);
            if (HttpStatus.NO_CONTENT.value() == responseEntity.getStatusCode().value()) {
                isdeleteduser = true;
            } else {
                throw new RuntimeException("HttpStatusCode" + responseEntity.getStatusCode().value());
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return isdeleteduser;
    }


    private static HttpEntity<String> getRequestEntity(String accessToken) {
        MultiValueMap<String, String> headerMap = new LinkedMultiValueMap<>();
        headerMap.add("Authorization", "Bearer " + accessToken);
        headerMap.add("Content-Type", MediaType.APPLICATION_JSON_VALUE);
        HttpEntity<String> requestBody = new HttpEntity<>(headerMap);
        return requestBody;
    }


}