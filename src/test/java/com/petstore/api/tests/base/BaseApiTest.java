package com.petstore.api.tests.base;

import com.petstore.api.service.PetService;
import com.petstore.api.steps.PetSteps;
import org.junit.jupiter.api.BeforeEach;


public abstract class BaseApiTest {

    protected PetSteps petSteps;

    @BeforeEach
    void initSteps() {
        petSteps = new PetSteps(pets());
    }

    private static final ThreadLocal<PetService> petService =
            ThreadLocal.withInitial(PetService::new);

    public static PetService pets() {
        return petService.get();
    }
}