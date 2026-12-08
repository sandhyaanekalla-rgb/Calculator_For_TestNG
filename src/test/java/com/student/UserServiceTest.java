
package com.student;

import org.testng.Assert;
import org.testng.annotations.*;

public class UserServiceTest extends BaseTest {

    private UserService userService;

    @BeforeMethod
    public void setUp() {
        userService = new UserService();
    }

    // Test 1: Valid registration
    @Test(groups = {"smoke", "registration"})
    public void validRegistrationTest() {

        Assert.assertTrue(
                userService.register("Sandhya", "sandhya@example.com")
        );
    }

    // Test 2: Invalid registration using DataProvider
    @Test(
            groups = {"registration"},
            dataProvider = "invalidUsers"
    )
    public void invalidRegistrationTest(String name, String email) {

        Assert.assertFalse(userService.register(name, email));
    }

    @DataProvider(name = "invalidUsers")
    public Object[][] invalidUsers() {

        return new Object[][]{
                {"Ram", "ram@example.com"},
                {"Sita", "invalid-email"},
                {"Ravi", "ravi@"},
                {"", "empty@example.com"}
        };
    }

    // Test 3: Duplicate email
    @Test(groups = {"registration"})
    public void duplicateEmailTest() {

        Assert.assertTrue(
                userService.register("Ravi Kumar", "ravi@example.com")
        );

        Assert.assertFalse(
                userService.register("Ravi Kumar", "RAVI@example.com")
        );
    }

    // Test 4: XML Parameters
    @Parameters({"defaultName", "defaultEmail"})
    @Test(groups = {"parameter-demo"})
    public void xmlParameterTest(String name, String email) {

        Assert.assertTrue(userService.register(name, email));
    }
}
