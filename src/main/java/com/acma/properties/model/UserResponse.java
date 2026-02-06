package com.acma.properties.model;



import lombok.Builder;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
@Builder
public class UserResponse implements Serializable {
    private List<Users> users;
}
