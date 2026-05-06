Feature: Add to Cart to DemoBlaze Application

Background:
   Given User is on Home page

    @AddToCart
    Scenario: Add to Cart
    When User clicks the "Samsung galaxy s6" product
    Then User should able to view add to cart button
    When User clicks add to cart it should shows popup message like product added
    And the "Samsung galaxy s6" should be visible in the cart with price