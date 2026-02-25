package com.petstore.api.steps;

import com.petstore.api.factory.PetFactory;
import com.petstore.api.model.ErrorResponse;
import com.petstore.api.model.pet.Pet;
import com.petstore.api.service.PetService;
import io.qameta.allure.Allure;
import io.restassured.response.Response;

public class PetSteps {

    private final PetService petService;

    public PetSteps(PetService petService) {
        this.petService = petService;
    }

    //--------------------------------------------------- Create Pet ---------------------------------------------------

    public Pet createPet(Pet pet) {
        return Allure.step("Create a new pet via API", () ->
                petService.createPet(pet)
                        .then()
                        .statusCode(200)
                        .extract()
                        .as(Pet.class)
        );
    }

    public Integer createRandomPetAndReturnId() {
        return Allure.step("Create random pet", () -> {
            Pet pet = PetFactory.getRandomPet();
            Pet createdPet = createPet(pet);
            return createdPet.getId();
        });
    }

    public int createPetExpectingFailure(Pet pet) {
        return Allure.step("Try to create pet with missing required fields", () ->
                petService.createPet(pet)
                        .getStatusCode()
        );
    }

    //---------------------------------------------------- Get Pet -----------------------------------------------------

    public Pet getPet(Integer petId) {
        return Allure.step("Get pet by ID: " + petId, () ->
                petService.getPetById(petId)
                        .then()
                        .statusCode(200)
                        .extract()
                        .as(Pet.class)
        );
    }

    public ErrorResponse getPetExpectingError(Integer petId) {
        return Allure.step("Get pet by non-existent ID: " + petId, () -> {
            Response response = petService.getPetById(petId);
            ErrorResponse error = response.as(ErrorResponse.class);
            error.setStatusCode(response.getStatusCode());
            return error;
        });
    }

    //--------------------------------------------------- Update Pet ---------------------------------------------------

    public Pet updatePet(Pet pet) {
        return Allure.step("Update existing pet via API", () ->
                petService.updatePet(pet)
                        .then()
                        .statusCode(200)
                        .extract()
                        .as(Pet.class)
        );
    }

    public ErrorResponse updatePetExpectingError(Pet pet) {
        return Allure.step("Update non-existent pet with ID: " + pet.getId(), () -> {
            Response response = petService.updatePet(pet);
            ErrorResponse error = response.as(ErrorResponse.class);
            error.setStatusCode(response.getStatusCode());
            return error;
        });
    }

    //--------------------------------------------------- Delete Pet ---------------------------------------------------

    public void deletePet(Integer petId) {
        Allure.step("Delete pet with ID: " + petId, () ->
                petService.deletePet(petId)
                        .then()
                        .statusCode(200)
        );
    }

    public Integer createAndDeletePet() {
        return Allure.step("Create and delete a random pet", () -> {
            Integer petId = createRandomPetAndReturnId();
            deletePet(petId);
            return petId;
        });
    }

    public ErrorResponse deletePetExpectingError(Integer petId) {
        return Allure.step("Delete non-existent pet with ID: " + petId, () -> {
            Response response = petService.deletePet(petId);

            ErrorResponse errorResponse = new ErrorResponse();
            errorResponse.setStatusCode(response.getStatusCode());

            String body = response.getBody().asString();

            if (body != null && !body.isBlank()) {
                ErrorResponse parsed = response.as(ErrorResponse.class);
                errorResponse.setCode(parsed.getCode());
                errorResponse.setType(parsed.getType());
                errorResponse.setMessage(parsed.getMessage());
            }

            return errorResponse;
        });
    }
}
