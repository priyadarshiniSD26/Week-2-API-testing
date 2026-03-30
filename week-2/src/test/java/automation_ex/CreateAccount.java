package automation_ex;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class CreateAccount {
	Map<String, String> map=new HashMap<>();
	
@Test
public void create() {
	map.put("name","aria");
	map.put("email","ariapd@gmail.com");
	map.put("password","12345");
	map.put("title","Miss");
	map.put("birth_date","3");
	map.put("birth_month","july");
	map.put("birth_year","2003");
	map.put("firstname", "Aria");
	map.put("lastname", "brown");
	map.put("company", "capegemini");
	map.put("address1", "4th street");
	map.put("address2", "guru apartment");
	map.put("country", "India");
	map.put("zipcode", "600056");
	map.put("state", "Tamilnadu");
	map.put("city", "Indian");
	map.put("mobile_number", "1234567890");
	RestAssured.given().formParams(map)
	.when().post("https://automationexercise.com/api/createAccount")
    .then().statusCode(200).log().all();
}
}
