Feature: WordPress Testing

Scenario: Verify WordPress Website

  Given User opens WordPress website
  Then User verifies page title
  Then User clicks Get WordPress
  Then User verifies heading text
  When User click Community and Photo Directory
  And User searches for photo
  Then User verifies images are displayed