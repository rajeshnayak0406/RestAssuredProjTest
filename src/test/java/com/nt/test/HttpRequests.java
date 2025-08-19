package com.nt.test;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

import org.testng.annotations.Test;

public class HttpRequests {

	int id;

	static RequestSpecification requestSpecification;
	static {
		requestSpecification = given().header("x-api-key", "reqres-free-v1").contentType("application/json");

	}

	@Test(enabled = false)
	public void getuser() {

		requestSpecification.when().get("https://reqres.in/api/users/2").then().statusCode(200)
				.body("data.id", equalTo(2)).log().all();

	}

	@Test(enabled = true)
	public void postUser() {
		HashMap<String, String> hm = new HashMap<>();
		hm.put("name", "morpheus");
		hm.put("job", "leader");

		id=requestSpecification
		.when()
		.body(hm)
		.post("https://reqres.in/api/users")
		.jsonPath().getInt("id");
		

	  System.out.println(id);
	}
	
	
	@Test(enabled = true,description = "Update User Details",dependsOnMethods = "postUser")
	public void updateUser() {
		HashMap<String, String> hm = new HashMap<>();
		hm.put("name", "morpheus");
		hm.put("job", "Teacher");

		requestSpecification.when()
		.put("https://reqres.in/api/users/"+id)
		.then()
		.statusCode(200)
		.log().all();
		
	}
	
	
	
	
	
	

}
