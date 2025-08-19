package com.nt.test;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

import org.json.JSONObject;
import org.testng.annotations.Test;

public class RequestBody {
	@Test(description = "Reuest Body with org To  Get All Details ", enabled = false)
	public void getAllStudents() {
		given().when().get("http://localhost:3000/students").then().log().all();

	}

	@Test(enabled = false, description = "PostWithHashMAp")
	public void postWithHashMap() {

		HashMap data = new HashMap();
		data.put("name", "hemanth");
		data.put("location", "Bhadrak");
		data.put("phoneno", "123456");
		String[] coursedata = { "Java", "Selenium", "math" };
		data.put("course", coursedata);

		given().contentType("application/json").when().body(data).post("http://localhost:3000/students").then()
				.statusCode(201).log().all();

	}

	@Test(enabled = true, description = "PostWithOrg.Json")
	public void OrgJson() {

		JSONObject data = new JSONObject();
		data.put("name", "Scott");
		data.put("location", "France");
		data.put("phoneno", "12345678");
		String[] coursedata = { "Cucumber", "PlayWright", "math" };
		data.put("course", coursedata);

		given().contentType("application/json").when().body(data.toString()).post("http://localhost:3000/students")
				.then().statusCode(201).log().all();

	}

}
