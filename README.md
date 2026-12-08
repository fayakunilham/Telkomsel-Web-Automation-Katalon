## Telkomsel Web Automation - Katalon Studio

![Katalon Studio](https://img.shields.io/badge/Katalon_Studio-Automation-7B68EE?logo=katalon&logoColor=white)
![Groovy](https://img.shields.io/badge/Groovy-Scripting-4298B8?logo=apachegroovy&logoColor=white)
![Selenium](https://img.shields.io/badge/Selenium-Web_Automation-43B02A?logo=selenium&logoColor=white)
![Testing](https://img.shields.io/badge/Testing-UI-orange)
![Status](https://img.shields.io/badge/Project-QA_Automation-purple)
![GitHub](https://img.shields.io/badge/Version_Control-GitHub-black?logo=github&logoColor=white)

## 📌 About The Project

**Telkomsel Web Automation** is a Web UI Automation Testing project developed using **Katalon Studio**.

This project focuses on automating functional testing of the Telkomsel website, particularly the login functionality for Telkomsel users, including SIMPATI-related login scenarios.

The automation process is designed to identify web elements, interact with the login page, input test data, and execute automated test scenarios to verify the application's functionality.

This project also utilizes Katalon Studio features such as Object Repository, Test Cases, Scripts, and Data Files to create a structured and maintainable automation testing environment.

By implementing web automation testing, this project aims to improve testing efficiency, reduce repetitive manual testing, and ensure consistent execution of defined test scenarios.

## 🎯 Project Objectives 
The main objectives of this project are:

- Automate web application testing on the Telkomsel website.
- Perform functional testing on the login feature.
- Automate login scenarios for SIMPATI users.
- Identify and interact with website elements automatically.
- Manage test data using Katalon Studio Data Files.
- Organize reusable web elements using Object Repository.
- Implement automation scripts using Groovy.
- Identify potential issues during application testing.
- Improve efficiency and consistency in software testing. 

## 🛠️ Tech Stack 
| Technology | Description |
|---|---|
| Katalon Studio | Web Automation Testing |
| Groovy | Automation scripting language |
| Selenium WebDriver | Browser automation technology |
| Git & GitHub | Version control and project management |

## 📂 Project Structure 
The project is organized into several directories to separate automation scripts, test cases, web elements, configuration files, and test data.
```
Telkomsel-Web-Automation-Katalon/
│
├── .settings/                          # Contains project-specific IDE settings
│
├── Data Files/                         # Stores external test data used in automation
│   ├── Link/                           # Stores website URLs for navigation
│   │   ├── Link_Login                  # Contains the Telkomsel login page URL
│   │   └── Link_User_SIMPATI           # Contains the SIMPATI user page URL
│   │
│   └── Login_Data/                     # Stores login input test data
│       └── no_hp                       # Contains mobile phone numbers for login testing
│
├── Include/                            # Contains additional project resources
│   └── config/                         # Stores automation configuration files
│       └── log.properties              # Configures logging properties
│
├── Keywords/                           # Contains reusable custom automation keywords
│   └── screenshot/                     # Stores screenshot-related utilities
│       └── ScreenshotHelper.groovy     # Handles screenshot functionality during testing
│
├── Object Repository/                  # Stores identified web elements
│   └── Page_Beranda Telkomsel/         # Contains web elements from the Telkomsel page
│       └── Stored web elements         # Includes buttons, input fields, and links
│
├── Profiles/                           # Stores execution profiles and environment variables
│
├── Scripts/                            # Contains automation script implementations
│   └── Login/                          # Groups login-related automation scripts
│       ├── Login_SIMPATI/              # Contains SIMPATI login automation scripts
│       │
│       └── Main_Login/                 # Contains main login automation scripts
│
├── Test Cases/                         # Stores individual automated test scenarios
│   └── Login/                          # Contains login-related test cases
│       └── Login test scenarios        # Defines login testing steps and scenarios
│
├── Test Suites/                        # Groups multiple test cases for execution
│   └── Test execution suites           # Organizes test cases into execution groups
│
├── Test Listeners/                     # Handles events during test execution
│   └── Test execution event listeners  # Executes actions before or after test execution
│
├── Reports/                            # Stores test execution reports and evidence
│   └── Screenshots                     # Contains screenshots captured during testing
│
├── settings/                           # Contains Katalon project execution settings
│
├── .gitignore                          # Specifies files and folders ignored by Git
├── build.gradle                        # Defines Gradle build configuration and dependencies
├── console.properties                  # Contains console execution properties
└── Telkomsel Web.prj                   # Main Katalon Studio project configuration file
```

## 📁 Project Directory Explanation
**1. Data Files**

The **Data Files** directory is used to store external test data required by automation scripts.

It helps separate test data from automation logic, making the project easier to maintain, update, and reuse.

This project contains two main folders: Link and Login_Data.


**A. Link**

The Link folder contains website URLs used as navigation destinations during automation testing.

It consists of two Data Files:


**a. Link_Login**

This file stores the URL of the Telkomsel login page.

Functions:

- Provides the login page URL for automation testing.
- Serves as the initial navigation destination for login test scenarios.
- Allows the automation script to access the login page.
- Makes it easier to update the login URL without modifying the automation script.

**b. Link_User_SIMPATI**

This file stores the URL related to the Telkomsel SIMPATI user page.

Functions:

- Provides the destination URL for SIMPATI-related testing.
- Supports automation scenarios involving SIMPATI users.
- Separates the SIMPATI user URL from the general login URL.
- Makes URL management more organized and reusable.


**B. Login_Data**

The Login_Data folder contains test data used during the login automation process.

It consists of the following Data File:


**a. no_hp**

This file stores mobile phone number data used as login input during automation testing.

Functions:

- Provides mobile phone numbers for login testing.
- Supplies input data for the phone number field on the Telkomsel login page.
- Supports testing with different phone number values.
- Separates login input data from automation scripts.
- Makes it easier to update test phone numbers without modifying the test scripts.


**Data Files Summary**

| **Folder** |	**Data / Kolom Name** | **File** |	**Description	Function** |
|---|---|---|---|
| Link |	Link_Login |	Telkomsel login URL |	Login page navigation |
| Link |	Link_User_SIMPATI |	SIMPATI user page URL |	SIMPATI page navigation |
| Login_Data |	no_hp | phone number  |	Login input test data |


**Data Files Workflow**

The Data Files are used to provide the required information during automation execution.

General workflow:

- The automation script retrieves the login URL from Link_Login.
- The browser navigates to the Telkomsel login page.
- The automation script retrieves the phone number from no_hp.
- The phone number is entered into the login input field.
- The automation continues with the defined login test steps.
- For SIMPATI-related scenarios, the URL from Link_User_SIMPATI can be used as the navigation destination.

**Note:** The actual file format, column configuration, and data values depend on the Data File configuration in Katalon Studio.


**2. Include**

The Include directory contains additional project resources and supporting files.

The project includes a config folder, which is intended for storing project configuration files used to support automation execution.


**3. Keywords**

The Keywords directory contains custom keywords that can be reused across different automation test cases.

This project includes a screenshot folder for screenshot-related utilities.

Functions:

- Organize reusable automation keywords.
- Support additional automation operations.
- Provide screenshot-related functionality.
- Reduce repetitive code in automation scripts.


**4. Object Repository**

The Object Repository directory stores web elements identified from the Telkomsel website.

This project contains:

Page_Beranda Telkomsel/

The repository is used to organize web elements such as:

- Buttons.
- Input fields.
- Links.
- Navigation elements.
- Other interactive website components.

Functions:

- Store identified web elements.
- Make web element management more organized.
- Allow automation scripts to interact with website components.
- Improve script maintainability by separating element definitions from test logic.


**5. Profiles**

The Profiles directory contains execution profiles and configurations used by Katalon Studio.

Profiles can be used to manage execution variables and environment-specific configurations.


**6. Scripts**

The Scripts directory contains the automation scripts used to implement the testing process.

This project includes a Login directory with two main folders:

**a. Login_SIMPATI**

Contains automation scripts related to SIMPATI login scenarios.

Its purpose is to support automated testing of the SIMPATI login process.

**b. Main_Login**

Contains the main login automation scripts.

Its purpose is to manage the primary login automation process and its related interactions.


**7. Test Cases**

The Test Cases directory contains the individual test scenarios executed by Katalon Studio.

This project includes:

Test Cases/Login/

The Login folder contains test cases related to the Telkomsel login functionality.

Functions:

- Define login testing scenarios.
- Execute automated login steps.
- Validate expected application behavior.
- Organize test scenarios for easier execution and maintenance.


**8. Test Suites**

The Test Suites directory is used to organize multiple test cases into a single execution group.

It helps testers execute several related test cases together.


**9. Test Listeners**

The Test Listeners directory contains test execution listeners.

Test listeners can be used to handle events during the automation lifecycle, such as before or after test execution.


**10. Configuration and Project Files**

| **File / Directory** |	**Description** |
|---|---|
|.settings/ |	Project-specific IDE settings|
| settings/ |	Katalon project execution settings |
| .gitignore |	Specifies files and directories ignored by Git |
| build.gradle |	Gradle build and dependency configuration |
| console.properties |	Console execution properties |
Telkomsel Web.prj |	Main Katalon Studio project file |


## 🧪 Testing Scope

The current automation project focuses on functional testing of the Telkomsel login functionality.


**1. Login Testing**
- Login page element identification.
- Login functionality automation.
- Login page navigation.
- Phone number input automation.
- Web element interaction.
- Automated test execution using Katalon Studio.


**2. SIMPATI Login Testing**
- SIMPATI-related page navigation.
- SIMPATI login automation scripts.
- Utilization of SIMPATI-related URL data.
- Automated interaction with the required web elements.


**3. Web Element Identification**
- Identify and inspect web elements on the Telkomsel website.
- Locate input fields, buttons, and other interactive elements.
- Use Object Repository to manage web elements.
- Interact with website components through automation scripts.


**4. Data Management Testing**
- Retrieve website URLs from the Link Data Files.
- Retrieve phone number data from Login_Data.
- Use external test data during automation execution.
- Separate test data from automation scripts.


**5. Automated Test Execution**
- Execute test cases using Katalon Studio.
- Run automation using a supported web browser.
- Monitor test execution status.
- Review execution logs and test results.

**Note:** Additional test scenarios can be added as the project develops.


##  ⚙️ Prerequisites

Before running this project, make sure you have installed or prepared the following:

- Katalon Studio – Required to open and execute the automation project.
- Google Chrome – Recommended browser for web automation execution.
- Git – Optional, for cloning the repository.
- Internet Connection – Required to access the Telkomsel website.
- Valid Test Data – Required for executing login test scenarios.

  
## 🚀 How to Run
**1. Clone the repository**

Open your terminal or command prompt and execute:
```
bash 
git clone https://github.com/fayakunilham/Telkomsel-Web-Automation-Katalon.git
```

**2. Open Katalon Studio**

Launch Katalon Studio on your computer.

**3. Open the project**
- Select File → Open Project.
- Navigate to the cloned project directory.
- Select Telkomsel Web.prj.
- Wait until the project finishes loading.

**4. Check the Project Configuration**

Before executing the automation:

- Check the Object Repository.
- Make sure the required web elements are available.
- Check the Scripts directory.
- Verify the Test Cases directory.
- Make sure the Data Files are properly configured.

**5. Check the Data Files**

Navigate to the Data Files section in Katalon Studio.

Verify the following files:


| **Data File** |	**What to Check** |
|---|---|
| Link_Login |	Make sure the login URL is correct and accessible |
| Link_User_SIMPATI |	Make sure the SIMPATI-related URL is correct |
| no_hp |	Make sure the phone number test data is available |

Ensure the required data is configured correctly before running the test cases.

**6. Run the Test Case**
 1. Navigate to Test Cases.
 2. Open the Login folder.
 3. Select the desired test case.
 4. Click the Run button.
 5. Select your preferred browser, such as Google Chrome.
 6. Wait until the automation execution is completed.


**7. Review Test Results**

After execution, review the test logs and execution results in Katalon Studio.

Check the following:

- Test execution status.
- Login page navigation.
- Web element identification.
- Phone number input process.
- Automation script execution.
- Any errors or failed test steps.


## 📊 Expected Results

After executing the automation project, the expected results include:

- The Telkomsel login page can be accessed.
- Required web elements can be identified.
- The automation script can retrieve the configured login URL.
- The automation script can retrieve phone number test data.
- The phone number can be entered into the login input field.
- SIMPATI-related navigation can be performed when required by the test scenario.
- The automation test case can execute according to its defined steps.
- Test execution results are displayed in Katalon Studio.
  
**Note:** Actual login success depends on the validity of the test data, the application's authentication process, and the availability of the Telkomsel website.

## 📸 Test Evidence

Screenshots and test execution evidence can be added to this section to document the automation testing process.

Recommended evidence includes:

**1. Katalon Studio Project**

Screenshot showing the opened Telkomsel Web Automation project and its directory structure.

**2. Data Files**

Screenshot showing the Data Files configuration, including:

- Link
- Link_Login
- Link_User_SIMPATI
- Login_Data
- no_hp

**3. Object Repository**

Screenshot showing the stored web elements used during login automation.

**4. Login Test Execution**

Screenshot showing the automation process running in the browser.

**5. Test Execution Results**

This section presents the test execution results in Katalon Studio, providing visual evidence of the automation testing process.

**Test Execution Evidence**

!Test Execution Results

_Figure 1. Test execution results displayed in Katalon Studio._

## ⚠️ Notes and Limitations
- Make sure Katalon Studio is properly installed and configured.
- Ensure all required Data Files are available before executing test cases.
- Verify that URLs stored in the Link folder are correct and accessible.
- Use valid and authorized test phone numbers.
- Make sure the Object Repository contains the required web elements.
- Website interface changes may require updates to the Object Repository and automation scripts.
- Network issues or website availability may affect automation execution.
- Authentication requirements, OTP verification, or other security mechanisms may affect the login testing process.
- Do not expose confidential credentials or personal information in public repositories.


## 🔮 Future Improvements

Additional automation features can be implemented to improve the project, including:

- Expand login test scenarios.
- Add positive and negative login testing.
- Implement more data-driven testing scenarios.
- Add automated validation and assertion.
- Improve screenshot and test reporting functionality.
- Add cross-browser testing.
- Implement additional functional testing for other Telkomsel website features.


## 👨‍💻 Author
**Fayakun Ilham**

- GitHub: @fayakunilham
- Project: Telkomsel Web Automation - Katalon Studio
- GitHub Repository: Telkomsel-Web-Automation-Katalon
- LinkedIn: Fayakun Ilham Pradana

---
⭐ If you find this project useful, feel free to star the repository!


## ⚖️ Disclaimer

This project is developed for educational and software testing purposes only.

Telkomsel is a trademark of its respective owner. This project is an independent automation testing project and is not officially affiliated with, endorsed by, or associated with Telkomsel.

All trademarks, logos, and product names belong to their respective owners.

⭐ If you find this project useful, feel free to star the repository!
**Disclaimer:** This project is intended for educational and software testing purposes. Telkomsel is a trademark of its respective owner. This project is not officially affiliated with Telkomsel.
