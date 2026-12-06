NEMCHI — PRACTICAL VALIDATION CHECKLIST

Before the session
[ ] Open project in IntelliJ IDEA or another Java IDE.
[ ] Confirm JDK 17 configured.
[ ] Run `mvn test` (tests were added but not run in this delivery environment).
[ ] Run `mvn spring-boot:run` or launch GreenmoveApplication.
[ ] Confirm server starts at http://localhost:8080.
[ ] Ensure Internet access for Bootstrap CDN.
[ ] Review README and explain in-memory data reset on restart.
[ ] Know the role of every controller, service and model class.
[ ] Be able to explain @SpringBootApplication, @Controller, @GetMapping, @PostMapping,
    @RequestParam, @PathVariable, Model, @Service and constructor injection.
[ ] Be able to explain Bootstrap container/row/col-md-6/form-control/form-select.

Live demo
[ ] Open home page and show available vehicles.
[ ] Show vehicle filtering and dashboard.
[ ] Open add vehicle form; submit empty form and show browser validation.
[ ] Try zero/negative price and zero autonomy; show constraints and server rules.
[ ] Add a valid vehicle; confirm it appears in the list.
[ ] Edit a vehicle; confirm values update.
[ ] Create a reservation with empty name / malformed email / duration 0 or 91 / past date.
[ ] Create a valid reservation; explain price calculation.
[ ] Confirm the selected vehicle becomes unavailable.
[ ] Try deleting an actively rented vehicle; explain protection.
[ ] Return or cancel the rental; confirm vehicle availability returns.
[ ] Explain the form-validation.js checkValidity() flow.
[ ] Explain server-side validation is necessary even if HTML/JS validation exists.
[ ] Restart app and demonstrate that data resets because services store ArrayList data in memory.

Honesty checklist
[ ] Do not claim a database exists.
[ ] Do not claim authentication or payment processing exists.
[ ] Do not claim tests passed until `mvn test` has been run successfully.
[ ] If asked about a limitation, state it and explain a simple next step.
