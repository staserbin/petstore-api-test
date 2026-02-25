package com.petstore.api.tests.crud;

import com.petstore.api.factory.PetFactory;
import com.petstore.api.model.pet.Pet;
import com.petstore.api.tests.base.BaseApiTest;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Issue;
import io.qameta.allure.Severity;
import io.qameta.allure.Story;
import org.assertj.core.api.SoftAssertions;
import org.assertj.core.api.junit.jupiter.InjectSoftAssertions;
import org.assertj.core.api.junit.jupiter.SoftAssertionsExtension;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static com.petstore.api.constants.AssertionsMessages.*;
import static io.qameta.allure.SeverityLevel.CRITICAL;
import static io.qameta.allure.SeverityLevel.NORMAL;
import static org.junit.jupiter.api.Assertions.*;

@Feature("Petstore API")
@Story("Create Pet")
@ExtendWith(SoftAssertionsExtension.class)
public class CreatePetTest extends BaseApiTest {

    @InjectSoftAssertions
    SoftAssertions softly;

    @Test
    @Description("Verify that a new pet can be successfully created via POST /pet")
    @Severity(CRITICAL)
    void createPetSuccess() {
        Pet pet = PetFactory.getRandomPet();

        Pet createdPet = petSteps.createPet(pet);

        Allure.step("Validate that the pet was created correctly", () -> {
            softly.assertThat(createdPet.getId())
                    .as(PET_ID_NOT_NULL)
                    .isNotNull();

            softly.assertThat(createdPet.getName())
                    .as(PET_NAME_MATCH)
                    .isEqualTo(pet.getName());

            softly.assertThat(createdPet.getStatus())
                    .as(PET_STATUS_MATCH)
                    .isEqualTo(pet.getStatus());

            softly.assertThat(createdPet.getCategory().getName())
                    .as(PET_CATEGORY_MATCH)
                    .isEqualTo(pet.getCategory().getName());
        });
    }

    @Test
    @Description("Verify API behavior when creating pet with invalid status")
    @Issue("BUG")
    @Severity(NORMAL)
    void createPetWithInvalidStatus() {
        Pet pet = PetFactory.getRandomPet();
        pet.setStatus("invalid_status");

        int statusCode = petSteps.createPetExpectingFailure(pet);

        assertTrue(statusCode >= 400, "API should return client error for the wrong status value");
    }

    @Test
    @Description("Verify API behavior when creating pet when required fields are missing")
    @Issue("BUG")
    @Severity(CRITICAL)
    void createPetWithMissingRequiredFields() {
        Pet pet = PetFactory.buildPetWithMissingRequiredFields();

        int statusCode = petSteps.createPetExpectingFailure(pet);

        assertTrue(statusCode >= 400, "API should return client error for missing required fields");
    }
}
