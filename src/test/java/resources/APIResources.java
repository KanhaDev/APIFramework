package resources;

public enum APIResources {

	// We have to declare comma separated
	AddPlaceAPI("add/json"), GetPlaceAPI("get/json"), DeletePlaceAPI("delete/json");

	private String resource;

	APIResources(String resource) {
		this.resource = resource;
	}
	
	public String getResource() {
		return resource;
	}

}
