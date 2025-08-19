package com.nt.test;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class VerifyHeaders {

@Test
public void verifyHead(){

Response res=given().when().get("https://www.google.com/");
String header = res.getHeader("Content-Type");

System.out.println(header);


Headers headers = res.getHeaders();
for(Header head:headers){
	System.out.println(head.getValue());


}



}




}
