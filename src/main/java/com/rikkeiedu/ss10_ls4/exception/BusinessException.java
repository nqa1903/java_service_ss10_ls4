package com.rikkeiedu.ss10_ls4.exception;

public class BusinessException
        extends RuntimeException{

    public BusinessException(
            String message
    ){

        super(message);

    }

}