package com.nt.test;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class PathParamQuery {

@Test(description = "ParhparamQuery")
public void pathParamQuery(){
String url="https://reqres.in/api/users?page=2";

given()
.header("x-api-key","reqres-free-v1")
.contentType("application/json")
.pathParam("mypath", "users")
.queryParam("page", 2)
.when()
.get("https://reqres.in/api/{mypath}")
.then()
.statusCode(200)
.log().all();





}



}
