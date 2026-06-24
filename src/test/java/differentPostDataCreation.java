import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import java.util.HashMap;
import org.json.JSONObject;
import org.testng.annotations.Test;  



public class differentPostDataCreation {
    
	void LearningHashMap() {
		//HashMaps
		//Create object using HashMap class
    	HashMap<String, Object> data21 = new HashMap<>();
		data21.put("userId", 33);
		data21.put("id", 20);
		data21.put("title", "using HashMap class to create Post request Data");
		data21.put("body", "Learning Post req Data creation types");
		
		given()
		 .contentType("application/json")
		 .body(data21)
		.when()
		 .post("https://jsonplaceholder.typicode.com/posts")
		.then()
		  .statusCode(201);
	}
    
    //JSONObject
    //Creating object using JSONObject Class
    void LearningJSONObject() {
    	      JSONObject data22 = new JSONObject();
    	      data22.put("userId", 34);
    	      data22.put("id" , 21);
    	      data22.put("title" , "using JSON object for creating post req data");
    	      data22.put("body" , "Learning Post req data creation using JSONObject");
    	      
    	      given()
    	        .contentType("application/json")
    	        .body(data22.toString())
    	      .when()
    	        .post("https://jsonplaceholder.typicode.com/posts")
    	      .then()
    	         .statusCode(201)
    	         .log().all();
    	      
    	      
    }
    
    //POJO-Class to create the data for post req
    void LearningPojoClass() {
    	  pojo_postDataCreation data23 = new pojo_postDataCreation();
    	  data23.setUserId(35);
    	  data23.setId(21);
    	  data23.setTitle("using POJO class to create post req data");
    	  data23.setBody("Learning pojo method to create data");

	      given()
	        .contentType("application/json")
	        .body(data23.toString())
	      .when()
	        .post("https://jsonplaceholder.typicode.com/posts")
	      .then()
	         .statusCode(201)
	         .log().all();
    	  
    }
    

}
