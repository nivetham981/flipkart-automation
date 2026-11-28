@regression
Feature: Product Search on Flipkart

  Background:
    Given user is on Flipkart home page

  @smoke
  Scenario: Search for a product
    When user searches for "iPhone 15"
    Then search results should be displayed

  @sanity
  Scenario: Search for another product
    When user searches for "Nord 6"
    Then search results should be displayed

  @regression
  Scenario Outline: Search multiple products
    When user searches for "<product>"
    Then search results should be displayed

    Examples:
      | product               |
      | iPhone 15             |
      | Bluetooth headphones  |
      | Running shoes         |