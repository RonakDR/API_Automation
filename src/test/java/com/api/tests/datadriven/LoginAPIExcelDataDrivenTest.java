package com.api.tests.datadriven;

import com.api.dataproviders.bean.UserBean;
import com.api.request.model.UserCredentials;
import com.api.utils.SpecUtil;
import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class LoginAPIExcelDataDrivenTest {

    @Test(description = "Verifying if login API is working for the provided users",
            groups = {"api","regression","smoke","datadriven"},
            dataProviderClass=com.dataproviders.DataProviderUtils.class,
            dataProvider="LoginAPIExcelDataProvider")
    public void loginRequest(UserBean userBean) {

        given()
                .spec(SpecUtil.requestSpec(userBean))
                .when()
                .post("login")
                .then()
                .spec(SpecUtil.responseSpec())
                .log().status()
                .body("message", Matchers.equalTo("Success"));
    }
}
