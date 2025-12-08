package stepDefinitions;

import static io.restassured.RestAssured.given;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import resources.APIResources;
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


	@Given("Add place payload with {string} , {string} and {string}")
	public void add_place_payload_with_and(String name, String language, String address) throws IOException {
		req = given().spec(requestSpecification()).body(testData.addPlacePayload(name, language, address));
	}

	@When("user calls {string} with {string} http request")
	public void user_calls_with_http_request(String resource,String httpMethod) {
		//Creating enum class object with the value resource
		APIResources resourceAPI = APIResources.valueOf(resource);
		String resourceGiven = resourceAPI.getResource();
		System.out.println(resourceGiven);
		responseSpec = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
		if(httpMethod.equalsIgnoreCase("POST"))
		{
			res = req.when().post(resourceGiven).then().spec(responseSpec).extract().response();
		}
		else if(httpMethod.equalsIgnoreCase("GET"))
		{
			res = req.when().get(resourceGiven).then().spec(responseSpec).extract().response();
		}
		else if(httpMethod.equalsIgnoreCase("DELETE"))
		{
			res = req.when().delete(resourceGiven).then().spec(responseSpec).extract().response();
		}
		
	}

	@Then("API call got success with status code {int}")
	public void api_call_got_success_with_status_code(Integer int1) {
		assertEquals(res.getStatusCode(), 200);
	}

	@Then("{string} in response body is {string}")
	public void in_response_body_is(String key, String expectedValue) {
		String resString = res.asString();
		JsonPath js = new JsonPath(resString);
		assertEquals(js.get(key), expectedValue);
	}

}
