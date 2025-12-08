package stepDefinitions;

import static io.restassured.RestAssured.given;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import resources.TestDataBuild;
import resources.Utils;

import static org.junit.Assert.*;

import java.io.IOException;

//Here we are using extends keyword to inherit the properties from Utils class
public class StepDefinition extends Utils {

	ResponseSpecification responseSpec;
	RequestSpecification req;
	Response res;
	TestDataBuild testData = new TestDataBuild();
	static String place_id;

	@Given("Add place payload with {string} , {string} and {string}")
	public void add_place_payload_with_and(String name, String language, String address) throws IOException {
		req = given().spec(requestSpecification()).body(testData.addPlacePayload(name, language, address));
	}

	@When("user calls {string} with {string} http request")
	public void user_calls_with_http_request(String resource, String httpMethod) {
		String resourceGiven = apiResource(resource);
		System.out.println(resourceGiven);
		responseSpec = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
		if (httpMethod.equalsIgnoreCase("POST")) {
			res = req.when().post(resourceGiven).then().spec(responseSpec).extract().response();
		} else if (httpMethod.equalsIgnoreCase("GET")) {
			res = req.when().get(resourceGiven).then().spec(responseSpec).extract().response();
		} else if (httpMethod.equalsIgnoreCase("DELETE")) {
			res = req.when().delete(resourceGiven).then().spec(responseSpec).extract().response();
		}

	}

	@Then("API call got success with status code {int}")
	public void api_call_got_success_with_status_code(Integer int1) {
		assertEquals(res.getStatusCode(), 200);
	}

	@Then("{string} in response body is {string}")
	public void in_response_body_is(String key, String expectedValue) {
		assertEquals(getJsonPathValue(res, key), expectedValue);
	}

	@Then("verify place_id created maps to {string} using {string}")
	public void verify_place_id_created_maps_to_using(String name, String resource) throws IOException {
		 place_id = getJsonPathValue(res, "place_id");
		 req = given().spec(requestSpecification()).queryParam("place_id", place_id);
		 user_calls_with_http_request(resource,"GET");
		 
		 assertEquals(getJsonPathValue(res,"name"),name);
	}

	@Given("Delete Place API Payload")
	public void delete_place_api_payload() throws IOException {
		req = given().spec(requestSpecification()).body(testData.deletePlacePayload(place_id));
	}




}
