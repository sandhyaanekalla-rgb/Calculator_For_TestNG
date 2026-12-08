
package com.student;

import org.testng.Assert;
import org.testng.annotations.*;

public class CalculatorTest extends BaseTest {

    Calculator calculator;

    @BeforeClass
    public void createObject() {
        calculator = new Calculator();
        System.out.println("Calculator object created");
    }

    @Test(priority = 1, groups = {"smoke", "regression"})
    public void addTest() {
        Assert.assertEquals(calculator.add(10, 20), 30);
    }

    @Test(priority = 2, groups = {"regression"})
    public void subtractTest() {
        Assert.assertEquals(calculator.subtract(20, 5), 15);
    }

    @Test(groups = {"regression"},
            dataProvider = "multiplicationData")
    public void multiplyTest(int a, int b, int expected) {
        Assert.assertEquals(calculator.multiply(a, b), expected);
    }

    @DataProvider(name = "multiplicationData", parallel = true)
    public Object[][] multiplicationData() {
        return new Object[][] {
                {2, 3, 6},
                {4, 5, 20},
                {7, 0, 0}
        };
    }

    @Test(
            expectedExceptions = IllegalArgumentException.class,
            groups = {"regression"}
    )
    public void divideByZeroTest() {
        calculator.divide(10, 0);
    }

    @Test(timeOut = 1000, groups = {"regression"})
    public void timeoutTest() {
        Assert.assertTrue(calculator.isEven(100));
    }

    @Test(
            invocationCount = 3,
            threadPoolSize = 3,
            groups = {"parallel-demo"}
    )
    public void repeatedParallelTest() {
        Assert.assertTrue(calculator.isEven(8));
    }

    @Test(enabled = false)
    public void disabledTest() {
        Assert.fail("This test will not execute");
    }

    @Test(groups = {"regression"})
    public void normalTest() {
        Assert.assertTrue(true);
    }

    @Test(dependsOnMethods = {"addTest"},
            groups = {"dependency-demo"})
    public void dependentTest() {
        Assert.assertEquals(calculator.add(1, 1), 2);
    }
}
