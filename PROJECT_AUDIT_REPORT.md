NEMCHI — INITIAL AUDIT & IMPROVEMENT REPORT
Date: 04 December 2026
Basis: NEMCHI_TUNISIA_FIXED(2).zip source inspection. No application runtime test was completed.

1. PROJECT INVENTORY
Java 17; Spring Boot 3.4.4; Spring MVC (spring-boot-starter-web); Thymeleaf;
Bootstrap 5.3.3 CDN (declared in project checklist and template markup); custom CSS;
browser validation JavaScript; Spring Boot Validation dependency; Maven.
No database dependency or repository layer. Vehicles and rentals are stored in ArrayList
fields inside singleton Spring services, so state is in-memory and resets on restart.

2. CORRECT / PRESENT
- Main class uses @SpringBootApplication and SpringApplication.run.
- Controller / service / model / template separation exists.
- Constructor injection is used in controllers and ReservationService.
- Vehicle inheritance and polymorphic price calculation are present.
- Reservation statuses and vehicle types are represented by enums.
- Thymeleaf expressions display model data and iterate lists.
- Vehicle CRUD routes and reservation create/return/cancel routes are implemented.
- Bootstrap stylesheet and bundle are included; forms use form-control/form-select.
- HTML constraints and a shared JavaScript checkValidity() script exist.
- Service-level rules check name, email, duration, start date, vehicle existence and availability.
- Vehicle service checks basic required values and positive price/range.

3. NEEDS IMPROVEMENT
- Validation feedback is generally flash-message based after redirect, rather than per-field.
- Submitted values are not preserved when server-side checks fail.
- Email validation in ReservationService is a simple contains("@") check.
- Numeric request parameters are typed directly; malformed input can fail during Spring binding before the controller's try/catch.
- Validate car seat count and bound its range on server-side as well.
- Avoid broad catch(Exception) where a narrow IllegalArgumentException or binding handling is clearer.
- Add focused automated tests for reservation price, invalid duration, vehicle availability, return/cancel and CRUD behavior.
- Bootstrap is included and meaningfully used on forms, but tables/nav/visual layout use a substantial amount of custom CSS; this is fine if the professor asks about the distinction.
- Confirm CDN connectivity during the live demo; the interface depends on Internet access for Bootstrap.

4. MISSING / NOT VERIFIED
- No persistent database: intentional according to README, but document this limitation.
- No browser-based end-to-end test evidence.
- No confirmed Maven build/startup in this environment.
- Added JUnit service tests are source additions, not executed here.

5. PROFESSOR-READY IMPROVEMENTS INCLUDED IN THIS PACKAGE
- Added focused JUnit tests for initial vehicle inventory, adding a vehicle, valid reservation pricing/availability,
  invalid duration, and returning a vehicle.
- Included study guide, professor Q&A, and practical checklist.
- Preserved original architecture, package names, application identity and in-memory design.

6. TESTING LIMITATION
Java is installed, but Maven is not available in the execution environment (command returned “mvn: command not found”).
Therefore no Maven compilation, JUnit execution, Spring Boot startup, browser navigation, or live form submission
is claimed as verified. Run `mvn test` and `mvn spring-boot:run` locally in IntelliJ or a Maven-enabled terminal.

7. RECOMMENDED LIVE VALIDATION
A) `mvn test`
B) `mvn spring-boot:run`
C) Open http://localhost:8080
D) Try empty vehicle form, price 0/negative, empty name, invalid email, past date and duration 0/91.
E) Create valid reservation; confirm vehicle becomes unavailable.
F) Return/cancel reservation; confirm availability returns.
G) Attempt deleting an actively rented vehicle.
H) Restart application and demonstrate/document the in-memory reset.
