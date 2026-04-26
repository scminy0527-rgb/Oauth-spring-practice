package com.app.oauth_pr.exception;

import lombok.Data;
import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

@Component
@Getter
public class MemberException extends RuntimeException{

    private HttpStatus status;

    public MemberException(){;}
    public MemberException(String message, HttpStatus status){
        super(message);
        this.status = status;
    }
}
