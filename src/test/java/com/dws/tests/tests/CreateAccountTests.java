package com.dws.tests.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CreateAccountTests extends TestBase {

    @Test
    public void newUserRegisterPositiveTest() {
        app.getUser().clickOnRegisterLink();
        app.getUser().fillRegisterForm("Ekaterina", "Ivanov", app.getUser().newEmail(), "Qwerty123!");
        app.getUser().clickOnRegisterButton();
        Assert.assertTrue(app.getUser().isEmailInHeaderPresent());
    }


}
