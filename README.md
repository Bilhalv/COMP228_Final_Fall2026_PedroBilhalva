# Vehicle Service Booking System

Final practical exam project (JavaFX + JDBC + MySQL), implemented as a non-Maven, non-Gradle IntelliJ IDEA project.

## Project details
- Project name: `Final_Fall2026_PedroBilhalva`
- UI: JavaFX (BorderPane + GridPane + TableView)
- Database: MySQL (`vehicle_service_db`) with 3 tables (`customer`, `vehicle`, `service_booking`)
- JDBC: `PreparedStatement` + try-with-resources
- Multithreading: `Runnable` tasks executed with `Thread.start()` and UI updates via `Platform.runLater()`

## Requirements / tools
- JDK 25 (project configured for Java 25)
- JavaFX SDK 25 (manual)
- MySQL Server + MySQL Workbench
- MySQL Connector/J JAR

## How to use the app
1. Fill in customer, vehicle, service, and appointment fields.
2. Click **Book Service** to validate and save the booking in the database (background thread).
3. Click **View Bookings** to load and display bookings from the database (background thread).
4. Status messages are shown in the label at the bottom.

## Notes (for demo)
- The TableView displays a Java model (`BookingRecord`) built from a SQL `JOIN` across the 3 tables.
- Insert/save runs in `SaveBookingTask` (implements `Runnable`) on a background `Thread`.
- View/load runs in `LoadBookingsTask` (implements `Runnable`) on a background `Thread`.
- UI updates from background threads are done with `Platform.runLater(...)`.
- SQL uses `PreparedStatement` only (no SQL string concatenation with user input).
- JDBC resources use try-with-resources.
