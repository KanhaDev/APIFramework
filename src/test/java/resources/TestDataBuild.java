package resources;

import java.util.ArrayList;

import pojo.Location;
import pojo.Place;

public class TestDataBuild {

	public Place addPlacePayload(String name, String language, String address) {
		Location location = new Location();
		location.setLat(-38.383494);
		location.setLng(33.427362);

		Place place = new Place();
		place.setLocation(location);
		place.setAccuracy(50);
		place.setName(name);
		place.setPhone_number("(+91) 983 893 3937");
		ArrayList<String> list = new ArrayList<>();
		list.add("shoe park");
		list.add("shop");
		place.setTypes(list);
		place.setWebsite("http://google.com");
		place.setAddress(address);
		place.setLanguage(language);
		return place;
	}
	
	public String deletePlacePayload(String placeId) {
		return "{\"place_id\":\""+placeId+"\"}";
	}

}
