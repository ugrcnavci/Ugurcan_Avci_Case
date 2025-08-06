package api.tests;

import api.base.BaseTest;
import api.payload.PetPayload;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;

import java.util.Map;
import java.util.Random;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class PetTests extends BaseTest {

    private static int petId;

    @BeforeAll
    public static void generateRandomPetId() {
        petId = new Random().nextInt(900000) + 100000; // 6 haneli random ID (100000–999999)
        System.out.println("Generated petId: " + petId);
    }

    @Test
    @Order(1)
    public void testAddPet() {
        Map<String, Object> payload = PetPayload.createPetPayload(petId, "Ramiz", "available");

        Response response =
                given()
                        .log().all()
                        .contentType(ContentType.JSON)
                        .body(payload)
                        .when()
                        .post("/pet")
                        .then()
                        .log().body() // Response log
                        .statusCode(200)
                        .extract().response();

        Assertions.assertEquals(petId, response.jsonPath().getInt("id"));
        Assertions.assertEquals("Ramiz", response.jsonPath().getString("name"));
        Assertions.assertEquals("available", response.jsonPath().getString("status"));
    }

    @Test
    @Order(2)
    public void testGetPetById() {
        Response response =
                given()
                        .log().all()
                        .pathParam("petId", petId)
                        .when()
                        .get("/pet/{petId}")
                        .then()
                        .log().body()
                        .statusCode(200)
                        .extract().response();

        Assertions.assertEquals(petId, response.jsonPath().getInt("id"));
        Assertions.assertEquals("Ramiz", response.jsonPath().getString("name"));
    }

    @Test
    @Order(3)
    public void testUpdatePet() {
        Map<String, Object> payload = PetPayload.createPetPayload(petId, "Ramiz Updated", "sold");

        Response response =
                given()
                        .log().all()
                        .contentType(ContentType.JSON)
                        .body(payload)
                        .when()
                        .put("/pet")
                        .then()
                        .log().body()
                        .statusCode(200)
                        .extract().response();

        Assertions.assertEquals("Ramiz Updated", response.jsonPath().getString("name"));
        Assertions.assertEquals("sold", response.jsonPath().getString("status"));
    }

    @Test
    @Order(4)
    public void testFindByStatus() {
        Response response =
                given()
                        .log().all()
                        .queryParam("status", "sold")
                        .when()
                        .get("/pet/findByStatus")
                        .then()
                        .log().body()
                        .statusCode(200)
                        .extract().response();

        Assertions.assertTrue(response.jsonPath().getList("id").size() > 0);
    }

    @Test
    @Order(5)
    public void testDeletePet() {
        Response response =
                given()
                        .log().all()
                        .pathParam("petId", 123456789)
                        .when()
                        .delete("/pet/{petId}")
                        .then()
                        .log().body()
                        .statusCode(200)
                        .extract().response();

        Assertions.assertEquals(String.valueOf(petId), response.jsonPath().getString("message"));
    }

    @Test
    @Order(6)
    public void testGetPetByIdNotFound() {
        Response response =
                given()
                        .log().all()
                        .pathParam("petId", "1122334455")
                        .when()
                        .get("/pet/{petId}")
                        .then()
                        .log().body()
                        .statusCode(404)
                        .extract().response();

        Assertions.assertEquals("Pet not found", response.jsonPath().getString("message"));
    }

    @Test
    @Order(7)
    public void testUpdatePetWithForm() {
        Response response =
                given()
                        .log().all()
                        .contentType(ContentType.URLENC)
                        .formParam("name", "FormUpdate")
                        .formParam("status", "pending")
                        .pathParam("petId", petId)
                        .when()
                        .post("/pet/{petId}")
                        .then()
                        .log().body()
                        .statusCode(anyOf(is(200), is(404)))
                        .extract().response();

        System.out.println("Form update response message: " + response.jsonPath().getString("message"));
    }

    @Test
    @Order(8)
    public void testUploadImage() {
        Response response =
                given()
                        .log().all()
                        .multiPart("file", "Test image content".getBytes(), "image/png")
                        .pathParam("petId", petId)
                        .when()
                        .post("/pet/{petId}/uploadImage")
                        .then()
                        .log().body()
                        .statusCode(anyOf(is(200), is(404)))
                        .extract().response();

        System.out.println("Upload response: " + response.asString());
    }

    @Test
    @Order(9)
    public void testDeletePetByIdNotFound() {
        Response response =
                given()
                        .log().all()
                        .pathParam("petId", 1122334455)
                        .when()
                        .delete("/pet/{petId}")
                        .then()
                        .log().body()
                        .statusCode(404)
                        .extract().response();
    }

    @Test
    @Order(10)
    public void testNotFindByInvalidStatus() {
        Response response =
                given()
                        .log().all()
                        .queryParam("status", "AAAA")
                        .when()
                        .get("/pet/findByStatus")
                        .then()
                        .log().body()
                        .statusCode(200)
                        .extract().response();

        Assertions.assertTrue(response.jsonPath().getList("id").size() < 1);
    }
}