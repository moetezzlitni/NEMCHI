NEMCHI — FRAMEWORK STUDY GUIDE
Simple English | Based on the supplied source

1. TECHNOLOGY AND STRUCTURE
pom.xml — Maven project descriptor. It sets Spring Boot parent version 3.4.4, Java 17,
project coordinates, and dependencies: web, Thymeleaf, validation, DevTools and test starter.
A dependency is a library Maven downloads and makes available to the project.

src/main/java/com/greenmove/GreenmoveApplication.java
@SpringBootApplication enables Spring Boot configuration, component scanning and auto-configuration.
main() calls SpringApplication.run(...) to start the app and embedded web server.

controller/
HomeController: GET /; adds available vehicles to Model and returns view name "index".
DashboardController: GET /dashboard; asks services for totals and latest reservations, then returns "dashboard".
VehiculeController: routes under /vehicles; lists, filters, adds, edits and deletes vehicles.
ReservationController: routes under /rentals; lists, displays form, creates, returns and cancels reservations.

@Controller tells Spring MVC this class handles web requests and returns view names.
@GetMapping maps an HTTP GET request to a method. @PostMapping maps a POST submission.
@RequestParam reads a named query/form parameter. @PathVariable reads a value in the URL path.
Model carries values from controller to Thymeleaf template. RedirectAttributes carries flash messages
through a redirect. Constructor injection lets Spring supply service objects.

service/
VehiculeService owns the vehicle collection and operations such as list, find, add, edit, delete and counts.
ReservationService owns reservations and business rules. It verifies user data, finds a vehicle,
checks availability, calculates price, creates the reservation and changes availability.
@Service marks a class as a Spring-managed service component.

model/
Vehicule is abstract and contains shared fields: id, marque, modele, prixJournalier, autonomieKm, disponible.
It declares calculerPrixLocation(), getType() and getIcone() as abstract methods.
VeloElectrique, ScooterElectrique and VoitureElectrique inherit common vehicle data and override price/type/icon.
This demonstrates inheritance, method overriding and polymorphism.
Client holds customer name/email/phone. Reservation holds client, vehicle, date, duration, total and status.
StatutReservation enum: EN_COURS, TERMINEE, ANNULEE. TypeVehicule enum: VELO, SCOOTER, VOITURE.

Price rules in actual code:
- Bicycle: daily price × days.
- Scooter: daily price × days + 3 DT service fee.
- Car: daily price × days + 10 DT cleaning fee.
These are project demonstration rules, not real market prices.

templates/
index.html, dashboard.html, vehicles.html, vehicle-form.html, vehicle-edit.html,
rentals.html and rental-form.html are Thymeleaf HTML pages.
fragments.html contains reusable top navigation, alerts and footer.
th:text displays escaped text from a model expression.
th:each repeats an element for each item in a collection.
th:href and th:action build context-aware links/form destinations.
th:value and th:selected bind form values or choices.
Thymeleaf replaces these attributes when the server renders the page.

Bootstrap and CSS
Bootstrap 5.3.3 is linked from a CDN in the templates.
container/container-fluid create responsive content boundaries; row creates a grid row;
col-md-6 takes half the row width from the md breakpoint upward (and stacks at smaller widths unless
other column classes are used). btn styles buttons; form-control styles inputs; form-select styles selects;
table/alert/card classes provide standardized UI components.
class assigns one or more reusable CSS classes; id identifies one element and is useful for labels,
JavaScript targeting, or unique anchors. style.css contains the NEMCHI green/cream visual identity.

Form validation
HTML required, type=email, min, max, step and maxlength provide browser constraint checks.
The form-validation.js script selects forms with class needs-validation. On submit, it calls
field.checkValidity(), toggles is-invalid/is-valid, and prevents submission if any field fails.
novalidate disables the browser's default popup UI so the project can apply Bootstrap feedback styling.
This is client-side convenience only; a user can bypass it. The Java service must validate again.
ReservationService checks name, basic email presence/format, duration 1–90, date not in past,
vehicle existence and availability. VehiculeController checks required text and positive price/autonomy.

Request flow: user opens /rentals/add -> browser GET -> ReservationController.formulaire()
-> controller asks VehiculeService for available vehicles and puts them in Model -> returns "rental-form"
-> Thymeleaf renders HTML -> user submits POST /rentals/add -> ReservationController.ajouter()
-> ReservationService.creerReservation() validates rules, computes price, creates Client/Reservation,
marks vehicle unavailable -> controller flashes success/error and redirects to /rentals
-> ReservationController.liste() fetches reservations -> rentals.html renders updated state.

Architecture:
Browser
  | HTTP GET/POST
  v
Spring MVC Controller
  | calls service / adds data to Model
  v
@Service Business Service ----> Model objects / in-memory ArrayList
  |
  v
Controller returns template name + Model
  |
  v
Thymeleaf renders HTML -> Browser

Reservation sequence:
User -> Browser: GET /rentals/add
Browser -> ReservationController: request form
Controller -> VehiculeService: getVehiculesDisponibles()
Service --> Controller: list of vehicles
Controller --> Browser: rental-form HTML
User -> Browser: POST form data
Browser -> ReservationController: submit reservation
Controller -> ReservationService: creerReservation(...)
Service -> VehiculeService: find vehicle by ID
Service: validate, calculate total, create reservation, set available=false
Service --> Controller: success / exception
Controller --> Browser: redirect /rentals + flash message
Browser -> ReservationController: GET /rentals
Controller -> ReservationService: getToutesLesReservations()
Controller --> Browser: rentals HTML

Persistence warning: services use ArrayList fields, not a database. A restart creates new service instances and resets sample data.
No authentication or payment processing is implemented. Explain these as scope limitations, not hidden features.

Useful snippets:
- Spring app: SpringApplication.run(GreenmoveApplication.class, args);
- Controller route: @GetMapping("/dashboard")
- Model: model.addAttribute("totalVehicules", vehiculeService.compterTotal());
- Service: @Service public class ReservationService
- constructor injection: public ReservationController(ReservationService reservationService, ...)
- Thymeleaf loop: th:each="v : ${vehicules}"
- Thymeleaf display: th:text="${v.marque + ' ' + v.modele}"
- HTML constraints: type="number" min="1" max="90" required
- Browser validation: field.checkValidity()
- Vehicle price polymorphism: vehicule.calculerPrixLocation(dureeJours)
