package com.assignmentwave.utils;

import com.assignmentwave.logging.Log;
import com.codeborne.selenide.SelenideElement;
import org.apache.logging.log4j.Logger;

import static com.codeborne.selenide.Selenide.$x;

public class ElementUtils {

    private static final Logger log = Log.getLogger(ElementUtils.class);

    private ElementUtils() {}

    public static SelenideElement checkboxByFieldId(String fieldId) {
        log.info("Locating checkbox for fieldId: {}", fieldId);
        return $x("//input[@type='checkbox' and contains(@id,'" + fieldId + "')]");
    }
}
