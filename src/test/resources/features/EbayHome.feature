Feature: Ebay home page scenario

  @p39
  Scenario: Advance search link
    Given I am on Ebay Home Page
    When I click on Advance link
    Then I navigate to Advanced Search Page

  @p391
  Scenario: search items count
    Given I am on Ebay Home Page
    When I search 'iphone 11'
    Then I validate 1000 search result

  @p31
  Scenario: search items count2
    Given I am on Ebay Home Page
    When I search 'Toy Car'
    Then I validate 100 search result

  @p32
  Scenario: search items count2
    Given I am on Ebay Home Page
    When I search 'soap' in 'Baby' category

  @34
  Scenario Outline: search items count3
    Given I am on Ebay Home Page
    When I click on '<link>'
    Then I validate that page nevigates to '<Url>' and tital contains '<title>'
    Examples:
      | link   | Url                                                            | title       |
      | Motors | https://www.ebay.com/b/Auto-Parts-and-Vehicles/6000/bn_1865334 | eBay Motors |
      | Toys   | https://www.ebay.com/b/Toys-Hobbies/220/bn_1865497             | Toys        |