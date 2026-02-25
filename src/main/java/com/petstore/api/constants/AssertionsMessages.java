package com.petstore.api.constants;

public final class AssertionsMessages {

    public static final String PET_ID_NOT_NULL = "Pet ID should not be null";
    public static final String PET_NAME_MATCH = "Pet name should match";
    public static final String PET_STATUS_MATCH = "Pet status should match";
    public static final String PET_CATEGORY_MATCH = "Category name should match";

    public static final String ERROR_TYPE = "Error type should be 'error'";
    public static final String ERROR_NOT_FOUND = "Error message should be 'Pet not found'";
    public static final String ERROR_NOT_EXIST = "API should return 404 for non-existent pet ID";
}
