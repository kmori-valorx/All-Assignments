package com.assignmentwave.utils;

import com.assignmentwave.logging.Log;
import com.codeborne.selenide.SelenideElement;
import org.apache.logging.log4j.Logger;

public class ActionUtils {

    private static final Logger log = Log.getLogger(ActionUtils.class);

    private ActionUtils() {}

//    public static void click(SelenideElement element) {
//        log.info("Clicking on element");
//        element.scrollTo().click();
//    }

    public static boolean isChecked(SelenideElement checkbox) {
        boolean checked = checkbox.isSelected();
        log.debug("Checkbox checked state: {}", checked);
        return checked;
    }

    public static void check(SelenideElement checkbox) {
        if (!isChecked(checkbox)) {
            log.info("Checkbox is unchecked → checking now");
            checkbox.scrollTo().click();
        } else {
            log.info("Checkbox already checked → skipping");
        }
    }

    public static void uncheck(SelenideElement checkbox) {
        if (isChecked(checkbox)) {
            log.info("Checkbox is checked → unchecking now");
            checkbox.scrollTo().click();
        } else {
            log.info("Checkbox already unchecked → skipping");
        }
    }
}
