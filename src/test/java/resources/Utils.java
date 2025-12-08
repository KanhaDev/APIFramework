package resources;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Properties;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Utils {
	//declaring as static to tell java that do not create new instance each time but to use same variable
	static RequestSpecification requestSpec;

	public RequestSpecification requestSpecification() throws IOException {

		// Here we are implementing logging feature addFilter method
		// Here it will check if it already have some requestSpec or not means if Test
		// case have multiple parameter then it will not generate it again
		if (requestSpec == null) {
			PrintStream log = new PrintStream(new FileOutputStream("logging.txt"));
			requestSpec = new RequestSpecBuilder().setBaseUri(getGlobalProperties("baseURI"))
					.setBasePath(getGlobalProperties("basePath")).setContentType(ContentType.JSON).addQueryParam("key", "qaclick123")
					.addFilter(RequestLoggingFilter.logRequestTo(log))
					.addFilter(ResponseLoggingFilter.logResponseTo(log)).build();
		}
		return requestSpec;

	}

	public static String getGlobalProperties(String key) throws IOException {
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(
				"/Users/kanhaiya/Desktop/JavaCode/APIFramework/src/test/java/resources/global.properties");
		prop.load(fis);
		String value = prop.getProperty(key).toString();
		return value;
	}
	
	public String getJsonPathValue(Response response, String key) {
		String res = response.asString();
		JsonPath js = new JsonPath(res);
		String value = js.get(key).toString();
		return value;
	}
	public String apiResource(String resource) {
		// Creating enum class object with the value resource
		APIResources apiRes = APIResources.valueOf(resource);
		return apiRes.getResource();
	}

}
