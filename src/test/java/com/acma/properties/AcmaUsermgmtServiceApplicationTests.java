package com.acma.properties;

import com.acma.properties.exception.UserException;
import com.acma.properties.model.Users;
import com.acma.properties.outbound.AcmaUsersOutBoundApi;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.assertj.core.util.DateUtil;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.net.URISyntaxException;
import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@SpringBootTest
class AcmaUsermgmtServiceApplicationTests {
    String accessToken = "";
   static Users newUser = null;
    String propertyOwnerGroupId = "";

    @Test
    void contextLoads() {

        accessToken = "";
    }

    @Autowired
    private AcmaUsersOutBoundApi usersAPI;


    @BeforeAll
    public static void init() {
        newUser=new Users();
        newUser.setEmail("rachana@gmail.com");
        newUser.setFirstName("Rachana");
        newUser.setLastName("Rachana");
        newUser.setUsername("rachana123");
        String propertyOwnerGroupId = "";
        String accessToken = "";


    }

    @Test
    @Order(1)
    public void testPropertyOwner() throws UserException {
        String userName = newUser.getUsername();
        String email = newUser.getEmail();
        userName = userName + DateUtil.now().getTime();
        email = email + DateUtil.now().getTime();
        newUser.setUsername(userName);
        newUser.setEmail(email);
        newUser = usersAPI.createUser(newUser, accessToken);

        assertThat(newUser);
        assertThat(newUser.getEmail());
        assertThat(newUser.getGroupId());

    }

    @Test
    @Order(2)
    public void testCreateBrokerUsers() throws UserException {
        String userName = newUser.getUsername();
        String email = newUser.getEmail();
        userName = userName + DateUtil.now().getTime();
        email = email + DateUtil.now().getTime();
        newUser.setUsername(userName);
        newUser.setEmail(email);
        newUser = usersAPI.createUser(newUser, accessToken);

        assertThat(newUser);
        assertThat(newUser.getEmail());
        assertThat(newUser.getGroupId());
    }

    @Test
    @Order(3)
    public void testCreateAgentsUsers() throws UserException {
        String userName = newUser.getUsername();
        String email = newUser.getEmail();
        userName = userName + DateUtil.now().getTime();
        email = email + DateUtil.now().getTime();
        newUser.setUsername(userName);
        newUser.setEmail(email);
        usersAPI.createUser(newUser, accessToken);

        assertThat(newUser);
        assertThat(newUser.getEmail());
        assertThat(newUser.getGroupId());
    }

    @Test
    public void testGetAllUsers(String accessToken) throws URISyntaxException, JsonProcessingException {
        List<Users>usersList=usersAPI.getAllUsers(accessToken);
        assertThat(usersList);
        assertThat(usersList.size()>0);
    }

//    @Test
//    @Order(1)
//    public void testCreateUser() throws URISyntaxException, JsonProcessingException {
//
//        System.out.println(accessToken);
//        newUser = usersAPI.createUser(newUser, accessToken);
//        assertThat(newUser);
//        assertThat(newUser.getId());
//        assertThat(newUser.getGroupId());
//
//    }

    @Test
    //@Order(2)
    public void testDePro() {
        boolean isDePro = usersAPI.deprovisioningUserUnderGroup(newUser.getId(), newUser.getGroupId(), accessToken);
        assertThat(isDePro);

    }


    @Test
    @Order(4)
    public void testGetAllPropertyOwner() {
        List<Users> usersList = usersAPI.getAllUsersOFGroup(propertyOwnerGroupId, accessToken);

        assertThat(usersList);
        Assertions.assertTrue(usersList.size() > 0);
    }

    @Test
    @Order(5)
    public void testGetAllBrockers() {
        List<Users> usersList = usersAPI.getAllUsersOFGroup(propertyOwnerGroupId, accessToken);

        assertThat(usersList);
        Assertions.assertTrue(usersList.size() > 0);
    }

    @Test
    @Order(6)
    public void testGetAllAgents() {
        List<Users> usersList = usersAPI.getAllUsersOFGroup(propertyOwnerGroupId, accessToken);
        assertThat(usersList);
        assertThat(usersList.size() > 0);
    }
// need to write to write 2 more test cases for brokers and agents for create and get
}
