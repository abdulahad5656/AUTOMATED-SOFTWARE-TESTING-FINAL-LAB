
Feature: Shopping Cart

  As a customer
  I want to manage items in my shopping cart
  So that I can purchase products and calculate my order total

  Background:
    Given the cart is empty

  @smoke
  Scenario: Add one item to the cart
    When the customer adds 1 unit of "Pen"
    Then the cart should contain "Pen"
    And the quantity of "Pen" should be 1

  @smoke
  Scenario: Add the same item twice
    When the customer adds 2 units of "Notebook"
    And the customer adds 3 units of "Notebook"
    Then the cart should contain "Notebook"
    And the quantity of "Notebook" should be 5

  @regression
  Scenario: Remove an item from the cart
    Given the customer adds 1 unit of "Backpack"
    And the customer adds 1 unit of "Pen"
    When the customer removes "Backpack"
    Then the cart should contain "Pen"
    But the cart should not contain "Backpack"

  @smoke
  Scenario: Empty cart total is zero
    Then the cart total should be 0.0

  @regression
  Scenario: Calculate subtotal of mixed items
    When the customer adds 2 units of "Pen"
    And the customer adds 3 units of "Notebook"
    And the customer adds 1 unit of "Backpack"
    Then the subtotal should be 59.0

  @regression
  Scenario: Shipping is charged below fifty dollars
    When the customer adds 1 unit of "Backpack"
    Then the shipping cost should be 5.0
    And the cart total should be 45.0

  @regression
  Scenario: Shipping is free for qualifying orders
    When the customer adds 1 unit of "Headphones"
    Then the shipping cost should be 0.0
    And the cart total should be 60.0

  @negative
  Scenario: Reject an item with zero quantity
    When the customer tries to add 0 units of "Pen"
    Then the error message should be "Quantity must be at least 1"
    And the cart should not contain "Pen"

  @negative
  Scenario: Reject adding an eleventh unit
    Given the customer adds 10 units of "Notebook"
    When the customer tries to add 1 unit of "Notebook"
    Then the error message should be "Maximum quantity is 10"
    And the quantity of "Notebook" should be 10

  @negative
  Scenario: Removed item must not exist in the cart
    Given the customer adds 2 units of "Backpack"
    When the customer removes "Backpack"
    Then the cart should not contain "Backpack"
    And the quantity of "Backpack" should be 0
    And the subtotal should be 0.0
    And the cart total should be 0.0

  @regression
  Scenario Outline: Verify discounts and shipping boundaries
    Given the customer adds <pens> units of Pen if needed
    And the customer adds <notebooks> units of Notebook if needed
    And the customer adds <backpacks> units of Backpack if needed
    And the customer adds <headphones> units of Headphones if needed
    And the subtotal should be <subtotal>
    When the customer applies discount "<code>"
    Then the discount result should be "<result>"
    And the discounted subtotal should be <discounted>
    And the shipping cost should be <shipping>
    And the cart total should be <total>

    Examples:
      | pens | notebooks | backpacks | headphones | subtotal | code    | result       | discounted | shipping | total |
      | 0    | 0         | 0         | 1          | 60.0     | SAVE10  | Success      | 54.0       | 0.0      | 54.0  |
      | 2    | 3         | 2         | 0          | 99.0     | SAVE20  | Success      | 99.0       | 0.0      | 99.0  |
      | 0    | 0         | 1         | 1          | 100.0    | SAVE20  | Success      | 80.0       | 0.0      | 80.0  |
      | 0    | 0         | 1         | 0          | 40.0     | INVALID | Invalid code | 40.0       | 5.0      | 45.0  |
      | 2    | 1         | 1         | 0          | 49.0     | NONE    | Success      | 49.0       | 5.0      | 54.0  |
      | 0    | 2         | 1         | 0          | 50.0     | NONE    | Success      | 50.0       | 0.0      | 50.0  |
      | 0    | 2         | 1         | 0          | 50.0     | SAVE10  | Success      | 45.0       | 5.0      | 50.0  |




  @regression
  Scenario: Add multiple items using a data table
    When the customer adds these items
      | item       | quantity |
      | Pen        | 2        |
      | Notebook   | 3        |
      | Backpack   | 1        |
      | Headphones | 1        |
    Then the cart should contain "Pen"
    And the cart should contain "Headphones"
    And the quantity of "Notebook" should be 3
    And the subtotal should be 119.0
    And the shipping cost should be 0.0
    And the cart total should be 119.0




  @regression
  Scenario: Verify money format for paid shipping
    When the customer adds 1 unit of "Backpack"
    Then the subtotal amount should be $40.00
    And the final amount should be $45.00

  @regression
  Scenario: Verify money format for free shipping
    When the customer adds 1 unit of "Headphones"
    Then the subtotal amount should be $60.00
    And the final amount should be $60.00
