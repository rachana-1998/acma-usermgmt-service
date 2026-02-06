//package com.acma.properties.mapper;
//
//import com.acma.properties.bean.UserBean;
//import com.acma.properties.model.Users;
//
//import java.util.ArrayList;
//import java.util.List;
//
//public class UsersMapper {
//    public static UserBean userToUserBean(UserBean users) {
//
//        UserBean userBean=new UserBean();
//        userBean.setUserName(users.getUserName());
//        userBean.setEmail(users.getEmail());
//        userBean.setTotp(users.isTotp());
//        userBean.setFirstName(users.getFirstName());
//        userBean.setLastName(users.getLastName());
//        userBean.setEnabled(users.isEnabled());
//        userBean.setVerifiedEmail(users.isVerifiedEmail());
//
//        return userBean;
//    }
//
//    public static Users userBeanToUser(UserBean user) {
//
//        Users newUser=new Users();
//        newUser.setEmail(user.getEmail());
//        newUser.setFirstName(user.getFirstName());
//        newUser.setLastName(user.getLastName());
//        newUser.setEnabled(user.isEnabled());
//        newUser.setTotp(user.isTotp());
//        newUser.setEmailVerified(user.isVerifiedEmail());
//
//        return  newUser;
//    }
//
//    public  static List<Users> userBeanToUserList(List<UserBean> users) {
//        List<Users> newUsers=new ArrayList<Users>();
//        for(UserBean user:users){
//           newUsers.add( userBeanToUser(user));
//        }
//        return newUsers;
//    }
//    public static  List<UserBean>  usersToUserBean(List<Users> users) {
//        List<UserBean> newUsers=new ArrayList<>();
//        for(Users user:users){
//            newUsers.add(userToUserBean(user));
//        }
//    }
//
//}
