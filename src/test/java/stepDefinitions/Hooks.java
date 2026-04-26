package stepDefinitions;

import java.io.IOException;

import io.cucumber.java.Before;

public class Hooks {

	@Before("@DeletePlace")
	public void beforeScenario() throws IOException, IOException {

		 if (ValidationAPI.place_id == null || ValidationAPI.place_id.isEmpty()) {
			 ValidationAPI v =new ValidationAPI();
			 v.add_place_payload_with("Lee", "Franch", "AADSS");
			 v.user_calls_with_post_http_request("AddPlaceAPI", "POST");
			 v.verify_place_id_created_maps_to_using("Lee", "getPlaceAPI");
		    }
	}
}
