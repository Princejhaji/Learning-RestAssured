import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import java.util.HashMap;
import org.testng.annotations.Test;  


public class HttpRequest {
	

	@Test
	void getList() {
		given()
		.when()
		  .get("https://jsonplaceholder.typicode.com/posts/1")
		.then()
		    .statusCode(200)
		    .body("userId", equalTo(1))
		    .log().all();
	}
	
	@Test
	void postList() {
		
		HashMap<String, Object> data = new HashMap<>();

		data.put("userId", 76);
		data.put("id", 22);
		data.put("title", "sunt aut facere repellat provident occaecati excepturi optio reprehenderit");
		data.put("body", "quia et suscipit\nsuscipit recusandae consequuntur expe");
		
		
		
		given()
		  .contentType("application/json")
		  .body(data)
		.when()
		   .post("https://jsonplaceholder.typicode.com/posts")
		.then()
		   .statusCode(201)
		   .log().all();
	}
	
	@Test
	void updateList() {
		HashMap<String, Object> data2 = new HashMap<>();
		data2.put("title", "Changed");
		
		given()
		   .contentType("application/json")
		   .body(data2)
		.when()
		   .put("https://jsonplaceholder.typicode.com/posts/76")
		.then()
		   .statusCode(200)
		   .log().all();
	}
}
