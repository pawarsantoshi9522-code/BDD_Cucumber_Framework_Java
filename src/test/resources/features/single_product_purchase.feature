Feature: Single Product Purchase Journey

@purchase
Scenario: User successfully completes single product purchase
  When User navigates to home page
  Then User verifies home page is displayed
  When User navigates to Phones category
  Then User verifies Phones category is displayed
  When User selects "productName" product
  Then User verifies product details page is displayed
  Then User verifies product price is "productPrice"
  When User adds the product to cart
  Then User verifies add to cart confirmation
  When User opens the cart
  Then User verifies cart page is displayed
  Then User verifies product is in cart with name "productName"
  Then User verifies cart total is "productPrice"
  When User clicks Place Order button
  Then User verifies checkout form is displayed
  When User fills checkout form with "customerName" "customerCountry" "customerCity" "customerCreditCard" "customerMonth" "customerYear"
  Then User verifies form is filled
  When User clicks Purchase button
  Then User verifies order confirmation is displayed
  Then User verifies order contains "productName"
  Then User verifies order total is "productPrice"
