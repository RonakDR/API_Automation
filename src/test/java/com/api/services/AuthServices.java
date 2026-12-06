package com.api.services;

import com.api.request.model.UserCredentials;
import com.api.utils.SpecUtil;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import static io.restassured.RestAssured.given;

public class AuthServices {

    private static final String LOGIN_ENDPOINT="login";
    private static final Logger LOGGER= LogManager.getLogger(AuthServices.class);

    public Response login(UserCredentials userCredentials){
        LOGGER.info("Making login request for the payload {}",userCredentials.username());
        return given()
                .spec(SpecUtil.requestSpec(userCredentials))
                .when()
                .post(LOGIN_ENDPOINT);
    }
}
