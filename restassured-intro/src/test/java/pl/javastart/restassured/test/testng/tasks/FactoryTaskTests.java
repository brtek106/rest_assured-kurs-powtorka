package pl.javastart.restassured.test.testng.tasks;

import org.testng.annotations.Factory;
import org.testng.annotations.Test;
import pl.javastart.main.pojo.Category;
import pl.javastart.main.pojo.Pet;
import pl.javastart.main.pojo.Tag;
import pl.javastart.restassured.test.tasks.TestBase;

import java.util.Collections;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

public class FactoryTaskTests extends TestBase {
    private String petStatus;
    private String petName;

    public FactoryTaskTests(String petStatus, String petName) {
        this.petStatus = petStatus;
        this.petName = petName;
    }

    @Test
    public void givenPetStatusAndNameWhenPetIsCreatedThenPetWithPetStatusAndNameIsAvailableTest() {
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
        pet.setName(petName);

        Pet actualPet = given().body(pet).contentType("application/json")
                .when().post("pet")
                .then().statusCode(200).extract().as(Pet.class);

        assertEquals(actualPet.getStatus(), pet.getStatus(), "Pet status");
        assertEquals(actualPet.getName(), pet.getName(), "Pet name");
    }

    @Factory
    public static Object[] factoryMethod() {
        FactoryTaskTests firstTestToExecute = new FactoryTaskTests("available", "Reksio");
        FactoryTaskTests secondTestToExecute = new FactoryTaskTests("pending", "Azor");
        FactoryTaskTests thirdTestToExecute = new FactoryTaskTests("sold", "Mieciu");
        return new Object[]{firstTestToExecute, secondTestToExecute, thirdTestToExecute};
    }
}
