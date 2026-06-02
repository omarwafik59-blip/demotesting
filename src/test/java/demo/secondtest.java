package demo;

import org.testng.annotations.Test;

public class secondtest {

    @Test(groups = "regression")
    public void secondRegressionTest() {
        System.out.println("SecondTest - Regression");
    }

    @Test(groups = "smoke")
    public void secondSmokeTest() {
        System.out.println("SecondTest - Smoke");
    }
}