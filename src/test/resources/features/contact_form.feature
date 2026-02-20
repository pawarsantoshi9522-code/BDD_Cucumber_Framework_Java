Feature: Contact Form Functionality

@smoke1
Scenario: User successfully submits contact form with valid data
  When User navigates to home page
  Then User verifies home page is displayed
  When User clicks on Contact link
  Then User verifies contact modal is displayed
  When User enters "validEmail" in Contact Email field
  Then User confirms email is entered
  When User enters "validName" in Contact Name field
  Then User confirms name is entered
  When User enters "validMessage" in Message field
  Then User verifies all fields are populated
  When User clicks Send message button
  Then User verifies success message is displayed
  When User verifies contact modal is closed
  Then User confirms contact modal closed

@regression
Scenario: User closes contact modal without submitting
  When User navigates to home page
  Then User verifies home page is displayed
  When User clicks on Contact link
  Then User verifies contact modal is displayed
  When User enters "validEmail" in Contact Email field
  Then User confirms email is entered
  When User enters "validName" in Contact Name field
  Then User confirms name is entered
  When User enters "validMessage" in Message field
  Then User confirms message is entered
  When User clicks Close button on contact modal
  Then User verifies contact modal is closed
  When User navigates to home page
  Then User verifies home page is displayed

@regression
Scenario: User attempts to submit contact form with empty email field
  When User navigates to home page
  Then User verifies home page is displayed
  When User clicks on Contact link
  Then User verifies contact modal is displayed
  When User enters "" in Contact Email field
  Then User confirms email is entered
  When User enters "validName" in Contact Name field
  Then User confirms name is entered
  When User enters "validMessage" in Message field
  Then User confirms message is entered
  When User clicks Send message button
  Then User verifies form submission fails or validation error appears

@regression
Scenario: User attempts to submit contact form with empty name field
  When User navigates to home page
  Then User verifies home page is displayed
  When User clicks on Contact link
  Then User verifies contact modal is displayed
  When User enters "validEmail" in Contact Email field
  Then User confirms email is entered
  When User enters "" in Contact Name field
  Then User confirms name is entered
  When User enters "validMessage" in Message field
  Then User confirms message is entered
  When User clicks Send message button
  Then User verifies form submission fails or validation error appears

@regression
Scenario: User attempts to submit contact form with empty message field
  When User navigates to home page
  Then User verifies home page is displayed
  When User clicks on Contact link
  Then User verifies contact modal is displayed
  When User enters "validEmail" in Contact Email field
  Then User confirms email is entered
  When User enters "validName" in Contact Name field
  Then User confirms name is entered
  When User enters "" in Message field
  Then User confirms message is entered
  When User clicks Send message button
  Then User verifies form submission fails or validation error appears

@regression
Scenario: User submits contact form with special characters in name
  When User navigates to home page
  Then User verifies home page is displayed
  When User clicks on Contact link
  Then User verifies contact modal is displayed
  When User enters "specialEmail" in Contact Email field
  Then User confirms email is entered
  When User enters "specialName" in Contact Name field
  Then User confirms name is entered
  When User enters "specialMessage" in Message field
  Then User confirms message is entered
  When User clicks Send message button
  Then User verifies success message is displayed
  When User verifies contact modal is closed
  Then User confirms contact modal closed

@regression
Scenario: User can submit multiple contact forms in sequence
  When User navigates to home page
  Then User verifies home page is displayed
  When User clicks on Contact link
  Then User verifies contact modal is displayed
  When User enters "firstEmail" in Contact Email field
  Then User confirms email is entered
  When User enters "firstName" in Contact Name field
  Then User confirms name is entered
  When User enters "firstMessage" in Message field
  Then User confirms message is entered
  When User clicks Send message button
  Then User verifies success message is displayed
  When User verifies contact modal is closed
  Then User confirms contact modal closed
  When User clicks on Contact link
  Then User verifies contact modal is displayed
  When User enters "secondEmail" in Contact Email field
  Then User confirms email is entered
  When User enters "secondName" in Contact Name field
  Then User confirms name is entered
  When User enters "secondMessage" in Message field
  Then User confirms message is entered
  When User clicks Send message button
  Then User verifies success message is displayed

@regression
Scenario: User can enter long text in message field
  When User navigates to home page
  Then User verifies home page is displayed
  When User clicks on Contact link
  Then User verifies contact modal is displayed
  When User enters "validEmail" in Contact Email field
  Then User confirms email is entered
  When User enters "validName" in Contact Name field
  Then User confirms name is entered
  When User enters "longMessage" in Message field
  Then User verifies all fields are populated
  When User clicks Send message button
  Then User verifies success message is displayed
