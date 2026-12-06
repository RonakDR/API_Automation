package com.api.tests;

import static io.restassured.RestAssured.*;

import com.api.request.model.UserCredentials;
import com.api.services.AuthServices;
import com.api.utils.SpecUtil;
import org.hamcrest.Matchers;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(com.listeners.APITestListeners.class)
public class LoginAPITest {
    private UserCredentials userCredentials;
    private AuthServices authServices;
    @BeforeMethod
    public void  setup(){
        userCredentials=new UserCredentials("iamfd","password");
        authServices=new AuthServices();
    }

    @Test(description = "Verifying if login API is working for the provided users",groups = {"api","regression","smoke"})
    public void loginRequest() {

        authServices.login(userCredentials)
                .then()
                .spec(SpecUtil.responseSpec())
                .log().status()
                .body("message", Matchers.equalTo("Success"));
    }
}
