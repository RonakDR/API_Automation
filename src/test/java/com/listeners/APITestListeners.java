package com.listeners;

import com.api.utils.AuthTokenProvider;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.util.Arrays;

public class APITestListeners implements ITestListener {

    private static final Logger LOGGER= LogManager.getLogger(APITestListeners.class);

    public void onTestStart(ITestResult result){
        LOGGER.info("******************************************************");
        LOGGER.info("================Starting the test {}==========",result.getName());
        LOGGER.info("================Test Class {}==========",result.getMethod().getTestClass());
        LOGGER.info("================Test Description {}==========",result.getMethod().getDescription());
        LOGGER.info("================Test Groups{}==========", Arrays.toString(result.getMethod().getGroups()));
        LOGGER.info("******************************************************");

    }

    public void onTestSuccess(ITestResult result){

        long startTime=result.getStartMillis();
        long endTime=result.getEndMillis();

        LOGGER.info("Total Duration : {} ms",(endTime-startTime));
        LOGGER.info("Test Result {} - Test Passed !!!!: ",result.getName());
    }

    public void onTestFailure(ITestResult result){
        LOGGER.error("Test Result {} - Test Failed !!!!: ",result.getName());
        LOGGER.error("Error Message" , result.getThrowable().getMessage());
        LOGGER.error(result.getThrowable());
    }
}
