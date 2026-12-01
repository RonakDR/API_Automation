package com.api.utils;

import io.github.cdimascio.dotenv.Dotenv;

public class EnvUtility {

    private static Dotenv dotenv;
    private static String env;

    static {
        dotenv=Dotenv.load();
        env=System.getProperty("env","QA");
    }
    private EnvUtility(){}

    public static String getProperty(String value){
        return dotenv.get(env+"_"+value);
    }
}
