# Anandi Smart Retail

A retail management app for a small clothing shop, built with Java, Spring Boot and MySQL.

**Status: Under development.** The Supplier module is working. Everything else is planned and listed in the roadmap below. I update this file as I build each feature.

---

## Why I am building this

Small shops usually keep purchase bills, supplier payments and daily sales in notebooks. It is hard to answer simple questions like:

- How much did we buy this month?
- How much do we still owe a supplier?
- Which bills are paid, and which are still pending?

I am building this app around how the shop actually works, so it is not a generic inventory system. The goal is to keep these records in one place and keep it simple to use.

---

## Modules

| # | Module | What it does | Status |
|---|--------|--------------|--------|
| 1 | Supplier | Keeps supplier details | In progress |
| 2 | Purchase Bills | Records bills for goods received (Cash or Credit) | Planned |
| 3 | Payments | Full and partial payments against bills | Planned |
| 4 | Sales | Daily sales records | Planned |
| 5 | Restock | Simple tracking of items to reorder | Planned |
| 6 | Reports | Summaries from the records above | Planned |

### 1. Supplier
Stores supplier details. This is kept separate from bills, so one supplier can have many bills.

### 2. Purchase Bills
Whenever goods arrive, a bill is recorded with its bill number, bill date, amount and supplier.

- **Cash (Nagdi) bills:** paid at the time of purchase, so nothing is left to pay.
- **Credit (Udhari) bills:** paid later, either in full or in parts. The status is `Unpaid`, `Partially Paid` or `Paid`.
- **Monthly purchase:** total purchase for a month (cash, credit and combined).
- **Yearly purchase:** total purchase for a year, with a month-wise breakup.
- **Supplier-wise purchase:** total purchase from each supplier, also for a selected month.
- Bills can be filtered by supplier, month, year, type and status.

### 3. Payments
Payments are recorded against a particular bill. Partial payments are allowed, and the remaining amount is calculated for every bill.

Example: a credit bill of ₹20,000

| Payment | Amount |
|---------|-------:|
| First | ₹5,000 |
| Second | ₹2,500 |
| Third | ₹10,000 |
| **Total paid** | **₹17,500** |
| **Remaining** | **₹2,500** |

The bill stays `Partially Paid` until the full amount is paid.

### 4. Sales
- Record daily sales
- View previous records
- Check sales for a selected date or month

### 5. Restock
- Add a request with the item name and required quantity
- Status moves from `Pending` to `Ordered` to `Received`
- View earlier requests

This only tracks requests. It does not track stock quantities.

### 6. Reports
- Monthly and yearly total purchasing
- Supplier-wise total purchasing
- Pending supplier bill amounts
- Payment records
- Daily and monthly sales

---

## Business Rules

- A purchase belongs to the month of its **bill date**.
- A payment belongs to the month in which it was **actually paid**.
- Purchases and payments are counted separately. For example, a bill made in November and paid in December counts as November purchasing and December payment. It is never counted as December purchasing.
- A cash bill is marked `Paid` right away.
- A payment cannot be more than the remaining amount of the bill.
- Reports are calculated from the original records. They do not store duplicate data.

---

## Out of Scope

This is not a full inventory system. These things are intentionally not included:

- Stock quantity management and stock movement
- Barcode, product variants, sizes and design codes
- Warehouse management
- Customer management and discounts

The shop only needs purchase bills and payment records, so I am keeping the project focused on that.

---

## Architecture

The project is a modular monolith. Each module has its own package inside one Spring Boot application.

```text
       Frontend (React - planned)
                  |
                  v
          Spring Boot Backend
                  |
   +--------+-----+-----+--------+--------+
   |        |           |        |        |
Supplier  Purchase    Sales   Restock  Payments
          Bills      Module   Module
   |        |           |        |        |
   +--------+-----+-----+--------+--------+
                  |
                  v
             MySQL Database
                  |
                  v
               Reports
```

### Planned database design

```text
suppliers (1) ----< (many) purchase_bills (1) ----< (many) payments
```

| Table | Main columns |
|-------|--------------|
| suppliers | id, name |
| purchase_bills | id, supplier_id, bill_number, bill_date, amount, bill_type (CASH / CREDIT), status |
| payments | id, bill_id, amount, payment_date |

This design may change as I build the modules. I will add an ER diagram once the Purchase Bills module is done.

---

## What is working right now

### Supplier module
- Create a supplier
- Get all suppliers
- Get a supplier by ID
- Delete a supplier
- Name validation (cannot be blank, 2 to 100 characters)
- Custom "not found" exception
- Global exception handler for validation and not-found errors

### API endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/suppliers` | Create a supplier |
| GET | `/api/suppliers` | Get all suppliers |
| GET | `/api/suppliers/{id}` | Get a supplier by ID |
| DELETE | `/api/suppliers/{id}` | Delete a supplier |

Sample request:

```json
POST /api/suppliers

{
  "name": "Shree Textiles"
}
```

Sample response:

```json
{
  "id": 1,
  "name": "Shree Textiles"
}
```

The update (PUT) endpoint is not built yet. It is on the roadmap.

---

## Tech Stack

| Area | Technology |
|------|------------|
| Language | Java 17 |
| Framework | Spring Boot, Spring Data JPA, Hibernate |
| API | REST, Jakarta Bean Validation |
| Database | MySQL 8.4 |
| Build tool | Maven |
| Tools | Eclipse IDE, MySQL Workbench, Postman, Git and GitHub |
| Frontend (planned) | HTML, CSS, JavaScript, React, Bootstrap |

---

## Project Structure

```text
anandi-smart-retail/
├── src/
│   ├── main/
│   │   ├── java/com/anandi/retail/
│   │   │   ├── supplier/
│   │   │   │   ├── controller/
│   │   │   │   │   └── SupplierController.java
│   │   │   │   ├── dto/
│   │   │   │   │   └── SupplierRequestDTO.java
│   │   │   │   ├── Supplier.java
│   │   │   │   ├── SupplierRepository.java
│   │   │   │   ├── SupplierService.java
│   │   │   │   └── ResourceNotFoundException.java
│   │   │   ├── exception/
│   │   │   │   └── GlobalExceptionHandler.java
│   │   │   └── AnandiSmartRetailApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── pom.xml
└── README.md
```

New packages for purchase bills, payments, sales and restock will be added as I build them.

---

## Running it locally

### What you need
- Java 17
- Maven
- MySQL 8.4
- Eclipse or any Java IDE

### Steps

**1. Clone the repository**

```bash
git clone https://github.com/<your-username>/anandi-smart-retail.git
cd anandi-smart-retail
```

**2. Create the database**

```sql
CREATE DATABASE anandi_smart_retail;
```

**3. Update the database settings**

Edit `src/main/resources/application.properties`:

```properties
spring.application.name=anandi-smart-retail

spring.datasource.url=jdbc:mysql://localhost:3307/anandi_smart_retail
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

Change the port, username and password to match your MySQL setup. Please do not commit your real password to GitHub.

**4. Run the app**

Run `AnandiSmartRetailApplication.java` from your IDE, or use:

```bash
mvn spring-boot:run
```

The backend starts at `http://localhost:8080`. I test the APIs with Postman.

---

## Roadmap

**Done**
- [x] Spring Boot project setup
- [x] MySQL connection
- [x] Supplier entity and repository
- [x] Supplier create, get all, get by ID and delete APIs
- [x] Request DTO and validation
- [x] Custom exception and global exception handler
- [x] Tested the Supplier APIs with Postman

**Next**
- [ ] Supplier update API
- [ ] Purchase bills (cash and credit)
- [ ] Full and partial payments
- [ ] Monthly and yearly purchase reports
- [ ] Supplier-wise purchase reports
- [ ] Daily sales
- [ ] Restock requests
- [ ] Unit tests for the service layer
- [ ] Swagger / OpenAPI documentation
- [ ] Docker setup (app + MySQL)
- [ ] React frontend and integration

**Later**
- [ ] User login and authentication
- [ ] Deployment

---

## About me

I am Darshika, a Full Stack developer (Aspiring) who likes working on the backend. This project is my attempt to build something that a real shop can actually use.

- GitHub: [Darshikatehare](https://github.com/Darshikatehare)
- LinkedIn: [darshika-tehare](https://www.linkedin.com/in/darshika-tehare/)

---

*This README is updated as I build and test each feature.*
