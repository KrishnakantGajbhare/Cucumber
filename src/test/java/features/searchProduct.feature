Feature: Search and Place the order for Products
Scenario: Search experience for product searh ib both home and offer page
Given User is on GreenCart landing page
When User searched with Shortname "Tom" and extrcted actual name of product
Then User searched for "Tom" shortname in offer page to check if product exist with same