package stepDefinitions;

import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;

public class UserSteps {

    private static final String API_KEY = "reqres_2e1b8ef0ba0f44018dd6e80f0544c891";
    private Response response;
    private String payload;

    @Given("the base URI is {string}")
    public void setBaseURI(String uri) {
        RestAssured.baseURI = uri;
    }

    @Given("I have the payload:")
    public void setPayload(String body) {
        this.payload = body;
    }

    @When("I send a GET request to {string}")
    public void sendGet(String endpoint) {
        response = given()
                .header("Content-Type", "application/json")
                .header("x-api-key", API_KEY)
                .header("X-Reqres-Env", "prod")
                .get(endpoint);
    }

    @When("I send a PUT request to {string}")
    public void sendPut(String endpoint) {
        response = given()
                .header("Content-Type", "application/json")
                .header("x-api-key", API_KEY)
                .header("X-Reqres-Env", "prod")
                .body(payload)
                .put(endpoint);
    }

    @Then("the response status code should be {int}")
    public void verifyStatusCode(int expectedCode) {
        int actualCode = response.getStatusCode();
        System.out.println("Status Code: " + actualCode);
        assertEquals(actualCode, expectedCode);
    }

    @Then("I print the first name from the response")
    public void printFirstName() {
        String firstName = response.jsonPath().getString("data.first_name");
        System.out.println("First Name: " + firstName);
        assertNotNull(firstName, "First name was null");
    }

    @Then("I print the URL from the response")
    public void printUrl() {
        String url = response.jsonPath().getString("support.url");
        System.out.println("Support URL: " + url);
        assertNotNull(url, "URL was null");
    }

    @Then("I print the updated email from the response")
    public void printUpdatedEmail() {
        String email = response.jsonPath().getString("email");
        System.out.println("Updated Email: " + email);
        assertNotNull(email, "Email was null");
    }

    @Then("I print the last name from the response")
    public void printLastName() {
        String lastName = response.jsonPath().getString("last_name");
        System.out.println("Last Name after delete: " + lastName);
    }
}
