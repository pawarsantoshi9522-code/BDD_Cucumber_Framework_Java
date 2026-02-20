Functional Requirements (User Flow)
Access Navigation: The user must be able to navigate to the home page or specific category pages (Phones, Laptops, Monitors).

Product Selection: The user must click on a specific product's name or image from the listing page to reach the Product Detail Page (PDP).

Visibility of Add Button: The "Add to cart" button must be visible and enabled on the PDP.

Confirmation Alert: Upon clicking "Add to cart," the system must trigger a browser-level JavaScript alert with the message: "Product added."

Cart Persistence: The product must appear in the "Cart" section (accessible via the top navigation bar) with the correct name and price immediately after the alert is accepted.

2. System Prerequisites
Active Session: While Demoblaze allows adding items to the cart as a guest, a stable session is required for the items to persist during the visit.

JavaScript Enabled: Since the "Add to cart" action and the confirmation popup are handled via JavaScript, the browser must have JavaScript enabled.

Network Connectivity: The application requires a connection to its backend API to successfully register the item in the cart database/session.

3. Data Requirements (Validation)
When adding an item, the system must capture and display:

Title: The exact name of the selected product (e.g., "Samsung galaxy s6").

Price: The numeric price associated with that item.

Image: A thumbnail of the product should be visible in the cart table.

ID: A unique identifier (internal) to distinguish between different products.

4. Step-by-Step Test Procedure (Requirement for QA)
If you are defining this for testing purposes, these are the "Acceptance Criteria":

Open Browser and go to https://www.demoblaze.com/.

Select a Category (e.g., Laptops).

Click on a Product (e.g., "Sony vaio i5").

Click "Add to cart" button.

Verify Alert: A popup should appear saying "Product added".

Accept Alert: Click "OK".

Verify Cart: Click "Cart" in the top menu and confirm the item is listed in the table.

5. Negative Scenarios (Edge Cases)
Rapid Clicking: Ensure that clicking "Add to cart" multiple times adds the item multiple times (or as specified by business logic).

Alert Handling: If the user dismisses the alert without clicking "OK" (where applicable), the product should still be added (this tests the backend trigger).

Navigation during load: If a user clicks "Add to cart" and immediately navigates away before the alert triggers, the system should ideally still process the request.