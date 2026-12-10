



### appium mcp test generation prompt

Start an Appium session and launch the app on the Android Emulator.
Navigate to the login page of app via the menu
Login to the app by using the credentials stored in .env file
Verify login is done successfully
Then logout from app by clicking logout in the menu.
Again verify the logout is done successfully.
After completing these steps, generate tests for the login and logout actions with related page objects, locators.
Verify the actions accordingly within test.
End the session.
Follow guidelines in copilot-instructions.md.


## User Purchase Journey Test Generation Prompt

Start an Appium session and launch the app on the Android Emulator.
Click first product on the product catalog page
Select the 'blue' from color options in the product detail page.
Then add it to the cart
Open the cart and verify if the true item is added accroding to the given values under Test data section
Proceed to Checkout
Login to the app to complete the order. (use credential storred in .env)
Fill adress according the given source under Test data section
Enter card details according the Test data section then keep billing checkbox to continue
Place and complete order and verify you are in product catalog page
After completing these steps, generate tests for these actions with related page objects, locators.
Use existing locators and other page object fields and do not re-generate.
Verify the actions accordingly within test.
End the session.
After finishing test generation runt the test to validate if it works then add generated test into testng.xml accordingly


# Test data
| Item | Value |
|---|---|
| Product, price, colour, quantity | `TestData.PRODUCT_NAME`, `PRODUCT_PRICE`, `PRODUCT_COLOUR`, `QUANTITY` (verify the on-screen price format; compare numerically) |
| Card | `TestData.CARD` (number, expiry, CVV). Do not generate card data. |
| Card holder name | Not in `CardDetails`. Use the full name from the generated address. |
| Address | JavaFaker, generated once per test and reused for the Review Order assertions |
| Billing | "same as shipping" stays checked |