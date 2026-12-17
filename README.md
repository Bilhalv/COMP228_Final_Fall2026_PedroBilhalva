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

## Database setup (MySQL Workbench / MySQL)
1. Start MySQL service.
2. Open MySQL Workbench and connect to your local MySQL instance.
3. Run the SQL script: `database/create_tables.sql`
   - This creates `vehicle_service_db` and the 3 tables.
4. Create/use a local MySQL user that has access to `vehicle_service_db`.

### Example local user setup (run in MySQL shell / Workbench)
```sql
CREATE USER IF NOT EXISTS 'vehicle_app'@'localhost' IDENTIFIED BY 'change_this_password';
GRANT ALL PRIVILEGES ON vehicle_service_db.* TO 'vehicle_app'@'localhost';
FLUSH PRIVILEGES;
```

> Do not commit real database credentials to Git.

## Configure database credentials (do not commit secrets)
`Database.java` reads credentials in this order:
1. `db.properties` in the project root (local file, **gitignored**)
2. Environment variables: `DB_URL`, `DB_USER`, `DB_PASSWORD`

Create your local `db.properties` by copying the example:
```bash
cp db.properties.example db.properties
```
Then edit `db.properties` with your local MySQL user/password. The `db.properties` file is ignored by Git; do not commit real credentials.

## Run in IntelliJ IDEA (manual JavaFX setup)
1. Open the project folder `Final_Fall2026_PedroBilhalva` in IntelliJ IDEA.
2. Go to **File -> Project Structure -> Project** and set:
   - SDK: JDK 25
   - Language level: 25
3. Go to **File -> Project Structure -> Libraries** and add:
   - JavaFX 25 SDK `lib` folder
   - MySQL Connector/J `.jar`
4. Go to **Run -> Edit Configurations** for `MainApp`:
   - Main class: `MainApp`
   - VM options:
     ```text
     --module-path "/path/to/javafx-sdk-25/lib" --add-modules javafx.controls,javafx.fxml
     ```
   - Replace `/path/to/javafx-sdk-25/lib` with your actual local JavaFX SDK path.
5. Run `MainApp`.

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
