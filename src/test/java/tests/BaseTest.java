package tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import utilities.Driver;
import utilities.Log4j;
import utilities.ExtentReportManager;

@Listeners(listeners.TestNGListeners.class)  // RetryAnalyzer için listener bağlandıysa bu satır olmalı
public class BaseTest {

    @BeforeMethod
    public void setUp() {
        Driver.getDriver(); // driver başlatılır
        Log4j.info("Test başlatıldı.");
        ExtentReportManager.startTest(getClass().getSimpleName()); // rapor için
    }

    @AfterMethod
    public void tearDown() {
        Log4j.info("Test sonlandırıldı.");
        ExtentReportManager.endTest(); // raporu kapat
        Driver.quitDriver(); // driver kapat
    }
}





