package com.api.filters;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;
import io.restassured.specification.RequestSpecification;

public class SensitiveDataFilter implements Filter {

    @Override
    public Response filter(FilterableRequestSpecification requestSpec,
                           FilterableResponseSpecification responseSpec,
                           FilterContext ctx) {

        System.out.println("------------------Hello form the Filter------------");
        redactPayload(requestSpec);

        Response response=ctx.next(requestSpec,responseSpec);
        System.out.println("------------------I got the response form the Filter------------");
        redactResponseBody(response);
        return response;
    }

    public void redactPayload(FilterableRequestSpecification requestSpec){
        if(requestSpec.getBody()!=null) {

            String reqPayload = requestSpec.getBody().toString();

            reqPayload = reqPayload.replaceAll("\"password\"\s*:\s*\"[^\"]+\"", "\"password\":\"[REDACTED]\"");
            System.out.println(reqPayload);
        }
    }

    public void redactResponseBody(Response response){
        String resPayload=response.asPrettyString();

        resPayload=resPayload.replaceAll("\"token\"\s*:\s*\"[^\"]+\"","\"token\":\"[REDACTED]\"");
        System.out.println(resPayload);
    }
}
