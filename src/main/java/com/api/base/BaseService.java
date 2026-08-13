package com.api.base;

import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class BaseService {
// Wrapper For Rest Assured

    private static final String BASE_URI ="https://api.escuelajs.co" ;
    private RequestSpecification requestSpecification;

    public BaseService(){
        requestSpecification = given().baseUri(BASE_URI);




    }


}
