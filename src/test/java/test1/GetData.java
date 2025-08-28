package test1;

import org.json.JSONObject;
import org.testng.annotations.Test;

import io.restassured.internal.support.FileReader;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;

import static io.restassured.RestAssured.*;

public class GetData {
	
	@Test(priority = 1)
	public void testToGetData()
	{
		given()
		.when()
			.get("https://reqres.in/api/users?page=2")
		.then()
			.statusCode(200);
			//.log().all();
	}
	
	@Test(priority = 2)
	void testWithHashmap()
	{
		HashMap data = new HashMap();
		data.put("email", "test1@mail.com");
		data.put("first_name", "Test 1");
		data.put("last_name", "ABC");
		data.put("avatar", "https://reqres.in/img/faces/12-image.jpg");
		
		given()
			.header("x-api-key","reqres-free-v1")
			.contentType("application/JSON")
			.body(data)
		.when()
			.post("https://reqres.in/api/users?page=2")
		.then()
			.statusCode(201)
			.log().all();
	
	}
	
	@Test
	void testWithOrgJson()
	{
		JSONObject data = new JSONObject();
		data.put("email", "test1@mail.com");
		data.put("first_name", "Test 2");
		data.put("last_name", "ABCD");
		data.put("avatar", "https://reqres.in/img/faces/12-image.jpg");
		
		given()
		.header("x-api-key","reqres-free-v1")
		.contentType("application/JSON")
		.body(data.toString())
	.when()
		.post("https://reqres.in/api/users?page=2")
	.then()
		.statusCode(201)
		.log().all();
		
	}
	
	@Test
	void testWithPojo()
	{
		TestPOJO data = new TestPOJO();
		data.setFirst_name("Test 3");
		data.setLast_name("ABC");
		data.setEmail("test3@mail.com");
		data.setAvatar("abc.com");
		
		given()
			.header("x-api-key","reqres-free-v1")
			.contentType("application/json")
			.body(data)
		.when()
			.post("https://reqres.in/api/users?page=2")
		.then()
			.statusCode(201)
			.body("first_name", equalTo("Test 3"))
			.body("last_name", equalTo("ABC"))
			.body("email", equalTo("test3@mail.com"))
			.body("avatar", equalTo("abc.com"))
			//.log().cookies();
			.log().body();
					
	}
	@Test
	void testWithExternalJson() throws FileNotFoundException
	{
//		File f = new File("E:\\New folder\\Eclipse WS\\RestAssuredTest1\\body.json");
//		FileReader fr = new FileReader(f);
//		JSONTokener jt = new JSONTokener(fr);
//		JSONObject data = new JSONObject(jt);
		File data = new File("E:\\New folder\\Eclipse WS\\RestAssuredTest1\\body.json");
		
		given()
		.header("x-api-key","reqres-free-v1")
		.contentType("application/json")
		.body(data)
		.when()
			.post("https://reqres.in/api/users?page=2")
		.then()
			.statusCode(201)
			.body("name", equalTo("Test"))
			//.log().headers();
			.log().body();
		
	}
	
	@Test(priority = 3)
	
	void testdeleteData()
	{
		given()
		.when()
			.delete("https://reqres.in/api/users/2")
		.then()
			.statusCode(200);
	}

}
