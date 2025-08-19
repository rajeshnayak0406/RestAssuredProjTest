package com.nt.test;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.Map;


public class VerifyCookies {

@Test
public void verifyCookies_test(){
Response res= given()
.when()
.get("https://www.google.com/");

String cookie = res.getCookie("AEC");
System.out.println(cookie);

Map<String, String> cookies = res.getCookies();
for(Map.Entry<String, String> map:cookies.entrySet()){
String key = map.getKey();
System.out.println(key+"    "+map.getValue());



}





}




}
