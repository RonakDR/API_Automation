package com.api.tests;

import com.api.request.model.CreateJobPayload;
import com.api.utils.FakerDataGenerator;
import com.api.utils.SpecUtil;
import com.database.DatabaseManager;
import com.database.dao.CustomerDao;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.db.model.CustomerDBModel;


import static io.restassured.RestAssured.given;

public class CreateJobAPIWithDBValidationTest {

    CreateJobPayload createJobPayload;

    @BeforeMethod
    public void setup(){

        createJobPayload= FakerDataGenerator.generateFakeCreateJobData();
    }
    //create hardcoded customer, address and product object and call API for single data
    @Test(description = "verify if create job API is able to create in warrenty job",
            groups ={"api","regression","smoke"})
    public void createJobAPITest(){

        int customerId=given()
                .spec(SpecUtil.requestSpecwithAuth(createJobPayload))
                .when()
                .post("/job/create")
                .then()
                .spec(SpecUtil.responseSpec()).extract().body().jsonPath().getInt("data.tr_customer_id");

        CustomerDBModel customerDBModel=CustomerDao.getCustomerInfo(customerId);

        Assert.assertEquals(createJobPayload.customer().first_name(),customerDBModel.getFirst_name());
        Assert.assertEquals(createJobPayload.customer().last_name(),customerDBModel.getLast_name());
        Assert.assertEquals(createJobPayload.customer().mobile_number(),customerDBModel.getMobile_number());
        Assert.assertEquals(createJobPayload.customer().mobile_number_alt(),customerDBModel.getMobile_number_alt());
        Assert.assertEquals(createJobPayload.customer().email_id(),customerDBModel.getEmail_id());
        Assert.assertEquals(createJobPayload.customer().email_id_alt(),customerDBModel.getEmail_id_alt());


    }
}
