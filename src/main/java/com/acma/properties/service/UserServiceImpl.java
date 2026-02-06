package com.acma.properties.service;


import com.acma.properties.bean.UserBean;
import com.acma.properties.exception.UserException;
import com.acma.properties.model.Users;
import com.acma.properties.outbound.AcmaUsersOutBoundApi;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.web.client.RestClientException;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {


    private final AcmaUsersOutBoundApi acmaUsersOutBoundApi;
    private final ModelMapper modelMapper;


    public UserServiceImpl(AcmaUsersOutBoundApi acmaUsersOutBoundApi, ModelMapper modelMapper) {
        this.acmaUsersOutBoundApi = acmaUsersOutBoundApi;
        this.modelMapper = modelMapper;
    }


    @Override
    public UserBean createUser(UserBean users, String accessToken) throws UserException {
        return modelMapper.map(acmaUsersOutBoundApi.createUser(modelMapper.map(users, Users.class), accessToken), UserBean.class);

    }

    @Override
    public List<UserBean> getAllUsers(String accessToken) throws UserException{


            List<Users> usersList = acmaUsersOutBoundApi.getAllUsers(accessToken);
            if (!CollectionUtils.isEmpty(usersList)) {
                List<UserBean> userBeanList = new ArrayList<>();
                usersList.forEach(users -> userBeanList.add(modelMapper.map(users, UserBean.class)));
                return userBeanList;
            } else {
                throw new RuntimeException(" No users found in the ACMA AD");
            }

    }

    @Override
    public List<UserBean> getAllUsersOFGroup(String groupId, String accessToken) throws UserException {

            List<Users> usersList = acmaUsersOutBoundApi.getAllUsersOFGroup(groupId ,accessToken);
            if (!CollectionUtils.isEmpty(usersList)) {
                List<UserBean> userBeanList = new ArrayList<>();
                usersList.forEach(users -> userBeanList.add(modelMapper.map(users, UserBean.class)));
                return userBeanList;
            } else {
                throw new RuntimeException(" No users found in the ACMA AD");
            }

    }

    @Override
    public UserBean getUserByUserId(String accessToken, String userId) {
        try {
            return modelMapper.map(acmaUsersOutBoundApi.getUserByUserId(accessToken, userId), UserBean.class);

        } catch (RuntimeException e) {
            throw new RuntimeException(e.getMessage());
        }

    }

    @Override
    public boolean deleteUserByUserId(String accessToken, String userId) {
        try {
            return acmaUsersOutBoundApi.deleteUserByUserId(accessToken, userId);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }

    }


}
