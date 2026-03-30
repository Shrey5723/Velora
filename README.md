# 🚗 Ride Sharing System — Web & Java Console v3.0

This project has been upgraded to a **Spring Boot** application featuring a modern, light-themed premium web dashboard, while still completely preserving its original, zero-dependency raw Java console heritage as a fallback.

This application demonstrates core and advanced Java OOP concepts, REST API design, Maven package management, and vanilla HTML/JS frontend integration.

---

## 📁 Project Structure

```text
RideSharingSystem/
│
├── pom.xml                                      ← Maven dependencies & build config
├── src/main/java/com/ridesystem/
│   │
│   ├── RideSharingApp.java                      ← Spring Boot Entry Point
│   ├── controller/
│   │   └── RideController.java                  ← REST API Endpoints
│   │
│   ├── Main.java                                ← Legacy Terminal Entry Point
│   │
│   ├── interfaces/                              ← Java Interfaces (Billable, Notifiable)
│   ├── exceptions/                              ← Custom Exception Hierarchy
│   ├── model/                                   ← Domain (Person, Driver, PremiumRider)
│   ├── fare/                                    ← Strategy Pattern (Premium vs Standard)
│   ├── service/                                 ← Core Logic (RideSystem core state)
│   ├── thread/                                  ← Multithreading (Daemon heartbeat)
│   └── util/                                    ← File I/O Logging
│
├── src/main/resources/static/                   ← Premium Web Dashboard UI
│   ├── index.html
│   ├── css/styles.css
│   └── js/app.js
│
├── compile_and_run.sh                           ← Script to compile/run legacy Main.java
└── README.md
```

---

## 🌐 1. Running the Web Application (Spring Boot)

This is the primary way to interact with the new v3.0 architecture. 

### Requirements
- Java 17+ 
- Apache Maven

### Steps
1. Navigate to the project root:
   ```bash
   cd RideSharingSystem
   ```
2. Start the Spring application using Maven:
   ```bash
   mvn spring-boot:run
   ```
3. Open your browser and navigate to the premium dashboard at:
   **[http://localhost:8080](http://localhost:8080)**

The dashboard automatically polls the REST endpoints built into `RideController.java` to fetch active drivers, riders, and booking statuses in real time.

---

## 💻 2. Running the Terminal Fallback (Legacy)

The original Java pure-OOP console application entirely bypasses Spring Boot. The backend core (`RideSystem.java`) was carefully designed to be instantiated independent of the Spring Context framework so the terminal mode functions identically to v2.0.

### Steps
1. Navigate to the project root.
2. Grant execute permission (first time only):
   ```bash
   chmod +x compile_and_run.sh
   ```
3. Execute the build and run script:
   ```bash
   ./compile_and_run.sh
   ```

*(This compiles using `javac` into the `out/` folder and natively executes `Main.java`)*

---

## 🎓 Concepts Demonstrated

| Concept | Where |
|---|---|
| **REST APIs** | `RideController` endpoints (`POST /api/ride/book`, etc) |
| **Spring Core** | `@SpringBootApplication`, `@RestController`, `@Bean` injection |
| **Frontend Integration** | Vanilla JS `fetch()` polling and asynchronous DOM updates |
| **OOP Inheritance** | `Person → Driver`, `Person → Rider → PremiumRider` |
| **Polymorphism** | `Billable` interface allowing Dynamic Method Dispatch of fares at runtime |
| **Multithreading** | `RideTracker` daemon thread via `Runnable` + `AtomicInteger` |
| **File Handling** | `RideLogger` — `FileWriter`, `BufferedWriter` |
| **Custom Exceptions** | 7 exception classes extending a base `RideException` |

---

## 📋 API Reference

The web dashboard securely connects to these internal endpoints:

- `GET /api/system/data` — Returns active counts, drivers, and riders lists.
- `POST /api/register/driver` — Registers a new driver.
- `POST /api/register/rider` — Registers a new rider (Premium toggle available).
- `POST /api/ride/book` — Standard or Premium vehicle dynamic dispatch.
- `POST /api/ride/complete` — Ends a ride, credits cashback (if premium), and persists to disk.
