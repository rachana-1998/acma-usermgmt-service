package com.acma.properties.bean;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class UserExceptionDisplayBean {
    private String message;
    private int code;
}
