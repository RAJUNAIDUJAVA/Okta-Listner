package com.okta.oktalistner.utility;

import io.micrometer.common.util.StringUtils;

public class FormatHelper {

    public static java.sql.Date toJavaDate(String date){
        java.sql.Date sqlDate = null;

        if(StringUtils.isEmpty(date)){
            System.out.println("call came to empty block");
            return null;

        }
        sqlDate = java.sql.Date.valueOf(date);
        System.out.println("call came to non empty block");
        return sqlDate;
    }
}
