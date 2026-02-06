package com.acma.properties.model;

import jakarta.validation.constraints.*;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;


@Data
@NoArgsConstructor
public class Users implements Serializable {

    private static final long serialVersionUID = 9211350344279214899L;

    private String id;

    private String username;

    private String firstName;

    private String lastName;

    private String email;
    // @Builder.Default
    private String mobileNumber;
    private boolean enabled = false;
    //  @Builder.Default
    private boolean emailVerified = false;
    private String groupId;
    //  @Builder.Default
    private boolean totp = false;
    private List<String> realmRoles;
}
