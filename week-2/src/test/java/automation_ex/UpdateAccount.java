package automation_ex;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class UpdateAccount {
	Map<String, String> map=new HashMap<>();
@Test
public void update() {

		map.put("name","aria");
		map.put("email","ariapd@gmail.com");
		map.put("password","12345");
		map.put("title","Miss");
		map.put("birth_date","3");
		map.put("birth_month","july");
		map.put("birth_year","2004");
		map.put("firstname", "Aria");
		map.put("lastname", "---");
		map.put("company", "capegemini");
		map.put("address1", "street");
		map.put("address2", "apartment");
		map.put("country", "India");
		map.put("zipcode", "600056");
		map.put("state", "Tamilnadu");
		map.put("city", "Indian");
		map.put("mobile_number", "1234567890");
		RestAssured.given().formParams(map)
		.when().put("https://automationexercise.com/api/updateAccount")
	    .then().statusCode(200).log().all();
}
}
