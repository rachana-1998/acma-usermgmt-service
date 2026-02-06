package com.acma.properties.controller;


import com.acma.properties.bean.UserBean;
import com.acma.properties.exception.UserException;
import com.acma.properties.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
public class UsersController {
    private final String bearerPrefix = "bearer";
    private final UserService userService;
    private final HttpServletRequest request;

    public UsersController(UserService userService, HttpServletRequest request) {
        this.userService = userService;
        this.request = request;
    }

    @GetMapping("/users")
    @Operation(
         description = "getAllUser",security = @SecurityRequirement(name = "bearerAuth")
    )
    public ResponseEntity<List<UserBean>> getAllUsers() throws UserException {
        log.info("UsersController::getAllUsers");
        String bearerToken = request.getHeader("Authorization");
        log.info("UsersController::getAllUsers bearerToken={}", bearerToken);
        if (StringUtils.hasText(bearerToken) && (StringUtils.hasText(bearerPrefix)) ){
            bearerToken = StringUtils.replace(bearerToken, bearerPrefix, "");

        }
        log.info("UsersController::getAllUsers bearerToken={}", bearerToken);
        List<UserBean> userBeanList = userService.getAllUsers(bearerToken);
        return new ResponseEntity<>(userBeanList, HttpStatus.OK);
        // need to implement sorting and pagination
        // how to do api versioning
    }


    @GetMapping("/users/owners/{groupId}")
    @Operation(description = "getAllPropertyOwner" , security = @SecurityRequirement(name = "bearerAuth"))
    public ResponseEntity<List<UserBean>> getAllPropertyOwner(@PathVariable("groupId") String groupId) {
        log.info("UsersController::getAllPropertyOwner username={}", groupId);
        String bearerToken = request.getHeader("Authorization");
        log.info("UsersController::getAllPropertyOwner bearerToken={}", bearerToken);
        if(StringUtils.hasText(bearerToken) && (StringUtils.hasText(bearerPrefix)) ){
            bearerToken = StringUtils.replace(bearerToken, bearerPrefix, "");
        }
        List<UserBean> userBeanList=userService.getAllUsersOFGroup(groupId,bearerToken);
        return ResponseEntity.ok(userBeanList);

    }

    @GetMapping("/users/agents/{groupId}")
    @Operation(description = "getAllAgents", security = @SecurityRequirement(name="bearerAuth"))
    public ResponseEntity<List<UserBean>> getAllAgents(@PathVariable("groupId") String groupId) {
        log.info("UsersController::getAllAgents username={}", groupId);
        String bearerToken = request.getHeader("Authorization");
        log.info("UsersController::getAllAgents bearerToken={}", bearerToken);
        if(StringUtils.hasText(bearerToken) && (StringUtils.hasText(bearerPrefix)) ){
            bearerToken = StringUtils.replace(bearerToken, bearerPrefix, "");
        }
        List<UserBean> userBeanList=userService.getAllUsersOFGroup(groupId,bearerToken);
        return ResponseEntity.ok(userBeanList);
    }

    @GetMapping("/users/brokers/{groupId}")
    @Operation(description = "getAllBrokers",security = @SecurityRequirement(name="bearerAuth"))
    public ResponseEntity<List<UserBean>> getAllBrokers(@PathVariable("groupId") String groupId) {
        log.info("UsersController::getAllBrokers username={}", groupId);
        String bearerToken = request.getHeader("Authorization");
        log.info("UsersController::getAllBrokers bearerToken={}", bearerToken);
        if(StringUtils.hasText(bearerToken) && (StringUtils.hasText(bearerPrefix)) ){
            bearerToken = StringUtils.replace(bearerToken, bearerPrefix, "");
        }
        List<UserBean>userBeanList=userService.getAllUsersOFGroup(groupId,bearerToken);

        return ResponseEntity.ok(userBeanList);
    }

    @GetMapping("/users/{usersId}")
    public ResponseEntity<UserBean> getUserByUsersId(@PathVariable("usersId") String usersId) {
        log.info("UsersController:getUserByUsersId usersId={}", usersId);
        String bearerToken = request.getHeader("Authorization");
        log.info("bearer token is {}", bearerToken);
        if(StringUtils.hasText(bearerToken) && (StringUtils.hasText(bearerPrefix)) ){
            bearerToken= StringUtils.replace(bearerToken, bearerPrefix, "");
        }
        UserBean userBean=userService.getUserByUserId(bearerToken,usersId);
        return new ResponseEntity<>(userBean, HttpStatus.OK);
    }

    @PostMapping("/users")
    @Operation(
            description = "createUser",security = @SecurityRequirement(name = "bearerAuth")
    )
    public ResponseEntity<UserBean> createUsers(@Valid  @RequestBody UserBean user) {
        log.info("UsersController::createUsers");
        String bearerToken = request.getHeader("Authorization");
        log.info("bearerToken={}", bearerToken);
        if (StringUtils.hasText(bearerToken) && (StringUtils.hasText(bearerPrefix)) ){
            bearerToken = StringUtils.replace(bearerToken, bearerPrefix, "");

        }
        log.info("bearer token is {}" + bearerToken);
       UserBean userBean= userService.createUser(user, bearerToken);
        return new ResponseEntity<>(userBean, HttpStatus.CREATED);
    }

    @DeleteMapping("/users/{usersId}")
    @Operation(description = "deleteUsers",security = @SecurityRequirement(name = "bearerAuth"))
    public boolean deleteUsers(@PathVariable("usersId") String usersId) {
        log.info("UsersController::deleteUsers");
        String bearerToken = request.getHeader("Authorization");
        log.info("bearer token is {}", bearerToken);
        if (StringUtils.hasText(bearerToken) && (StringUtils.hasText(bearerPrefix)) ){
            bearerToken = StringUtils.replace(bearerToken, bearerPrefix, "");
        }
        log.info("bearer token is {}"+bearerToken);
        boolean isDeleted =userService.deleteUserByUserId(bearerToken,usersId);
        return isDeleted;
    }
}
