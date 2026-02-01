Feature: Product Validations
	
Scenario Outline: Adding books to the cart
	Given Log in with "<username>"
	And Find the books
	And Add books to the cart
	When Checkout Page
	And  Verify the books
	Then Clicking on Checkout and "Thank you For Shopping With Us" message is displayed.

Examples:	
	| username  |
	| auth_user |
	
Scenario Outline: Sorting books and verifying the books in the cart
	Given Log in with "<username>"
	And Click the sort button
	And Select and add books to the cart
	When Checkout Page
	Then Verify the books in cart
	
Examples:	
	| username  |
	| auth_user |
	
Scenario Outline: Using sort multiple times
	Given Log in with "<username>"
	And Click third sort button
	And Select and add books to the cart
	When Checkout Page
	And Click header button
	And Click fourth sort button
	And Select and add books to the cart
	When Checkout Page
	
Examples:	
	| username  |
	| auth_user |
	
Scenario Outline: cart count bug
	Given Log in with "<username>"
	And Click the increase button multiple times
	When Checkout Page
	And Delete the books
	When Checkout Page
	
Examples:	
	| username  |
	| auth_user |
	
	
	
	
	
	
	
	
	
	
	

	
	