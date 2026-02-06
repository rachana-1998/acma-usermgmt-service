package com.acma.properties.advice;

import com.acma.properties.bean.UserExceptionDisplayBean;
import com.acma.properties.exception.UserException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.properties.bind.validation.ValidationErrors;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.ArrayList;
import java.util.List;

@ControllerAdvice
@Slf4j
public class UserMgmtExceptionController extends ResponseEntityExceptionHandler {
    @ExceptionHandler(UserException.class)
    public ResponseEntity<UserExceptionDisplayBean> handleUserException(UserExceptionDisplayBean userExceptionDisplayBean) {
        UserExceptionDisplayBean userExceptionDisplayBean1 = UserExceptionDisplayBean.builder()
                .code(userExceptionDisplayBean.getCode())
                .message(userExceptionDisplayBean.getMessage())
                .build();
        return new ResponseEntity<>(userExceptionDisplayBean1, HttpStatus.OK);

    }


    protected ResponseEntity <Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpStatusCode code, HttpHeaders headers, WebRequest request){
        log.info("handleMethodArgumentNotValid");
        List<UserExceptionDisplayBean> validationerrorList = new ArrayList<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            UserExceptionDisplayBean userExceptionDisplayBean= UserExceptionDisplayBean.builder()
                    .message(error.getDefaultMessage())
                    .code(HttpStatus.BAD_REQUEST.value())
                            .build();
                  validationerrorList.add(userExceptionDisplayBean)  ;
        });
        log.info("validationerrorList size"+validationerrorList.size());
        return super.handleMethodArgumentNotValid(ex,headers,code,request);
    }

}
