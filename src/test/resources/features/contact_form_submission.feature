Feature: Contact Form Submission
@contact

Scenario: Successful submission of contact form with valid fields
  When User clicks on "Contact" link
  Then the Contact Modal Popup is visible
  When User enter "testuser@gmail.com" in contact email field
  Then the Contact Email contains "testuser@gmail.com"
  When User enter "John Doe" in contact name field
  Then the Contact Name contains "John Doe"
  When User enter "I want more information about your products." in message field
  Then the Message contains "I want more information about your products."
  When User clicks on "Send message" button
  Then the DemoBlaze Home Page is visible
