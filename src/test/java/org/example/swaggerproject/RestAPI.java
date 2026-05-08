package org.example.swaggerproject;


import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.example.swaggerproject.model.User;

import org.junit.jupiter.api.Test;

import java.net.Proxy;

import static io.restassured.RestAssured.given;

public class RestAPI {

//    @BeforeEach
//    public void setUP(){
//        RestAssured.baseURI = "http://localhost:8080/";
//    }

    @Test
    public void testPostRequest(){
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com/";
//        RestAssured.proxy();
        User user = new User("KK","ya@ru","123");
        given().contentType(ContentType.JSON).body(user).when().post("/create").then().assertThat().statusCode(200);

    }
}
