package demo;

import org.testng.annotations.Test;

public class firsttest {

    @Test(groups = "regression")
    public void firstRegressionTest() {
        System.out.println("FirstTest - Regression");
    }

    @Test(groups = "smoke")
    public void firstSmokeTest() {
        System.out.println("FirstTest - Smoke");
    }
}