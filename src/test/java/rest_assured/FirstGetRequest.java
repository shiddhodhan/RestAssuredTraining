package rest_assured;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class FirstGetRequest {
	 
	
	@Test
	public void testcase01() {
		Response res = RestAssured.get("https://gorest.co.in/public/v2/users");
		System.out.println(res.asString());
		System.out.println("status code is " + res.statusCode());
	}
}
