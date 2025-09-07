package com.example.chatUp.validators;

import ch.qos.logback.core.util.StringUtil;

public class parameters {

    public static void userEmailValidator (String email) {
//        if (isValueEmpty(email))
    }

    public  boolean isValueEmpty(String value){
        return StringUtil.isNullOrEmpty(value);
    }

}
