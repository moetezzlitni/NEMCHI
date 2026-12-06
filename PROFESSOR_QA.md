NEMCHI — PROFESSOR QUESTIONS & ANSWERS
Answers are grounded in the supplied code. “File” references indicate where to open during oral validation.

LEVEL 1 — BASIC CONCEPTS
1. What is a framework? A framework is a reusable structure and set of rules/tools that helps build an application.
2. What is Spring Boot? It simplifies Spring configuration and starts a web app with an embedded server and auto-configuration.
3. What is Maven? A build/dependency tool; it reads pom.xml, downloads libraries, compiles and runs tests.
4. What is a dependency? An external library/module the project uses, declared in pom.xml.
5. What is Spring MVC? Spring's web pattern for handling requests through controllers and returning views or responses.
6. What is Thymeleaf? A server-side template engine that inserts model data into HTML.
7. What is Bootstrap? A CSS/JS frontend toolkit with responsive grid and ready-made UI classes.
8. What is Java 17 in this project? The configured Java language/runtime version in pom.xml.
9. What is an HTTP request? A browser message asking the server for a resource or submitting data.
10. GET vs POST? GET commonly retrieves a page/data; POST submits data or performs an operation.

LEVEL 2 — PROJECT ORGANIZATION
11. Why create controllers? They map web URLs to methods and coordinate request, service and view.
12. What is a service? A class that contains business operations/rules, away from page rendering.
13. What is a model? An object representing project data, such as Vehicule or Reservation.
14. Why separate business logic from controllers? Easier to understand, reuse and test; controllers stay focused on HTTP.
15. How are templates connected to controllers? Controller returns a template name and supplies values in Model.
16. What is dependency injection? Spring creates/manages service objects and provides them to classes that need them.
17. Why constructor injection? Dependencies are explicit and the object can be built with required services.
18. What does @Service do? Registers a service class as a Spring component.
19. Why is Vehicule abstract? It defines common vehicle data and required methods while concrete types implement differences.
20. What is polymorphism here? A Vehicule reference can point to a bike, scooter or car and call its overridden price method.

LEVEL 3 — PROPERTIES AND CODE
21. What does @SpringBootApplication do? Combines Boot configuration, auto-configuration and component scanning.
22. What does @Controller do? Marks a Spring MVC controller whose methods can return view names.
23. @GetMapping vs @PostMapping? They map GET retrieval routes vs POST form/operation routes.
24. What does @RequestParam do? Binds a query or submitted form field to a method parameter.
25. What does @PathVariable do? Reads a path segment, e.g. id from /vehicles/edit/{id}.
26. What does Model do? Stores attributes that the template can read while rendering.
27. What does th:text do? Inserts expression output as escaped text into an HTML element.
28. What does th:each do? Iterates over a collection and renders an element per item.
29. What does th:action do? Builds a form's destination URL using Thymeleaf.
30. What is Bootstrap container? A responsive width/spacing wrapper for page content.
31. What is row? A Bootstrap grid row used to group columns.
32. What does col-md-6 mean? Half-width column at medium screens and larger; typically full width on small screens.
33. What does form-control do? Applies Bootstrap's standard styling to text/number/email inputs and similar controls.
34. class vs id? class can be shared by many elements; id should uniquely identify one element on a page.
35. What does required do? Browser constraint requiring a value before normal form submission.
36. Why validate on server too? Browser checks can be bypassed; server is authoritative for business rules.

LEVEL 4 — ACTUAL NEMCHI IMPLEMENTATION
37. Explain the reservation controller. ReservationController maps /rentals routes, loads available vehicles, calls ReservationService on POST and redirects with flash feedback. File: controller/ReservationController.java.
38. Where is the rental price calculated? The concrete vehicle's calculerPrixLocation(int jours) method. Files: model/VeloElectrique.java, ScooterElectrique.java, VoitureElectrique.java.
39. How is a vehicle selected? The form sends vehiculeId; ReservationService finds it through VehiculeService.trouverParId(). File: service/ReservationService.java.
40. What happens after a valid reservation? Service creates Client and Reservation, increments reservation ID and sets vehicle disponible=false.
41. What if a vehicle is already unavailable? ReservationService throws IllegalArgumentException; controller displays a flash error after redirect.
42. What happens if duration is 0 or above 90? ReservationService rejects it. The rental form also declares HTML min=1/max=90.
43. How is a vehicle made available again? ReservationService.retourner() or annuler() changes status and sets available=true.
44. Can a currently rented vehicle be deleted? VehiculeController checks ReservationService.possedeLocationActive() and refuses deletion.
45. What happens after app restart? In-memory service lists are recreated; demo vehicles return and reservations disappear.
46. How are types distinguished? The subclasses override getType()/getIcone(); TypeVehicule enum lists VELO, SCOOTER and VOITURE.
47. Why use a switch in creerVehicule()? It chooses the correct concrete subclass based on submitted type.
48. What is the Dashboard displaying? Counts and recent reservation info obtained from both services and placed in Model.
49. Where is Bootstrap loaded? CSS CDN links in page templates and Bootstrap bundle script near the page end.
50. How does form-validation.js work? It finds needs-validation forms, calls checkValidity() for each eligible field, marks invalid/valid classes and blocks invalid submit.
51. Is validation only JavaScript? No. HTML constraints and server-side checks exist too; the service enforces reservation rules.
52. What would you add for persistent data? A database, Spring Data JPA entities/repositories and configuration, after discussing scope with professor.
53. What test cases were added? Vehicle sample count/add, valid reservation price and availability, invalid duration, and vehicle return. File: src/test/java/com/greenmove/service.
54. What is the biggest limitation? Data is in memory and resets on restart; no login or payment system.
55. How would you explain the architecture in one sentence? Controller receives HTTP, service applies business rules to model objects, controller returns a Thymeleaf view rendered for the browser.

For oral simulation: ask one question at a time and let the student answer before showing the answer key.
