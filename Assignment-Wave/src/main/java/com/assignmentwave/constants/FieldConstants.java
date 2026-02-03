package com.assignmentwave.constants;

public class FieldConstants {

    private FieldConstants() {}

    public static String getLabelFromApi(String apiName) {

        if (apiName == null || apiName.isBlank()) {
            throw new IllegalArgumentException("Field API name cannot be null or empty");
        }

        return apiName.replaceAll("__(c|r)$", "").replace("_", " ");
    }
}
