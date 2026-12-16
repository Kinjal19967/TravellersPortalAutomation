Feature: Portal Login

  @smoke @sanity @regression
  Scenario: Successful login with valid credentials
    Given the user is on the login page
    When the user logs in with username "standard_user" and password "secret_sauce"
    Then the user should see the products page

  @sanity @regression
  Scenario: Login fails with wrong password
    Given the user is on the login page
    When the user logs in with username "standard_user" and password "wrong_pass"
    Then the user should see the error "Username and password do not match any user in this service"