
# 🧪 Swag Labs Automation Project (Selenium + TestNG)

This project automates the **login, add-to-cart, and checkout process** on the [Swag Labs demo site](https://www.saucedemo.com/v1/index.html) using **Selenium WebDriver**, **Java**, and **TestNG**.  
It’s designed as a simple yet complete end-to-end automation scenario for eCommerce flow validation.

---

## 🚀 Project Overview

The test script covers three major functional areas:

1. **Login Automation** – Logs into Swag Labs with valid credentials and verifies successful authentication.
2. **Add to Cart** – Adds an item to the shopping cart and verifies the cart view.
3. **Checkout Flow** – Enters user details, completes checkout, and verifies successful order completion.

---

## 🧰 Tech Stack

| Component | Details |
|------------|----------|
| **Language** | Java |
| **Automation Framework** | Selenium WebDriver |
| **Test Framework** | TestNG |
| **Driver Management** | WebDriverManager |
| **Browser** | Google Chrome |
| **Build Tool** | Maven (recommended) |

---

## 🗂️ Project Structure

```
src/
 └── test/
     └── java/
         └── products/
             └── shopping.java
```

**shopping.java** – Contains all the automation steps, structured with TestNG annotations (`@BeforeClass`, `@Test`, `@AfterClass`).

---

## 🧩 Test Flow Details

### 1️⃣ Login Test (`loginToSwagLabs`)
- Navigates to Swag Labs login page.
- Enters username and password (`standard_user` / `secret_sauce`).
- Clicks login and waits for the **inventory page**.
- Asserts that the URL contains `"inventory"`.

### 2️⃣ Add to Cart (`addToCart`)
- Clicks the "Add to Cart" button for the first product.
- Opens the shopping cart view.
- Logs confirmation message on successful item addition.

### 3️⃣ Checkout (`Checkout`)
- Clicks on checkout.
- Fills in user information:
  - First Name: *Muhammad*
  - Last Name: *Tayyab*
  - Postal Code: *51310*
- Proceeds to order overview.
- Completes purchase and prints **"Thank You For Your Order"**.

---

## ✅ Key Features

- End-to-end eCommerce flow automation.
- Dynamic waits with **WebDriverWait** for stability.
- Structured and modular TestNG test design.
- Automatic driver setup via **WebDriverManager**.
- Console output with step-by-step success logs.

---

## 🧾 Sample Console Output

```
✅ Page title is: Swag Labs
✅ Login successful! Current URL: https://www.saucedemo.com/v1/inventory.html
✅ Item added to cart and viewed successfully
✅ Checkout details entered successfully
✅ Thank You For Your Order
Browser closed
```

---

## 💡 Future Improvements

- Implement Page Object Model (POM) for better scalability.
- Add assertions for cart item count and final order summary.
- Generate HTML reports with **ExtentReports** or **Allure**.
- Add negative test cases (invalid credentials, empty fields, etc.).

---

## 👤 Author

**Muhammad Tayyab**  

Role: QA Automation Engineer
     
Project: Swag Labs Automation Project



