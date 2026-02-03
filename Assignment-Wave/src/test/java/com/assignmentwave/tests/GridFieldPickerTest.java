package com.assignmentwave.tests;

import com.assignmentwave.base.BaseTest;
import com.assignmentwave.logging.Log;
import com.assignmentwave.validators.GridValidator;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class GridFieldPickerTest extends BaseTest {

    private static final Logger log = Log.getLogger(GridFieldPickerTest.class);

    @DataProvider(name = "fieldData")
    public Object[][] fieldData() {
        return new Object[][]{
//                { new String[]{"Test_Company__c"} },
                { new String[]{"Test_Age__c", "Test_Company__c"} }
        };
    }

    private void openFieldPicker() {
        gridPage.openGrid();
        gridPage.hideSidebar();
        gridPage.openViewMenu();
        gridPage.clickAddFields();
        fieldPickerPage.verifyFieldPickerOpen();
    }

    @Test(dataProvider = "fieldData", priority = 1)
    public void addFieldToGrid(String[] fields) {

        log.info("===== START TEST: Add Field(s) =====");
        log.info("Fields to add: {}", (Object) fields);

        openFieldPicker();

        for (String field : fields) {
            fieldPickerPage.checkField(field);
        }

        fieldPickerPage.clickUpdateFields();
        fieldPickerPage.verifyFieldPickerClosed();

        for (String field : fields) {
            GridValidator.verifyFieldPresent(field);
        }

        log.info("===== END TEST: Add Field(s) =====");
    }

    @Test(dataProvider = "fieldData", priority = 2)
    public void removeFieldFromGrid(String[] fields) {

        log.info("===== START TEST: Remove Field(s) =====");
        log.info("Fields to remove: {}", (Object) fields);

        openFieldPicker();

        for (String field : fields) {
            fieldPickerPage.uncheckField(field);
        }

        fieldPickerPage.clickUpdateFields();
        fieldPickerPage.verifyFieldPickerClosed();

        for (String field : fields) {
            GridValidator.verifyFieldNotPresent(field);
        }

        log.info("===== END TEST: Remove Field(s) =====");
    }

}
