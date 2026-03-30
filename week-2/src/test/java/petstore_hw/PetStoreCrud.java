package petstore_hw;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.lessThan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import pojo_class.PojoClassPetstore;


public class PetStoreCrud {

	@Test(priority=1)
	public void createPet() {

		RestAssured.baseURI = "https://petstore.swagger.io/v2";

		PojoClassPetstore pet = new PojoClassPetstore();

		pet.setId(0);
		pet.setName("doggie");
		pet.setStatus("available");

		PojoClassPetstore.Category category = pet.new Category();
		category.setId(1);
		category.setName("Dogs");

		pet.setCategory(category);

		List<String> photoUrls = new ArrayList<>();
		photoUrls.add("string");

		pet.setPhotoUrls(photoUrls);

		PojoClassPetstore.Tag tag = pet.new Tag();
		tag.setId(1);
		tag.setName("cute");

		List<PojoClassPetstore.Tag> tags = new ArrayList<>();
		tags.add(tag);

		pet.setTags(tags);

		RestAssured.given().contentType(ContentType.JSON).body(pet)

				.when().post("/pet")

				.then().log().all()
				.statusCode(200)
				.statusLine(Matchers.containsString("HTTP/1.1 200 OK"))
				.time(Matchers.lessThan(10000L))
				.contentType(ContentType.JSON)
				.header("Connection","keep-alive")
				.body("name", Matchers.equalTo("doggie"));
	}
	
	@Test(priority=1)
	public void post() {
	    HashMap<Object,Object> pet = new HashMap<>();

	    HashMap<String,Object> category = new HashMap<>();
	    category.put("id",0);
	    category.put("name","string");

	    List<String> photoUrls = new ArrayList<>();
	    photoUrls.add("string");

	    HashMap<String,Object> tag = new HashMap<>();
	    tag.put("id",0);
	    tag.put("name","string");

	    List<HashMap<String,Object>> tags = new ArrayList<>();
	    tags.add(tag);

	    pet.put("id",0);
	    pet.put("category",category);
	    pet.put("name","doggie");
	    pet.put("photoUrls",photoUrls);
	    pet.put("tags",tags);
	    pet.put("status","available");

	    RestAssured.given()
	    .contentType(ContentType.JSON)
	    .body(pet)
	    .when()
	    .post("https://petstore.swagger.io/v2/pet")
	    .then()
	    .log().all()
	    .assertThat()
	    .statusCode(200)
	    .statusLine(Matchers.containsString("HTTP"))
	    .time(Matchers.lessThan(15000L));
	}
	

@Test(priority=2)
public void get() {
	RestAssured.given().pathParam("id", "9223372036854775807")
	.when()
	.get("https://petstore.swagger.io/v2/pet/{id}")
	.then()
	.log().all()
	.assertThat()
	.statusCode(200)
	.statusLine(containsString("HTTP"))
	.time(lessThan(7000L));

	
}
@Test(priority=3)
public void update() {
	HashMap<Object, Object> pet = new HashMap<>();

	HashMap<String, Object> category = new HashMap<>();
	category.put("id", 0);
	category.put("name", "rotveiler");

	List<String> photoUrls = new ArrayList<>();
	photoUrls.add("string");

	HashMap<String, Object> tag = new HashMap<>();
	tag.put("id", 0);
	tag.put("name", "string");

	List<HashMap<String, Object>> tags = new ArrayList<>();
	tags.add(tag);

	pet.put("id", 0);
	pet.put("category", category);
	pet.put("name", "scoobu");
	pet.put("photoUrls", photoUrls);
	pet.put("tags", tags);
	pet.put("status", "available");

	RestAssured.given().contentType(ContentType.JSON).body(pet).when().put("https://petstore.swagger.io/v2/pet")
			.then().log().all().assertThat().statusCode(200).statusLine(containsString("HTTP"))
			.time(lessThan(15000L));
}


	@Test(priority=4)
	public void delete() {
		RestAssured.given().pathParam("id", "9223372036854775807")
		.when()
		.delete("https://petstore.swagger.io/v2/pet/{id}")
		.then().log().all()
		.assertThat().statusCode(200)
				.statusLine(containsString("HTTP")).time(lessThan(3000L));

	}
}
