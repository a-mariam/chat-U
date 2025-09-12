package com.example.chatUp.validators;

import org.apache.commons.lang3.StringUtils;

public class parameters {

    public static void userEmailValidator (String email) {
//        if (isValueEmpty(email))
    }

    public  boolean isValueEmpty(String value){

        return StringUtils.isEmpty(value) || StringUtils.isBlank(value);
    }

}
