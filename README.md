# Travel Insurance Self‑Service Application

A simple full‑stack web application built as a **technical assessment** to demonstrate backend business logic implementation, validation, and data persistence for a travel insurance self‑service flow.

This project is intentionally scoped to a **4–6 hour weekend exercise**, focusing on **correctness and clarity over UI polish**.

---

## ✨ Features

- Multi‑step insurance purchase journey
- Backend‑driven validation and pricing
- Support for Single Trip and Annual coverage
- NRIC‑based date of birth & gender derivation
- SQLite persistence (customers & policies)
- Simple, server‑rendered UI (Thymeleaf)

---

## 🧭 User Journey

1. **Travel Details**

   - Coverage type (Single Trip / Annual)
   - Area of travel
   - Start date

2. **Plan Selection**

   - Plan A or Plan B
   - Pricing table displayed for reference

3. **Customer Information**

   - Name, NRIC, contact and address details
   - Date of birth and gender derived automatically

4. **Summary & Confirmation**

   - Full policy details
   - Calculated end date
   - Total price

---

## 📐 Business Rules Implemented

### Coverage

- **Single Trip**

  - Maximum duration: **180 days**

- **Annual Coverage**

  - Fixed duration: **1 year minus 1 day**

### Area of Travel

- **Area 1**: Asia‑Pacific countries
- **Area 2**: Europe + Area 1
- **Area 3**: Worldwide (excluding restricted countries)
- **Area 4**: Malaysia only (Peninsular ↔ East Malaysia)

> ⚠️ Area 4 is **not applicable** for Annual Coverage

---

### Pricing

Pricing is calculated on the backend based on:

- Coverage type
- Plan (A / B)
- Area of travel
- Duration (for Single Trip)

All pricing rules strictly follow the provided requirement document.

---

### Customer Validation

- **NRIC**

  - Exactly 12 digits
  - First 6 digits represent DOB (YYMMDD)
  - Gender derived from last digit

- **Email**

  - Standard email format

- **Mobile Number**

  - Numeric only
  - 9–11 digits
  - Must start with `01`

- **Post Code**

  - Exactly 5 digits

---

## 💾 Data Persistence

- SQLite database (auto‑created on startup)

- Stores:

  - Customer details
  - Insurance policies
  - Selected plans and calculated prices

- One customer can purchase **multiple insurance policies**

---

## 🛠 Tech Stack

- **Java 17**
- **Spring Boot (Maven)**
- **Spring Data JPA / Hibernate**
- **SQLite**
- **Thymeleaf**

---

## ▶️ Running the Application Locally

### Prerequisites

- Java 17+
- Maven

### Steps

```bash
git clone <repository-url>
cd insurance-app
mvn clean spring-boot:run
```

Application will be available at:

```
http://localhost:8080
```

---

## 🔌 REST API (Optional)

The backend also exposes a REST endpoint:

```
POST /api/insurance
```

This endpoint:

- Validates all inputs
- Calculates pricing
- Persists customer and policy data

---

## 📝 Notes for Reviewers

- UI is intentionally minimal&#x20;
- All validation and calculations are handled on the backend
- Focus is placed on business rule correctness and clean structure
- No external frontend build tools are used

---

## 👤 Author

Nicholas Chen.

