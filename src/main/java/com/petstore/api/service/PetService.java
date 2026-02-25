package com.petstore.api.service;

import com.petstore.api.client.RestClient;
import com.petstore.api.config.Endpoints;
import com.petstore.api.model.pet.Pet;
import io.restassured.response.Response;

public class PetService extends RestClient {

    // POST /pet - Add a new pet to the store
    public Response createPet(Pet pet) {
        return requestWithBody(pet)
                .post(Endpoints.PET);
    }

    // PUT /pet - Update an existing pet
    public Response updatePet(Pet pet) {
        return requestWithBody(pet)
                .put(Endpoints.PET);
    }

    // GET /pet/{petId} - Find pet by ID
    public Response getPetById(Integer petId) {
        return defaultRequest()
                .get(Endpoints.PET + "/" + petId);
    }

    // DELETE /pet/{petId} - Delete a pet (w/o api_key)
    public Response deletePet(long petId) {
        return defaultRequest()
                .delete(Endpoints.PET + "/" + petId);
    }
}
