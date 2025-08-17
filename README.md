## OrangeHRM Automation Task
This is a UI automation project built using Java, Selenium WebDriver, and TestNG, following the Page Object Model (POM) design pattern. It automates core functionalities on the OrangeHRM Demo Site, specifically user management (add, verify, delete user).
## Website
[OrangeHRM Demo](https://opensource-demo.orangehrmlive.com/)

**Scenario:**
1. Navigate to the OrangeHRM website
2. Login with:
    - Username: `Admin`
    - Password: `admin123`
3. Click on the **Admin** tab
4. Capture the number of records found
5. Click on **Add** button and fill in required user data
6. Click **Save**
7. Verify that the number of records increased by 1
8. Search for the newly created username
9. Delete the user
10. Verify that the number of records decreased by 1
## Tools & Dependencies
- **Java JDK 21**
- **Maven** (for dependency management)
- **Selenium WebDriver 4.x**
- **TestNG**
- **Chrome Browser** (latest version)
- **IntelliJ IDEA** (or any IDE)
- Optional: WebDriverManager for handling driver binaries
Dependencies are defined in `pom.xml`. Maven will automatically download them. 
