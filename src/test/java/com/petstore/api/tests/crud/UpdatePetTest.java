package com.petstore.api.tests.crud;

import com.petstore.api.enums.PetStatus;
import com.petstore.api.factory.PetFactory;
import com.petstore.api.model.ErrorResponse;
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
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static com.petstore.api.constants.AssertionsMessages.*;
import static com.petstore.api.constants.PetApiErrorConstants.ERROR_MSSG;
import static com.petstore.api.constants.PetApiErrorConstants.PET_NOT_FOUND_MSSG;
import static io.qameta.allure.SeverityLevel.CRITICAL;
import static io.qameta.allure.SeverityLevel.NORMAL;

@Feature("Petstore API")
@Story("Update Pet")
@ExtendWith(SoftAssertionsExtension.class)
public class UpdatePetTest extends BaseApiTest {

    @InjectSoftAssertions
    SoftAssertions softly;

    @Test
    @Description("Verify that an existing pet can be updated successfully")
    @Severity(CRITICAL)
    void updatePetPositive() {
        Pet pet = PetFactory.getRandomPet();

        Pet createdPet = petSteps.createPet(pet);

        createdPet.setName(createdPet.getName() + "_updated");
        createdPet.setStatus(PetStatus.sold.name());

        Pet updatedPet = petSteps.updatePet(createdPet);

        Allure.step("Validate that the pet was updated correctly", () -> {
            softly.assertThat(updatedPet.getId())
                    .as("Pet ID should remain the same")
                    .isEqualTo(createdPet.getId());

            softly.assertThat(updatedPet.getName())
                    .as("Pet name should be updated")
                    .isEqualTo(createdPet.getName());

            softly.assertThat(updatedPet.getStatus())
                    .as("Pet status should be updated")
                    .isEqualTo(createdPet.getStatus());
        });
    }

    @ParameterizedTest
    @CsvSource("999998")
    @Description("Verify that API returns 404 with proper error message when updating a pet with non-existent ID")
    @Issue("BUG")
    @Severity(NORMAL)
    void updateNonExistentPet(String nonExistentPetId) {
        Pet pet = PetFactory.getRandomPet();

        pet.setId(Integer.parseInt(nonExistentPetId));

        ErrorResponse response = petSteps.updatePetExpectingError(pet);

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
