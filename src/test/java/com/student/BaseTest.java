
package com.student;

import org.testng.annotations.*;

public class BaseTest {

    @BeforeSuite
    public void beforeSuite() {
        System.out.println("Before Suite");
    }

    @AfterSuite
    public void afterSuite() {
        System.out.println("After Suite");
    }

    @BeforeTest
    public void beforeTest() {
        System.out.println("Before Test");
    }

    @AfterTest
    public void afterTest() {
        System.out.println("After Test");
    }

    @BeforeClass
    public void beforeClass() {
        System.out.println("Before Class: " + getClass().getSimpleName());
    }

    @AfterClass
    public void afterClass() {
        System.out.println("After Class: " + getClass().getSimpleName());
    }

    @BeforeMethod
    public void beforeMethod() {
        System.out.println("Before Method");
    }

    @AfterMethod
    public void afterMethod() {
        System.out.println("After Method");
    }

    @BeforeGroups("smoke")
    public void beforeSmokeGroup() {
        System.out.println("Before Smoke Group");
    }

    @AfterGroups("smoke")
    public void afterSmokeGroup() {
        System.out.println("After Smoke Group");
    }
}
