##### **Exploratory Testing Report-Monefy APP**



###### **##Overview**

An exploratory testing session was conducted on Monefy Mobile Application to evaluate its functionality, usability and data handling.

Testing focused on key workflows such as adding, modifying, deleting expenses , Adding Income and verifying balance updates.

Additional areas explored includes navigation, search functionality, filters, category management, account handling, currency and application settings.

This Session also covers features such as transfer functionality, reporting views and guide session to assess user experience and consistency.



**##Time Spent:-2 hours**



###### 

###### Charter 1:Add Income Functionality

###### **##Objective**

To verify if a user can successfully add income and verify if it amount gets updated in the appropriate transaction place.

###### **##Scope / Focus Areas**

1.Adding income with valid input

2.Adding income with invalid input(e.g. expression, negative values)

3.Adding income with maximum value.

4.Verifying  balance update after adding income

5.verifying different category section for income (i.e. Salary, Deposit, Savings)

6.Input field behaviour

###### **##Test activities Performed**

1.Added Income with valid amount(e.g:1000 Euro)

2.Selected different income categories(Salary, Deposit, Savings)

3.Entered invalid input(e.g:100-10)

4.Entered negative values

5.Observed balance change after adding income

###### **##Findings**

1.Income added successfully with valid input: Balance increased correctly after adding income 

\#Severity: Positive  Behaviours-High

2.Invalid input accepted in amount fieldhand modified the balance amount (eg:100-10=90):

Expected: Only number should be allowed not athematic expressions 

Actual: Application accepts expressions without validation 

Impact: Modified the balance amount 

**Severity: High**

3.Large values accepted without restriction: No limit on input Size

Impact: May result in unrealistic financial data

Severity: Medium

4.No input guidance or validation message: no hint about values entered

Impact: user may enter some invalid expression it has to show the expression if its validating else it should not accept

**Severity: Medium**

###### **##Observations**

1.Core functionality works correctly for valid inputs

2.Input validation is weak and inconsistent

3.Lack of restriction may lead to incorrect financial records.

###### **##Risks Identified:**

Incorrect data affecting balance

Misleading financial tracking

Reduces user trust in application 

###### **##Bugs:**

1.Invalid input like “100-10” is accepted in amount field.

Leads to incorrect balance calculation.

###### **##Priority :High**



###### **Charter 2: Add , Modify and delete Expenses**

###### **##Objective:**

To verify that users can add, edit and delete expenses correctly and all changes are accurately reflected in the balance and transaction list

###### **##Scope /Focus Areas**

1.Adding expense with valid and invalid inputs

2.Editing existing expense entries

3.Deleting expense entries

4.Verifying balance updates after each action 

5.Transaction list updates

###### **##Test activities Performed**

1.Added expenses with valid and invalid amount(e.g. 50 euro or 107-3)

2.Modifing existing expenses(change amount /category)

3.Delete an existing expense

4.Observe balance changes after each operation 

5.Verify updates in transaction history

###### **##Findings:**

1.Expenses added successfully with valid input

Transaction is recorded correctly

balance is reduced accordingly

**Severity: High**

Invalid input accepted in amount field

Only valid numeric values should be allowed inserted of accepting expression which may lead to invalid financial transaction

2.Modifing existing expenses

Expected: Editing an existing expense with tracking history(E.g.300 category bill after edit 350 category pet)

Actual : Editing an existing expense create confutation on how much was it edited and what was the previous value is not tracked

Impact: May lead to confusion or tracking modified history

**Severity: High**

3.Delete an existing expense

Expenses can be removed without strong warning

Impact: Risk of accidental data loss

**Severity :High**

4.Balance update correctly after valid operation

Adding , modifying and deleting reflects accurate balance

**Severity :High**

5.Verify updates in transaction History

Expected self explanatory icon to view transaction history and the history should contain all the addition, current amount and modified amount with categories details and deleted record with the mandate comment

Actual: Icon is not understandable ,No track of modified and deleted records.

**Severity :High**

###### **##Observation:**

Core functionality works correctly for standard use

input validation is weak

Edit/Delete actions could be more secured and user friendly

###### **##Risk:**

Accidental Deleting of transaction

Tracking history

Incorrect financial tracking due to invalid inputs

###### **##Bug**

1.Transactions can be deleted without confirmation.

Causes accidental data loss.

**2.Duplicate transactions can be added without warning.**

**Results in incorrect financial tracking.**

**3.No undo option after delete or edit actions.**

**Leads to permanent data loss.**

###### **Priority :High**

###### 

###### **Charter 3: Filter and Reporting**

###### **##Objective :** 

To verify that users can filter financial data correctly and that reports reflects accurate information

###### **##Scope/Focus Areas**

1.Day, week, month, year, All and Interval and choose date selection UI after selection

2.Accuracy of displayed balance and transactions after each filter

3.Visual representation

###### **##Test Activities Performed**

1.Switched between Day, week, month and year filters

2.Select interval and switch between interval values

3.Select custom date ranges using "choose date"

4.Observed changes in transaction list and balance

5.Checked graphical representation of expenses

###### **##Findings:**

1.Switched between Day, week, month and year filters

Expected: Selected filter option should be highlighted and transaction page should show data accordingly and not allow forward dates

Actual: Shows the transaction as per the selected filter but also all navigation to upcoming dates

Impact: The values for Date ,week month and year should not allow forward dates

**Severity: High**

2.Selected interval and switched between interval values

Expected: Selected filter option should be highlighted and it should allow to select the interval range and the selected interval range should be recorded and should be shown as a dropdown in Interval button and the range should be till current date 

Actual :Allows selection of range and the range value is getting added in interval button

Impact: Shows upcoming dates and the indication of selected interval in the button lis is not shown

**Severity: Medium**

3.Select custom date range using "choose date"

Expected: Selected data should be shown and it should have proper validations

Actual : Data is shown accurately but validations are not covered

Impact: Validations are not covered hence reflects in confusion

**Severity: Medium**

4.Confusing financial summary display

Income and expenses values shown separately

Other value is unclear

balance shows else where

Impact: User may misunderstand actual financial position

**Severity :Medium**

###### **##Observation:**

Core functionality works file

No validation

Reporting UI can be improved for clarity

###### **##Risk:**

Incorrect financial interpretation

User confusion in reports

###### **##Bugs**

**1.Reports allow future date selection.**

**Leads to incorrect financial insights.**

###### **Priority :Medium**



###### **Charter 4: Navigation \& Menu**

###### **##Objective:**

To evaluate usability and consistency of navigation within the application.

###### **##Scope/Focused Arears**

1.Side menu Navigation

2.Access to Guides, Settings, Categories, Currencies and Accounts

3.Screen Transitions

###### **##Test Activities Performed**

1.Opened Side Menu

2.Navigate through all menu options

3.Observed transitions between screens

4.Validating the contents displayed for each option

###### **##Findings**

1.Background screen interactive when menu option is selected

Interactive background screen may lad to miss the mean and sub mean selection

Impact :User may miss the selected data

**Severity**: Medium

###### **##Observations:**

Navigation is functional but lack polish

###### **##Risk:**

Reduced usability

User confusion

###### **##Bugs**

**1.Currency change does not change the value it will just change the currency type(Ex: euro 100 changed to INR should be RS.10201 but it will show INR 100)**

**Can confuse users about actual balance.**

**2.Icons in navigation are unclear.**

**Reduces usability and increases confusion.**

###### **Priority: Medium**



###### **Charter 4:Settings Option**

###### **##Objective:**

To evaluate the options presents under Settings

###### **##Scope/Focused Area**

1.Selection of setting option from the menu

2.Contens displayed when selected

3.Option present under settings

###### **##Test Activities Performed:**

1.Verified the selection of setting button option from menu

2.Contents and its functionality

3.validating each options present in Settings menu

###### **##Findings:**

More clarity on Balance option such as Budget mode, Future recurring records 

More languages can be added

Contact Support screen UI need to be more presenting

Details on Purchase Id need to be given

###### **##Impact:**

Option selection redirects to main page with out any confirmation

Explanation in once liner is required for certain options

###### **##Observation**

Setting option functionality works fine

But needs more clarity on the options and need to be more user friendly

###### **##Risk**

User confusion

###### **Priority: Low**





###### **Charter 5:Accounts and Transfer functionality Option**

###### **##Objective:**

To verify account handling and transfer operations.

###### **##Scope/Focused Areas:**

Account display and Selection

transfer between accounts

Balance updates

###### **##Test Activities Performed**

View available accounts

Explore transfer functionality

###### **##Findings**

1.Lack of clarity in account usage: Default  account shows without explanation

Impact: User Confusion

Severity: Low

2.Transfer functionality not clearly guided: No clear instruction or feedback

Impact: User may misuse feature

Severity: Medium

###### **##Observation:**

Feature exists but lacks usability support

###### **##Risk**

Incorrect fund transfer

Misunderstanding of account balances

###### **Priority: Medium**

###### 

###### **Charter 6: Categories Management**

###### **##Objective:** 

To Verify usability and clarity on transaction clarity

###### **##Scope/Focus Areas**

1.Expenses and income categories

2.Catogeries selection during transaction

###### **##Test Activities Performed**

1.Viewed available categories

2.Selected categories during expense/income creation

###### **##Findings:**

search or grouping for categories does not work  

hard to find category quickly

###### **##Impact:**

Reduced usability

severity :low

###### **##Observation**:

Categories are functional but not optimised

###### **##Risk:**

Misclassification of transaction

###### **Priority: Low**



###### **Chanter 7:Guides and help section**

###### **##Objective:** 

To evaluate the information support provided by the application

###### **##Scope/Focus Areas**

1.Accessibility of Guides

2.Content clarity

###### **##Test Activities Performed**

1.Opened Guides section

2.Reviewed available content

3.Redirection of pages when selected.

###### **##Findings**

No proper guidance on application 

Impact : User understandability

Severity:  Low

###### **##Observation:**

Need to add more content

###### **##Risk:**

User may not fully understand the contents present

###### **Priority: Low**



###### **Charter 8:Search Functionality**

###### **##Objective:**

To Verify the effectiveness of searching transactions

###### **##Scope/Focus Areas:**

Searching transactions by keywords or category

###### **##Test activities Performed**

1.Attempted to search transactions 

###### **##Findings:**

Search functionality works on for categories not for transaction type :hard to locate or use

Impact: Reduced usability

Severity: Low

###### **##Observation:**

Need to add more accurate search functionality

###### **##Risk:**

User may not get proper data on search

###### **Priority: Low**



###### 

###### **Charter 9:**API Testing Consideration:

###### **##Objective:**

To identify potential backend/API Level risks that could impact applications functionality.

###### **##Scope/Focused Area**

Transaction creation APIs(Expense/Income)

Data consistency between UI and background

validation at API level

Error Handling

###### **##Findings/observations**

1.Input validations may also be missing at API level if UI accepts invalid data

2.Incorrect or malformed data(e.g.100+3) could be stored in backend

3.Lack of proper validation could lead to inconsistent financial records across systems

4.API response should be validated for correctness(Status codes, data integrity)

###### **##Risk:**

Data inconsistence between front end and back end

Incorrect calculation

security risks if inputs are not sanitized

Data corruption due to invalid requests

###### **Priority: High**





###### \##API Automation Implementation

API automation was implemented using Rest Assured and TestNG to validate backend behavior

The following scenarios were automated:

1.Add Expense(Post request)

2.Retrive transaction(Get request)

3.Delete Transaction(Delete request)

4.Invalid Input Handling



All test cases were executed successfully with proper assertions on status codes and responses.

Execution Results

\* Total Tests :4

\* Passed: 4

\* Failed: 0

API responses were validated and printed i console.

As Monefy app does not expose public APIs, API automation was demonstrated using mock endpoints to simulate backend validation.















&#x20; 





