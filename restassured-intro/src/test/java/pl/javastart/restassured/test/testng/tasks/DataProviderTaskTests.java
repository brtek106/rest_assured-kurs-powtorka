package pl.javastart.restassured.test.testng.tasks;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pl.javastart.main.pojo.Category;
import pl.javastart.main.pojo.Pet;
import pl.javastart.main.pojo.Tag;
import pl.javastart.restassured.test.tasks.TestBase;

import java.util.Collections;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

public class DataProviderTaskTests extends TestBase {

    @Test(dataProvider = "petStatusData")
    public void givenPetStatusWhenPetIsCreatedThenPetWithPetStatusIsAvailableTest(String petStatus) {
        Category category = new Category();
        category.setId(1);
        category.setName("dogs");

        Tag tag = new Tag();
        tag.setId(1);
        tag.setName("dogs-category");

        Pet pet = new Pet();
        pet.setId(4545);
        pet.setCategory(category);
        pet.setPhotoUrls(Collections.singletonList("http://photos.com/dog1.jpg"));
        pet.setTags(Collections.singletonList(tag));
        pet.setStatus(petStatus);

        String actualPetStatus = given().body(pet).contentType("application/json")
                .when().post("pet")
                .then().statusCode(200).extract().jsonPath().getString("status");

        assertEquals(actualPetStatus, pet.getStatus(), "Pet status is not as expected");
    }

    @DataProvider(name = "petStatusData")
    public Object[][] petStatusDataProvider() {
        return new Object[][]{
                {"available"},
                {"pending"},
                {"sold"}
        };
    }
}
