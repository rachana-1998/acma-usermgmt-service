package com.acma.properties.model;

import lombok.Builder;
import lombok.Data;

import java.io.Serializable;
@Builder
@Data
public class UserAccess implements Serializable {

    private static final long serialVersionUID = -4594000568387073463L;
   @Builder.Default
    boolean manageGroupMembership=true;
   @Builder.Default
    boolean view=true;
    boolean mapRoles=true;
    @Builder.Default
    boolean impersonate=true;
    @Builder.Default
    boolean manage=true;
}
