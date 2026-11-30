package com.api.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBReaderUtility {

    private DBReaderUtility(){}

    public static void readDBValues(){

        try {
            Connection con=DriverManager.getConnection("jdbc:mysql://64.227.160.186:3306/SR_DEV","srdev_ro_automation","Srdev@123");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }
}
