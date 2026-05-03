@tag
Feature:Validate User Order submission journey
    Background:
    Given User is on landing page
      @tag2
      Scenario Outline: positive testing for order submission
        Given User has been logged in with username <name> and password <password>
        When he select the product <product> to cart
        And do checkout
        Then he should get message as "thankyou for the order. "
        Examples:
        name                      | password        | product
        VaishPractice@gmail.com   | Google@456      | ZARA COAT 3
        TestSelenium123@gmail.com | TestSelenium123 | ADIDAS ORIGINAL


