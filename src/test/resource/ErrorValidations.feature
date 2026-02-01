Feature: Error Validations

Scenario Outline: Spam login validation
	Given Log in with "<username>"
	When Verify the creds

Examples:	
	| username  |
	| spam_user |
	
Scenario Outline: Authetic login validation
	Given Log in with "<username>"
	When Verify the login

Examples:	
	| username  |
	| auth_user |
	
Scenario Outline: Appropriate product validation
	Given Log in with "<username>"
	And Find the books
	And Add "<bookName>" to the cart
	When Checkout Page
	
Examples:
	| username  | bookName         |
	| auth_user | The Great Gatsby |
	
Scenario Outline: Error product validation
	Given Log in with "<username>"
	And Find the books
	And Add "<bookName>" to the cart
	When Checkout Page
	
Examples:
	| username  | bookName     |
	| auth_user | As man think |
	
	
	
