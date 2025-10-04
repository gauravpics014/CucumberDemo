Feature: Login Functionality

  # 1️⃣ Simple scenario with string parameters
  Scenario: Successful login with valid credentials
    Given user is on login page
    When user enters username "tomsmith" and password "SuperSecretPassword!"
    Then user should be navigated to the home page

  # 2️⃣ Scenario Outline with multiple users
  Scenario Outline: Login with multiple users
    Given user is on login page
    When user enters username "<username>" and password "<password>"
    Then user should be navigated to the home page

    Examples:
      | username   | password              |
      | tomsmith   | SuperSecretPassword!  |
      | wronguser  | wrongpassword         |

  # 3️⃣ DataTable single column (List<String>)
  Scenario: Add multiple hobbies (List<String>)
    Given user is on hobbies page
    When user adds the following hobbies:
      | Reading   |
      | Swimming  |
      | Painting  |
    Then hobbies should be saved successfully

  # 4️⃣ DataTable multiple columns (List<List<String>>)
  Scenario: Add multiple users (List<List<String>>)
    Given user is on user page
    When user adds the following users:
      | username | email           | password |
      | user1    | user1@test.com  | pass123  |
      | user2    | user2@test.com  | pass456  |
    Then users should be added successfully

  # 5️⃣ DataTable multiple columns with header (List<Map<String,String>>)
  Scenario: Add users using map (List<Map<String,String>>)
    Given user is on user page
    When user adds users using the following table:
      | username | email           | password |
      | user3    | user3@test.com  | pass789  |
      | user4    | user4@test.com  | pass012  |
    Then users should be added successfully

  # 6️⃣ Single row map (Map<String,String>)
  Scenario: Login using single row map (Map<String,String>)
    Given user is on login page
    When user logs in with the following credentials:
      | username | password              |
      | tomsmith | SuperSecretPassword!  |
    Then user should be navigated to the home page


  Scenario: Add multiple hobbies 1 (List<String>)
#    Given user is on hobbies page
    When user adds the following hobbies:
      | Reading   |
      | Swimming  |
      | Painting  |
    Then hobbies should be saved successfully with below message
      |You logged into a secure area!|