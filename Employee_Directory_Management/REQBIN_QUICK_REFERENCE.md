# 🚀 Employee Directory REST API – Quick Start for Reqbin

## Server Info
- **Status:** ✅ Running on `http://localhost:8080`
- **Base URL:** `http://localhost:8080/api/employees`
- **Content-Type:** `application/json`

---

## 📋 Quick API Reference

| Operation | Method | Endpoint | Body |
|-----------|--------|----------|------|
| List all employees | GET | `/api/employees` | ❌ No |
| Get employee by ID | GET | `/api/employees/1` | ❌ No |
| **Add new employee** | POST | `/api/employees` | ✅ YES |
| Update all fields | PUT | `/api/employees/1` | ✅ YES |
| Update department/salary | PATCH | `/api/employees/1` | ✅ YES |
| Delete employee | DELETE | `/api/employees/1` | ❌ No |
| Search by department | GET | `/api/employees/search/by-department?department=IT` | ❌ No |

---

## 🧪 Test Cases (Copy & Paste to Reqbin)

### ✅ Test 1: Get All Employees
```
Method: GET
URL: http://localhost:8080/api/employees
```
**Expected:** 200 OK with array of 5 employees

---

### ✅ Test 2: Get Single Employee by ID
```
Method: GET
URL: http://localhost:8080/api/employees/1
```
**Expected:** 200 OK with Anjali Mehta details

---

### ✅ Test 3: Create New Employee
```
Method: POST
URL: http://localhost:8080/api/employees
Content-Type: application/json

{
  "name": "Mike Johnson",
  "email": "mike.johnson@bank.com",
  "phone": "9876500020",
  "department": "Treasury",
  "salary": 82000,
  "position": "Treasury Manager"
}
```
**Expected:** 201 Created with new employee data

---

### ✅ Test 4: Update Employee (Full Update with PUT)
```
Method: PUT
URL: http://localhost:8080/api/employees/3
Content-Type: application/json

{
  "name": "Priya Sharma Singh",
  "email": "priya.singh@bank.com",
  "phone": "9876500002",
  "department": "Risk Management",
  "salary": 88000,
  "position": "Senior Financial Analyst"
}
```
**Expected:** 200 OK with updated employee

---

### ✅ Test 5: Partial Update (PATCH - Only Department & Salary)
```
Method: PATCH
URL: http://localhost:8080/api/employees/1
Content-Type: application/json

{
  "department": "Operations",
  "salary": 68000
}
```
**Expected:** 200 OK with updated employee (other fields unchanged)

---

### ✅ Test 6: Delete Employee
```
Method: DELETE
URL: http://localhost:8080/api/employees/3
```
**Expected:** 200 OK with success message

---

### ✅ Test 7: Search by Department
```
Method: GET
URL: http://localhost:8080/api/employees/search/by-department?department=IT
```
**Expected:** 200 OK with matching employees

---

## 📝 Full JSON Response Examples

### GET All Employees (200 OK)
```json
{
  "status": "success",
  "message": "Retrieved all employees",
  "count": 5,
  "data": [
    {
      "id": 1,
      "name": "Anjali Mehta",
      "email": "anjali.mehta@bank.com",
      "phone": "9876543210",
      "department": "HR",
      "salary": 65000.0,
      "position": "HR Manager"
    }
  ]
}
```

### POST New Employee (201 Created)
```json
{
  "status": "success",
  "message": "Employee 'Mike Johnson' registered successfully",
  "data": {
    "id": 6,
    "name": "Mike Johnson",
    "email": "mike.johnson@bank.com",
    "phone": "9876500020",
    "department": "Treasury",
    "salary": 82000.0,
    "position": "Treasury Manager"
  }
}
```

### DELETE Employee (200 OK)
```json
{
  "status": "success",
  "message": "Employee 'Priya Sharma' deleted successfully",
  "deletedId": 3
}
```

### Error Response (404 Not Found)
```json
{
  "status": "error",
  "message": "Employee with ID 999 not found"
}
```

---

## 🔧 How to Test in Reqbin

1. Go to **https://reqbin.com**
2. Select **HTTP Method** (GET/POST/PUT/PATCH/DELETE)
3. Paste **URL** from above
4. If POST/PUT/PATCH:
   - Click **Body** tab
   - Select **JSON** option
   - Paste the JSON from above
5. Click **Send** button
6. View response in the **Response** section

---

## 📊 Sample Data in Database

| ID | Name | Email | Department | Salary | Position |
|---|---|---|---|---|---|
| 1 | Anjali Mehta | anjali.mehta@bank.com | HR | 65000 | HR Manager |
| 2 | Rohan Gupta | rohan.gupta@bank.com | IT | 90000 | Software Engineer |
| 3 | Priya Sharma | priya.sharma@bank.com | Finance | 80000 | Finance Analyst |
| 4 | Vikram Singh | vikram.singh@bank.com | Loans | 72000 | Loan Officer |
| 5 | Deepika Nair | deepika.nair@bank.com | Operations | 68000 | Branch Manager |

---

## ✨ Key Features

✅ **Complete CRUD Operations** - Create, Read, Update, Delete  
✅ **Partial Updates** - Update only specific fields (department, salary)  
✅ **Search Functionality** - Search employees by department  
✅ **Error Handling** - Proper HTTP status codes & error messages  
✅ **CORS Enabled** - Can be called from any domain  
✅ **JSON Responses** - All responses in clean JSON format  

---

## 💾 Database Details

- **Host:** localhost
- **Port:** 3306
- **Database:** `employee_directory`
- **Table:** `employees`
- **Columns:** id, name, email, phone, department, salary, position

---

**Ready to test? Head to https://reqbin.com and paste any of the test cases above! 🚀**

