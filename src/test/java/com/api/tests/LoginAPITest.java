package com.api.tests;

import static io.restassured.RestAssured.given;

import java.io.IOException;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import com.api.pojo.UserCredentials;
import com.api.utils.ConfigManager;

import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;

public class LoginAPITest {
   
	@Test
	public void loginAPItest() throws IOException {
		
		System.out.println("++++++++++++++++"+System.getProperty("env"));
		System.out.println("dfgjdjklgjdkgdjgkdg");
		UserCredentials usercreds = new UserCredentials("iamfd", "password");

		given()
		.baseUri(ConfigManager.getProperty("BASE_URI"))
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.body(usercreds)
		.log().all()
		.when()
		.post("login")
		.then()
		.statusCode(200)
		.time(Matchers.lessThan(2000L))
		.body("message", Matchers.equalTo("Success"))
		.log().all()
		.and()
		.body(JsonSchemaValidator.matchesJsonSchemaInClasspath("response-schema/LoginAPIresponseSchema.json"));
		
	
	}

}
