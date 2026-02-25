package com.petstore.api.factory;

import com.petstore.api.model.pet.Category;
import com.petstore.api.model.pet.Pet;
import com.petstore.api.model.pet.Tag;
import com.petstore.api.enums.PetStatus;

import java.util.Collections;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

public class PetFactory {

    private static final AtomicInteger ID_GENERATOR = new AtomicInteger(new Random().nextInt(1000));

    public static Pet buildPet(String name, PetStatus status, Category category) {
        return Pet.builder()
                .id(ID_GENERATOR.incrementAndGet())
                .name(name)
                .status(status.name())
                .category(category)
                .tags(Collections.singletonList(
                        Tag.builder()
                                .id(new Random().nextInt(100))
                                .name("Tag_" + name)
                                .build()
                ))
                .photoUrls(Collections.emptyList())
                .build();
    }

    public static Pet buildPetWithMissingRequiredFields() {
        return Pet.builder()
                .id(null)
                .category(null)
                .name(null)
                .photoUrls(null)
                .tags(null)
                .status(null)
                .build();
    }

    public static Pet getRandomPet() {
        String name = "Pet_" + ID_GENERATOR.incrementAndGet();
        PetStatus[] statuses = PetStatus.values();
        PetStatus status = statuses[new Random().nextInt(statuses.length)];

        Category category = Category.builder()
                .id(new Random().nextInt(100))
                .name("Category_" + name)
                .build();

        return buildPet(name, status, category);
    }
}
