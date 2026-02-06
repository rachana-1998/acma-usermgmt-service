package com.acma.properties.bean;

import jakarta.validation.constraints.*;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.ToString;

import java.io.Serializable;

@Builder
@Data


public class UserBean implements Serializable {

    private static final long serialVersionUID = -53038970142094035L;
    @NotEmpty(message = "{username.notEmpty.message}")

    @Size(min = 3, max = 255, message = "${username.size.message}")
    private String userName;

    @NotEmpty(message = "{firstname.notEmpty.message}")
    @Size(min = 3, max = 255, message = "${firstname.size.message}")
    private String firstName;

    @NotEmpty(message = "{lastname.notEmpty.messag}")
    @Size(min = 3, max = 255, message ="${lastname.size.message}")
    private String lastName;

    @NotEmpty(message = "{email.notEmpty.message}")
    @Pattern(regexp = "^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$", message = "{email.valid.message}")
    private String email;

    @NotBlank(message = "{mobileNumber.notEmpty.message}")
    @Pattern(regexp = "^[+]*[(]{0,1}[0-9]{1,4}[)]{0,1}[-\\s\\./0-9]*$", message = "{mobileNumber.valid.message}")
    private String mobileNumber;

    @Builder.Default
    private boolean enabled = false;

    @Builder.Default
    private boolean verifiedEmail = false;

    @Builder.Default
    private boolean totp = false;
}
