package com.acma.properties.service;

import com.acma.properties.outbound.AcmaUsersOutBoundApi;
import org.springframework.stereotype.Service;

@Service
public class GroupsServiceImpl implements GroupsService {

    private final AcmaUsersOutBoundApi acmaUsersOutBoundApi;

    GroupsServiceImpl(AcmaUsersOutBoundApi acmaUsersOutBoundApi) {
        this.acmaUsersOutBoundApi = acmaUsersOutBoundApi;
    }

    @Override
    public boolean provisioningUserUnderGroup(String userId, String groupId, String acessToken) {
        boolean isProvisioned = acmaUsersOutBoundApi.provisioningUserUnderGroup(userId, groupId, acessToken);
        return isProvisioned;
    }

    @Override
    public boolean deprovisioningUserUnderGroup(String userId, String groupId, String acessToken) {
        boolean isDeProvisioned = acmaUsersOutBoundApi.deprovisioningUserUnderGroup(userId, groupId, acessToken);
        return isDeProvisioned;
    }
}
