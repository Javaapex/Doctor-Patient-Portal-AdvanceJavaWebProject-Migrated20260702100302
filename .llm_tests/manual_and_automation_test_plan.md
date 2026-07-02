**Test Plan for Migrated Java Project**
=====================================

### Unit Test Inventory

| Class/Function | Description | Expected Result |
| --- | --- | --- |
| `AdminLoginServlet` | `doPost` method | Successful login for admin user |
| `AdminLoginServlet` | `doPost` method | Failed login for non-admin user |
| `AdminLogoutServlet` | `doGet` method | Successful logout |
| `Appointment` | Constructor | No errors |
| `Appointment` | Setter/Getter methods | No errors |

### Automated Test Plan

#### Integration/API Checks

| Test Case | Description | Expected Result |
| --- | --- | --- |
| Integration Test | Verify admin login functionality | Successful login |
| Integration Test | Verify admin logout functionality | Successful logout |
| API Test | Verify appointment creation functionality | Successful creation |

#### Regression Suite

| Test Case | Description | Expected Result |
| --- | --- | --- |
| Regression Test | Verify admin login functionality after logout | Successful login |
| Regression Test | Verify appointment creation functionality after admin login | Successful creation |

### Manual Test Cases

#### Top User Flows

| Test Case | Description | Steps | Expected Result |
| --- | --- | --- | --- |
| Admin Login | Verify admin login functionality | 1. Navigate to admin login page <br> 2. Enter admin credentials <br> 3. Click login button | Successful login |
| Admin Logout | Verify admin logout functionality | 1. Navigate to admin dashboard <br> 2. Click logout button | Successful logout |
| Appointment Creation | Verify appointment creation functionality | 1. Navigate to appointment creation page <br> 2. Enter appointment details <br> 3. Click create button | Successful creation |

### Version-Migration Focus

| Test Case | Description | Expected Result |
| --- | --- | --- |
| Dependency Version Change | Verify dependency version change does not break functionality | No errors |
| Runtime Version Change | Verify runtime version change does not break functionality | No errors |
| Java 21 Migration | Verify Java 21 migration does not break functionality | No errors |

### Test Data

| Test Case | Test Data |
| --- | --- |
| Admin Login | admin@gmail.com, admin |
| Admin Logout | No test data required |
| Appointment Creation | Various appointment details (e.g. name, date, time, etc.) |

### Test Environment

| Test Case | Test Environment |
| --- | --- |
| Admin Login | Java 21, Tomcat 10 |
| Admin Logout | Java 21, Tomcat 10 |
| Appointment Creation | Java 21, Tomcat 10 |