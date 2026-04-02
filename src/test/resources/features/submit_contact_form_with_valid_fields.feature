Feature: Submit Contact Form with Valid Fields
@contact
Scenario: Successful submission of contact form with valid inputs
  When User clicks on "Contact" link
  Then the Contact Modal Popup is visible
  When User enter "testuser@gmail.com" in contact email field
  Then the Contact Email equals "testuser@gmail.com"
  When User enter "John Doe" in contact name field
  Then the Contact Name equals "John Doe"
  When User enter "I want more information about your products." in message field
  Then the Message equals "I want more information about your products."
  When User clicks on "Send message" button
  Then the DemoBlaze Home Page is visible
