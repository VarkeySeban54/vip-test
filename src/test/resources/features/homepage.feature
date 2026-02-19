Feature: VIP Vape homepage smoke tests
  As a visitor of VIP Vape website
  I want to validate core homepage behavior
  So that I can confirm the site is reachable and key UI elements are visible

  @smoke
  Scenario: Verify homepage loads successfully
    Given the user opens the VIP Vape homepage
    Then the page title should contain "VIP"
    And the current URL should contain "vipvape.ca"
    And the homepage logo and search bar should be visible
