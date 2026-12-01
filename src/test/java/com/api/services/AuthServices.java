package com.api.services;

import com.api.request.model.UserCredentials;
import com.api.utils.SpecUtil;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class AuthServices {

    private static final String LOGIN_ENDPOINT="login";

    public Response login(UserCredentials userCredentials){
        return given()
                .spec(SpecUtil.requestSpec(userCredentials))
                .when()
                .post(LOGIN_ENDPOINT);
    }
}
