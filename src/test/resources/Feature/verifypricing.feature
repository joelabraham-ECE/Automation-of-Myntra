Feature: Myntra Product Cart Validation

  Scenario: Search product update quantity and verify price
    Given User is on the Myntra homepage
    When User searches for "Women's Sneakers"
    And User selects a product from results
    And User adds product to cart
    And User navigates to cart page
    And User updates quantity to 10
    Then Total price should equal unit price multiplied by quantity