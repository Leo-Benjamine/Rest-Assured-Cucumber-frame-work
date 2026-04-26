package stepDefinitions;

import static org.junit.Assert.assertEquals;

import java.io.IOException;

import Resources.APIResources;
import Resources.TestDataBuild;
import Resources.Utils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import static io.restassured.RestAssured.*;
public class ValidationAPI  extends Utils{
	RequestSpecification res;
	ResponseSpecification resspec;
	Response response;
	TestDataBuild data = new TestDataBuild();
	public static String place_id;
	JsonPath js;
	
	
	
	@Given("Add Place Payload with {string} {string} {string}")
	public void add_place_payload_with(String name, String language, String address) throws IOException {
	
		 resspec = new ResponseSpecBuilder()
		            .expectStatusCode(200)
		            .expectContentType(ContentType.JSON)
		            .build();
		
		 res=given()
		    .spec(requestSpecification())
		    .body(data.addplacepayload(name,language,address));
	}
	
	@When("user calls {string} with {string} http request")
	public void user_calls_with_post_http_request(String resource, String method) {
		APIResources resourceAPI = APIResources.valueOf(resource);

        System.out.println("API Resource: " + resourceAPI.getResource());

        if (method.equalsIgnoreCase("POST")) {
            response = res.when()
                    .log().all()
                    .post(resourceAPI.getResource());
        } else if (method.equalsIgnoreCase("GET")) {
            response = res.when()
                    .log().all()
                    .get(resourceAPI.getResource());
        }

        response = response.then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .extract()
                .response();

	}
	@Then("the API call got success with status code {int}")
	public void the_api_call_got_success_with_status_code(Integer int1) {
	assertEquals(response.statusCode(), 200);
	}
	@And("{string} in response body is {string}")
	public void in_response_body_is(String keyvalue, String Expectedvalue) {
	
	assertEquals(getJsonPath(response, keyvalue),Expectedvalue);
	}
	
	
	@Then("verify place Id created maps to {string} using {string}")
	public void verify_place_id_created_maps_to_using(String expectedname, String resource) throws IOException {
	 place_id= getJsonPath(response, "place_id");
	res =given().spec(requestSpecification()).queryParam("place_id",place_id);
	user_calls_with_post_http_request(resource, "GET");
	  String actualname=getJsonPath(response, "name");
	  assertEquals(actualname, expectedname);
	}

	@Given("DeletePlace Payload")
	public void deleteplace_Payload() throws IOException {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("Deleting Place ID: " + place_id);
	    res = given()
	    		.log().all()
	    		.spec(requestSpecification()).body(data.deletePlacePayload(place_id));
	}


}
