package com.acma.properties.service;

import com.acma.properties.bean.UserBean;
import com.acma.properties.exception.UserException;
import com.acma.properties.model.Users;

import java.util.List;

public interface UserService {

    UserBean createUser(UserBean users, String accessToken);

    List<UserBean> getAllUsers(String accessToken) throws UserException;

    List<UserBean> getAllUsersOFGroup(String groupId, String accessToken);

    UserBean getUserByUserId(String accessToken, String userId);

    boolean deleteUserByUserId(String accessToken, String userId);
}
