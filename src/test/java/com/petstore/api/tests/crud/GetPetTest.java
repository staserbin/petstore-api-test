package com.petstore.api.tests.crud;

import com.petstore.api.factory.PetFactory;
import com.petstore.api.model.ErrorResponse;
import com.petstore.api.model.pet.Pet;
import com.petstore.api.tests.base.BaseApiTest;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.Story;
import org.assertj.core.api.SoftAssertions;
import org.assertj.core.api.junit.jupiter.InjectSoftAssertions;
import org.assertj.core.api.junit.jupiter.SoftAssertionsExtension;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static com.petstore.api.constants.AssertionsMessages.*;
import static com.petstore.api.constants.PetApiErrorConstants.ERROR_MSSG;
import static com.petstore.api.constants.PetApiErrorConstants.PET_NOT_FOUND_MSSG;
import static io.qameta.allure.SeverityLevel.CRITICAL;
import static io.qameta.allure.SeverityLevel.NORMAL;

@Feature("Petstore API")
@Story("Get Pet")
@ExtendWith(SoftAssertionsExtension.class)
public class GetPetTest extends BaseApiTest {

    @InjectSoftAssertions
    SoftAssertions softly;

    @Test
    @Description("Verify that an existing pet can be retrieved successfully")
    @Severity(CRITICAL)
    void getPetByIdPositive() {
        Pet pet = PetFactory.getRandomPet();

        Pet createdPet = petSteps.createPet(pet);

        Pet retrievedPet = petSteps.getPet(createdPet.getId());

        Allure.step("Validate that the pet was created correctly", () -> {
            softly.assertThat(retrievedPet.getId())
                    .as(PET_ID_NOT_NULL)
                    .isNotNull();

            softly.assertThat(retrievedPet.getName())
                    .as(PET_NAME_MATCH)
                    .isEqualTo(createdPet.getName());

            softly.assertThat(retrievedPet.getStatus())
                    .as(PET_STATUS_MATCH)
                    .isEqualTo(createdPet.getStatus());

            softly.assertThat(retrievedPet.getCategory().getName())
                    .as(PET_CATEGORY_MATCH)
                    .isEqualTo(createdPet.getCategory().getName());
        });
    }

    @ParameterizedTest
    @CsvSource("999997")
    @Description("Verify that API returns 404 when trying to get a pet with non-existent ID")
    @Severity(NORMAL)
    void getPetByNonExistentId(String nonExistentPetId) {
        ErrorResponse response = petSteps.getPetExpectingError(Integer.parseInt(nonExistentPetId));

        Allure.step("Validate response", () -> {
            softly.assertThat(response.getStatusCode())
                    .as(ERROR_NOT_EXIST)
                    .isEqualTo(404);

            softly.assertThat(response.getType())
                    .as(ERROR_TYPE)
                    .isEqualTo(ERROR_MSSG);

            softly.assertThat(response.getMessage())
                    .as(ERROR_NOT_FOUND)
                    .isEqualTo(PET_NOT_FOUND_MSSG);
        });
    }
}
