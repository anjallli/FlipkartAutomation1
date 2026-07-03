# Flipkart Automation Task

## Project Overview
This project automates a basic user journey on the Flipkart website using Selenium WebDriver, Java, and TestNG.

### Scenario Covered
* Launch the Flipkart website.
* Handle the initial login popup.
* Search for **iPhone 15**.
* Select a product from the search suggestions (dynamic dropdown).
* Open the selected product.
* Switch to the newly opened browser tab.
* Add the product to the cart.
* Capture a screenshot of the final page.
---

## Tech Stack
* Java
* Selenium WebDriver
* TestNG
* Apache Commons IO
* ChromeDriver
---

## Key Selenium Concepts Used

### Popup Handling
The initial login popup is detected and closed before continuing with the test execution.

### Dynamic Dropdown Handling
Search suggestions are handled by entering the product name and selecting the required option from the dynamically generated dropdown.

### Explicit Wait
`WebDriverWait` with `ExpectedConditions` is used to wait for elements to become visible before interacting with them, making the script more reliable.

### Window Handling
Since the selected product opens in a new browser tab, Selenium switches control to the new window using `getWindowHandles()` and `switchTo().window()`.

### Screenshot Capture
A screenshot of the final page is captured using the `TakesScreenshot` interface and saved in the `src/test/resources/Screenshots` directory with a unique timestamp-based filename.
---

## Project Structure
```text
src
├── test
│   ├── java
│   │   └── tests
│   │       └── FlipkartDemo.java
│   └── resources
│       └── Screenshots
```
