package com.acma.properties.exception;


import lombok.*;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UserException extends Exception{
    private String errorMessage;
    private int errorCode;
}
