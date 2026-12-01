package com.database;

import com.api.utils.ConfigManager;
import com.api.utils.EnvUtility;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseManager {

    private static final String DB_URL= EnvUtility.getProperty("DB_URL");
    private static final String DB_USERNAME= EnvUtility.getProperty("DB_USERNAME");
    private static final String DB_PASSWORD= EnvUtility.getProperty("DB_PASSWORD");
    private static HikariConfig hikariConfig;
    private volatile static HikariDataSource hikariDataSource=null;

    private DatabaseManager(){}

    public static void initializePool() throws SQLException {
        System.out.println(DB_URL);
        System.out.println(DB_USERNAME);
        System.out.println(DB_PASSWORD);

        if(hikariDataSource==null) {
            synchronized (DatabaseManager.class){
                if (hikariDataSource == null){
                    hikariConfig=new HikariConfig();
                    hikariConfig.setJdbcUrl(DB_URL);
                    hikariConfig.setUsername(DB_USERNAME);
                    hikariConfig.setPassword(DB_PASSWORD);
                    hikariConfig.setMaximumPoolSize(10);
                    hikariConfig.setMinimumIdle(2);
                    hikariConfig.setConnectionTimeout(10000);
                    hikariConfig.setIdleTimeout(10000);
                    hikariConfig.setPoolName("API test");

                    hikariDataSource=new HikariDataSource(hikariConfig);
                }

            }
        }
    }

    public static Connection getConnection() throws SQLException {
        Connection con=null;
        if(hikariDataSource==null)
            initializePool();

        con= hikariDataSource.getConnection();

        return con;
    }
}
