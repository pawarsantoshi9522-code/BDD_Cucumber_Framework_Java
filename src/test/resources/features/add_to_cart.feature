Feature: Add to Cart Functionality

@smoke
Scenario: Add a single product to the cart and verify cart entry
  When User navigates to home page
  Then User verifies home page is displayed
  When User navigates to Laptops category
  Then User verifies Laptops category is displayed
  When User selects "productName" product
  Then User verifies product details page is displayed
  When User adds the product to cart
  Then User verifies add to cart confirmation
  When User opens the cart
  Then User verifies cart page is displayed
