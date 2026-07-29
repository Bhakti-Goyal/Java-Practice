# Employee Directory Management System – REST API Documentation

**Base URL:** `http://localhost:8080/api`

---

## API Endpoints

### 1️⃣ GET ALL EMPLOYEES
**Endpoint:** `GET /api/employees`

**Description:** Retrieve all employees from the directory

**Response (200 OK):**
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
    },
    {
      "id": 2,
      "name": "Rohan Gupta",
      "email": "rohan.gupta@bank.com",
      "phone": "9876500001",
      "department": "IT",
      "salary": 90000.0,
      "position": "Software Engineer"
    }
  ]
}
```

---

### 2️⃣ GET EMPLOYEE BY ID
**Endpoint:** `GET /api/employees/{id}`

**Example:** `GET http://localhost:8080/api/employees/1`

**Response (200 OK):**
```json
{
  "status": "success",
  "message": "Employee found",
  "data": {
    "id": 1,
    "name": "Anjali Mehta",
    "email": "anjali.mehta@bank.com",
    "phone": "9876543210",
    "department": "HR",
    "salary": 65000.0,
    "position": "HR Manager"
  }
}
```

**Response (404 Not Found):**
```json
{
  "status": "error",
  "message": "Employee with ID 999 not found"
}
```

---

### 3️⃣ CREATE NEW EMPLOYEE
**Endpoint:** `POST /api/employees`

**Content-Type:** `application/json`

**Request Body:**
```json
{
  "name": "John Doe",
  "email": "john.doe@bank.com",
  "phone": "9876500005",
  "department": "Finance",
  "salary": 75000,
  "position": "Finance Manager"
}
```

**Response (201 Created):**
```json
{
  "status": "success",
  "message": "Employee 'John Doe' registered successfully",
  "data": {
    "id": 6,
    "name": "John Doe",
    "email": "john.doe@bank.com",
    "phone": "9876500005",
    "department": "Finance",
    "salary": 75000.0,
    "position": "Finance Manager"
  }
}
```

---

### 4️⃣ UPDATE EMPLOYEE (Full Update)
**Endpoint:** `PUT /api/employees/{id}`

**Example:** `PUT http://localhost:8080/api/employees/1`

**Content-Type:** `application/json`

**Request Body:**
```json
{
  "name": "Anjali Mehta Singh",
  "email": "anjali.singh@bank.com",
  "phone": "9876543999",
  "department": "Finance",
  "salary": 72500,
  "position": "Senior HR Manager"
}
```

**Response (200 OK):**
```json
{
  "status": "success",
  "message": "Employee 'Anjali Mehta Singh' updated successfully",
  "data": {
    "id": 1,
    "name": "Anjali Mehta Singh",
    "email": "anjali.singh@bank.com",
    "phone": "9876543999",
    "department": "Finance",
    "salary": 72500.0,
    "position": "Senior HR Manager"
  }
}
```

---

### 5️⃣ PARTIAL UPDATE (Department/Salary Only)
**Endpoint:** `PATCH /api/employees/{id}`

**Example:** `PATCH http://localhost:8080/api/employees/3`

**Content-Type:** `application/json`

**Request Body (Update only salary):**
```json
{
  "salary": 85000,
  "department": "Risk Management"
}
```

**Response (200 OK):**
```json
{
  "status": "success",
  "message": "Employee with ID 3 updated successfully",
  "data": {
    "id": 3,
    "name": "Priya Sharma",
    "email": "priya.sharma@bank.com",
    "phone": "9876500002",
    "department": "Risk Management",
    "salary": 85000.0,
    "position": "Finance Analyst"
  }
}
```

---

### 6️⃣ DELETE EMPLOYEE
**Endpoint:** `DELETE /api/employees/{id}`

**Example:** `DELETE http://localhost:8080/api/employees/6`

**Response (200 OK):**
```json
{
  "status": "success",
  "message": "Employee 'John Doe' deleted successfully",
  "deletedId": 6
}
```

**Response (404 Not Found):**
```json
{
  "status": "error",
  "message": "Employee with ID 999 not found"
}
```

---

### 7️⃣ SEARCH BY DEPARTMENT
**Endpoint:** `GET /api/employees/search/by-department?department={department}`

**Example:** `GET http://localhost:8080/api/employees/search/by-department?department=Finance`

**Response (200 OK):**
```json
{
  "status": "success",
  "message": "Search results for department: Finance",
  "count": 2,
  "data": [
    {
      "id": 3,
      "name": "Priya Sharma",
      "email": "priya.sharma@bank.com",
      "phone": "9876500002",
      "department": "Finance",
      "salary": 85000.0,
      "position": "Finance Analyst"
    }
  ]
}
```

---

## Testing with Reqbin

### How to Test in Reqbin (https://reqbin.com)

1. **Open Reqbin** → https://reqbin.com
2. **Select HTTP Method** (GET, POST, PUT, DELETE, PATCH)
3. **Enter URL** (e.g., `http://localhost:8080/api/employees`)
4. **For POST/PUT/PATCH**: Click "Body" tab → Select "JSON" → Paste JSON payload
5. **Click "Send"** to execute the request

---

## Example Reqbin Tests

### Test 1: Get All Employees
```
Method: GET
URL: http://localhost:8080/api/employees
```

### Test 2: Get Employee by ID
```
Method: GET
URL: http://localhost:8080/api/employees/2
```

### Test 3: Create New Employee
```
Method: POST
URL: http://localhost:8080/api/employees
Content-Type: application/json

Body:
{
  "name": "Priya Verma",
  "email": "priya.verma@bank.com",
  "phone": "9876500010",
  "department": "Compliance",
  "salary": 71000,
  "position": "Compliance Officer"
}
```

### Test 4: Update Department & Salary
```
Method: PATCH
URL: http://localhost:8080/api/employees/1
Content-Type: application/json

Body:
{
  "department": "IT",
  "salary": 95000
}
```

### Test 5: Delete Employee
```
Method: DELETE
URL: http://localhost:8080/api/employees/3
```

### Test 6: Search by Department
```
Method: GET
URL: http://localhost:8080/api/employees/search/by-department?department=IT
```

---

## HTTP Status Codes

| Code | Meaning |
|------|---------|
| 200 | Success (GET, PUT, PATCH, DELETE) |
| 201 | Created (POST) |
| 400 | Bad Request (Invalid JSON/data) |
| 404 | Not Found (Employee ID doesn't exist) |
| 500 | Server Error |

---

## CURL Command Examples

```bash
# Get All Employees
curl -X GET "http://localhost:8080/api/employees"

# Get Employee by ID
curl -X GET "http://localhost:8080/api/employees/1"

# Create New Employee
curl -X POST "http://localhost:8080/api/employees" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john@bank.com",
    "phone": "9876543210",
    "department": "Finance",
    "salary": 75000,
    "position": "Finance Manager"
  }'

# Update Employee (Full)
curl -X PUT "http://localhost:8080/api/employees/1" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Anjali Mehta Singh",
    "email": "anjali.singh@bank.com",
    "phone": "9876543999",
    "department": "Finance",
    "salary": 72500,
    "position": "Senior HR Manager"
  }'

# Partial Update (PATCH - Salary & Department Only)
curl -X PATCH "http://localhost:8080/api/employees/3" \
  -H "Content-Type: application/json" \
  -d '{
    "salary": 85000,
    "department": "Risk Management"
  }'

# Delete Employee
curl -X DELETE "http://localhost:8080/api/employees/6"

# Search by Department
curl -X GET "http://localhost:8080/api/employees/search/by-department?department=IT"
```

---

## Database Details

- **Database:** `employee_directory`
- **Table:** `employees`
- **Columns:** id, name, email, phone, department, salary, position

---

## Architecture

```
REST Controller (JSON) 
    ↓
Service Layer
    ↓
Repository Layer (JDBC Template)
    ↓
MySQL Database
```

---

✅ **API is live and ready to test!**

Start your Spring Boot application and use any of the methods above to test.

