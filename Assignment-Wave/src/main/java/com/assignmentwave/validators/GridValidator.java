package com.assignmentwave.validators;

import com.assignmentwave.constants.FieldConstants;
import com.assignmentwave.logging.Log;
import org.apache.logging.log4j.Logger;

import java.util.List;

import static com.codeborne.selenide.Selenide.$$x;

public class GridValidator {

    private static final Logger log = Log.getLogger(GridValidator.class);

    private GridValidator() {}

    private static List<String> getGridHeaderTexts() {
        List<String> headers = $$x("//button[@data-testid='grid-column-header']").texts();

        log.info("Current grid headers: {}", headers);
        return headers;
    }

    public static void verifyFieldPresent(String fieldApiName) {

        String label = FieldConstants.getLabelFromApi(fieldApiName);
        List<String> headers = getGridHeaderTexts();

        if (headers.contains(label)) {
            log.info("Field '{}' is present in grid", label);
        } else {
            throw new AssertionError("Expected field '" + label + "' not found in grid. Found headers: " + headers);
        }
    }

    public static void verifyFieldNotPresent(String fieldApiName) {

        String label = FieldConstants.getLabelFromApi(fieldApiName);
        List<String> headers = getGridHeaderTexts();

        if (!headers.contains(label)) {
            log.info("Field '{}' is NOT present in grid", label);
        } else {
            throw new AssertionError("Field '" + label + "' should NOT be present in grid. Found headers: " + headers);
        }
    }
}
