package com.acma.properties.service;

public interface GroupsService {
    boolean provisioningUserUnderGroup(String userId,String groupId,String acessToken);
    boolean deprovisioningUserUnderGroup(String userId,String groupId,String acessToken);
}
