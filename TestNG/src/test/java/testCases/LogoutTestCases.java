package testCases;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import DriverRepo.ConfigDriver;
import utility.GenericMethods;
import utility.SuiteSetup;

public class LogoutTestCases extends SuiteSetup {

    private static final Logger log = LogManager.getLogger(LogoutTestCases.class);

    @BeforeMethod
    public void setupTest() {
        log.info("Clearing session and navigating to base URL before each test");
        ConfigDriver.getDriver().manage().deleteAllCookies();
        GenericMethods.launchUrl(GenericMethods.readPropertiesFile().getProperty("url"));
        ConfigDriver.getDriver().navigate().refresh();
    }

    // ===================== POSITIVE TEST CASES =====================

    @Test(priority = 1, description = "Verify successful login and logout",
            groups = {"logout", "smoke"})
    public void verifySuccessfulLogout() {
        log.info("TC-LO01: Verify successful login and logout");

        homePage.clickMyAccounts();
        homePage.clickLogin();
        login.loginUser("dc@gmail.com", "Test@01");

        Assert.assertTrue(
            login.isLoginSuccessful(),
            "TC-LO01 FAILED: Login failed before logout attempt"
        );

        homePage.clickMyAccounts();
        logoutPage.clickLogout();

        Assert.assertTrue(
            logoutPage.isLogoutSuccessful(),
            "TC-LO01 FAILED: Logout page not displayed"
        );
        log.info("TC-LO01 PASSED");
    }
}
