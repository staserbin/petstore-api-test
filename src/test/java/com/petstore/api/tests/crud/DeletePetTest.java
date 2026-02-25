package com.petstore.api.tests.crud;

import com.petstore.api.model.ErrorResponse;
import com.petstore.api.tests.base.BaseApiTest;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.Story;
import org.assertj.core.api.junit.jupiter.SoftAssertionsExtension;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static io.qameta.allure.SeverityLevel.CRITICAL;
import static io.qameta.allure.SeverityLevel.NORMAL;
import static org.junit.jupiter.api.Assertions.assertEquals;

@Feature("Petstore API")
@Story("Delete Pet")
@ExtendWith(SoftAssertionsExtension.class)
public class DeletePetTest extends BaseApiTest {

    @Test
    @Description("Verify that an existing pet can be deleted successfully")
    @Severity(CRITICAL)
    public void deleteExistingPetTest() {
        petSteps.createAndDeletePet();
    }

    @Test
    @Description("Verify that API returns 404 with proper error message when deleting a pet with non-existent ID")
    @Severity(NORMAL)
    void deleteNonExistentPet() {
        Integer petId = petSteps.createAndDeletePet();

        ErrorResponse response = petSteps.deletePetExpectingError(petId);

        Allure.step("Verify that a 404 error code is returned when trying to delete a non-existent pet");
        assertEquals(404, response.getStatusCode(), "API should return 404 for non-existent pet");
    }
}
