Feature: Ebay Advanced Search Page
  @p21111
  Scenario: Ebay logo on Advanced Search Page
    Given I am on Ebay Advanced Search Page
    When I click on Ebay logo
    Then I am nevigate to Ebay Home Page
  @p21111
  Scenario: Advanced Search on iteam
    Given I am on Ebay Advanced Search Page
    When  I advanced search on iteam
      | keyword   | exclude     | min | max |
      | iphone 11 | refurbished |300  |900  |

