
# Car Rental System — Swing UI + DAO/Service (Full Project)

**DB:** `jdbc:mysql://localhost:3306/car_rental_system`  
**User:** `root` — **Pass:** `143143`

## How to Run (Eclipse/IntelliJ)
1. Create MySQL DB and tables using `schema.sql` (provided).
2. Import project as **Existing Java Project** (or create a plain Java project and copy `src/` + `images/`).
3. Add MySQL JDBC driver (Connector/J) to classpath.
4. Run: `com.ui.MainSwing` as Java Application.
5. Replace `images/logo.png` and `images/car_bg.jpg` with your own if you like.

## Admin Login
- **Username:** `Ravi`
- **Password:** `143143`

## Tables Assumed
- `cars` (id, brand, model, reg_no, rent_per_day, status)
- `customer` (id, name, phone, email, password)
- `booking` (id, customer_id, car_id, start_date, end_date, total_price, status)

> Note: Passwords are stored in plain text to match your console project. For production, use hashing.

## Structure
```
src/
  com/model/ (Car, Customer, Booking)
  com/dao/   (DBUtil, CarDAO, CustomerDAO, BookingDAO, Auth_DAO, UI_Booking_DAO)
  com/service/ (CarService, CustomerService, BookingService)
  com/ui/ (MainSwing, AdminDashboard, CustomerAuthUI, CustomerDashboard)
images/
  logo.png
  car_bg.jpg
schema.sql
README.md
```
