package tests;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import utilities.ConfigReader;
import utilities.Driver;
import utilities.ReusableMethods;

public class SampleTest {

    @Test
    public void testExample() {
        // Siteye git
        Driver.getDriver().get(ConfigReader.getProperty("url")); // config'den url alır

        // Sayfa başlığı kontrolü
        String actualTitle = Driver.getDriver().getTitle();
        System.out.println("Title: " + actualTitle);

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(actualTitle.contains("Google")); // örnek doğrulama

        // Screenshot al
        ReusableMethods.getScreenshot("sample_test");

        softAssert.assertAll();
        Driver.closeDriver();
    }
}



