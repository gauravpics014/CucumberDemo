package stepDefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;
import java.util.Map;

public class LoginSteps {

    WebDriver driver;

    @Given("user is on login page")
    public void user_is_on_login_page() {
        // Launch browser
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/login");
    }

    @When("user enters username {string} and password {string}")
    public void user_enters_username_and_password(String un, String pwd) throws InterruptedException {
        driver.findElement(By.id("username")).sendKeys(un);
        driver.findElement(By.id("password")).sendKeys(pwd);
        Thread.sleep(2000);
        driver.findElement(By.cssSelector("button.radius")).click();
        Thread.sleep(2000);
    }

    @Then("user should be navigated to the home page")
    public void user_should_be_navigated_to_the_home_page() {
        try {
            String message = driver.findElement(By.id("flash")).getText();
            if (message.contains("You logged into a secure area!")) {
                System.out.println("✅ Login successful!");
            } else {
                System.out.println("❌ Login failed!");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            driver.quit();
        }
    }

    // 1. Single Column (List<String>)
    @When("user adds the following hobbies:")
    public void user_adds_the_following_hobbies(List<String> hobbies) {
        System.out.println("Adding hobbies: " + hobbies);
    }

    // 2. Multiple Columns (List<List<String>>)
    @When("user adds the following users:")
    public void user_adds_the_following_users(List<List<String>> users) {
        for (List<String> user : users) {
            System.out.println("Adding user: " + user);
        }
    }

    // 3. Multiple Columns with headers (List<Map<String,String>>)
    @When("user adds users using the following table:")
    public void user_adds_users_using_table(DataTable dataTable) {
        List<Map<String, String>> users = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> user : users) {
            System.out.println("Adding user: " + user.get("username") + ", Email: " + user.get("email"));
        }
    }

    // 4. Single Row Map (Map<String,String>)
    @When("user logs in with the following credentials:")
    public void user_logs_in_with_single_row(DataTable dataTable) {
        Map<String, String> credentials = dataTable.asMap(String.class, String.class);
        System.out.println("Logging in with: " + credentials.get("username") + " / " + credentials.get("password"));
    }

    @Given("user is on hobbies page")
    public void userIsOnHobbiesPage() {
        System.out.println("User is on hobbies page");
    }

    @Then("hobbies should be saved successfully")
    public void hobbiesShouldBeSavedSuccessfully() {
        System.out.println("hobbies should be saved successfully");
    }

    @Given("user is on user page")
    public void userIsOnUserPage() {
        System.out.println("user is on user page");
    }

    @Then("users should be added successfully")
    public void usersShouldBeAddedSuccessfully() {
        System.out.println("users should be added successfully");
    }

    @Then("hobbies should be saved successfully with below message")
    public void hobbiesShouldBeSavedSuccessfullyWithBelowMessage(List<String> expectedMessages) {
        // Get the first (and only) message from the table
        String expectedMessage = expectedMessages.getFirst();

        // Simulate the actual message from your application
        String actualMessage = "You logged into a secure area!";

        // Compare and print result
        if (actualMessage.equals(expectedMessage)) {
            System.out.println("✅ Matched");
        } else {
            System.out.println("❌ Not Matched");
        }
    }

}

