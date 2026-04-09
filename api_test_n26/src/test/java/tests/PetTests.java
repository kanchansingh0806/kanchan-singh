package tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PetTests {

    String baseUrl = "https://petstore.swagger.io/v2";
    int petId = 101;

    @Test(priority = 1)
    public void createPet() {
        JSONObject body = new JSONObject();
        body.put("id", petId);
        body.put("name", "Dog");
        body.put("status", "available");
        body.put("photoUrls", new String[]{"url1"});

        Response response = RestAssured
                .given()
                .header("Content-Type", "application/json")
                .body(body.toString())
                .post(baseUrl + "/pet");

        Assert.assertEquals(response.getStatusCode(), 200);
        System.out.println("Create Response: " + response.asString());
    }

    @Test(priority = 2, dependsOnMethods = "createPet")
    public void getPet() {
        Response response = RestAssured
                .given()
                .get(baseUrl + "/pet/" + petId);

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("id"), petId);

        System.out.println("Get Response: " + response.asString());
    }

    @Test(priority = 3)
    public void updatePet() {
        JSONObject body = new JSONObject();
        body.put("id", petId);
        body.put("name", "UpdatedDog");
        body.put("status", "sold");

        Response response = RestAssured
                .given()
                .header("Content-Type", "application/json")
                .body(body.toString())
                .put(baseUrl + "/pet");

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("name"), "UpdatedDog");

        System.out.println("Update Response: " + response.asString());
    }

    @Test(priority = 4)
    public void deletePet() {
        Response response = RestAssured
                .given()
                .delete(baseUrl + "/pet/" + petId);

        Assert.assertEquals(response.getStatusCode(), 200);

        System.out.println("Delete Response: " + response.asString());
    }
}
