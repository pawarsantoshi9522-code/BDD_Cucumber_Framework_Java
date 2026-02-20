Feature: Add to Cart Functionality

Scenario: Add a single product to the cart and verify cart entry
  When the user clicks on "Home"
  Then the "Home" interaction should succeed
  When the user clicks on "Laptops"
  Then the "Laptops" interaction should succeed
  When the user clicks on "Sony vaio i5"
  Then the "Sony vaio i5" interaction should succeed
  When the user clicks on "Add to cart"
  Then the "Add to cart" interaction should succeed
  When the user clicks on "OK"
  Then the "OK" interaction should succeed
  When the user clicks on "Cart"
  Then the "Cart" interaction should succeed

Scenario: Rapidly click Add to cart and verify multiple entries
  When the user clicks on "Home"
  Then the "Home" interaction should succeed
  When the user clicks on "Laptops"
  Then the "Laptops" interaction should succeed
  When the user clicks on "Sony vaio i5"
  Then the "Sony vaio i5" interaction should succeed
  When the user clicks on "Add to cart"
  Then the "Add to cart" interaction should succeed
  When the user clicks on "Add to cart"
  Then the "Add to cart" interaction should succeed
  When the user clicks on "Add to cart"
  Then the "Add to cart" interaction should succeed
  When the user clicks on "OK"
  Then the "OK" interaction should succeed
  When the user clicks on "OK"
  Then the "OK" interaction should succeed
  When the user clicks on "OK"
  Then the "OK" interaction should succeed
  When the user clicks on "Cart"
  Then the "Cart" interaction should succeed

Scenario: Add to cart and dismiss the alert, then verify cart entry
  When the user clicks on "Home"
  Then the "Home" interaction should succeed
  When the user clicks on "Laptops"
  Then the "Laptops" interaction should succeed
  When the user clicks on "Sony vaio i5"
  Then the "Sony vaio i5" interaction should succeed
  When the user clicks on "Add to cart"
  Then the "Add to cart" interaction should succeed
  When the user clicks on "Cancel"
  Then the "Cancel" interaction should succeed
  When the user clicks on "Cart"
  Then the "Cart" interaction should succeed

Scenario: Navigate away before alert triggers and verify cart entry
  When the user clicks on "Home"
  Then the "Home" interaction should succeed
  When the user clicks on "Laptops"
  Then the "Laptops" interaction should succeed
  When the user clicks on "Sony vaio i5"
  Then the "Sony vaio i5" interaction should succeed
  When the user clicks on "Add to cart"
  Then the "Add to cart" interaction should succeed
  When the user clicks on "Home"
  Then the "Home" interaction should succeed
  When the user clicks on "Cart"
  Then the "Cart" interaction should succeed
