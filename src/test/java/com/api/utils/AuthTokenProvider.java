package com.api.utils;

import com.api.request.model.UserCredentials;
import com.api.services.AuthServices;
import io.restassured.http.ContentType;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import static io.restassured.RestAssured.*;

public class AuthTokenProvider {

    private static Map<String,String> tokencache=new ConcurrentHashMap<String, String>();
    private static final Logger LOGGER= LogManager.getLogger(AuthTokenProvider.class);


    private AuthTokenProvider(){}

    public static String getToken(){

        if(tokencache.containsKey("Token")){
            return tokencache.get("Token");
        }

        UserCredentials userCredentials=new UserCredentials("iamfd","password");

        String token =given()
                .baseUri(ConfigManager.getProperty("BASE_URI"))
                .contentType(ContentType.JSON)
                .body(userCredentials)
                .when()
                .post("login")
                .then()
                .extract()
                .body()
                .jsonPath()
                .getString("data.token");

        tokencache.put("Token",token);
        return token;
    }

}
