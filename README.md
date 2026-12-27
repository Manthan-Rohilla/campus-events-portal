================================================================================
                        CAMPUS EVENTS PORTAL
                 Advanced Java Programming - Project Report
================================================================================

Submitted By : Manthan Rohilla
ERP ID       : 0251BTCS085
Course       : Advanced Java Programming

--------------------------------------------------------------------------------
1. PROJECT OVERVIEW
--------------------------------------------------------------------------------
The Campus Events Portal is a web-based Java application designed to manage
college event listings, student registrations, and seat availability in real
time. It provides a clean browser-based interface backed by a relational SQL
database, thread-safe booking logic, TCP socket health monitoring, and CSV
report generation.

--------------------------------------------------------------------------------
2. KEY FEATURES & CONCEPTS IMPLEMENTED
--------------------------------------------------------------------------------
1) Web Interface & Session Management (Servlets & JSP)
   - Implemented using Jakarta Servlet (EventServlet.java) and JSP with JSTL
     (index.jsp).
   - Handles HTTP GET/POST requests, RequestDispatcher forwarding, HttpSession
     for active student login, and Cookies to remember the last signed-in user.

2) Database Connectivity (JDBC)
   - Uses an embedded H2 SQL database via JDBC (EventDAO.java).
   - Demonstrates DriverManager, Connection, Statement (table creation & seed
     data), and PreparedStatement (parameterized SELECT, INSERT, UPDATE).

3) Multithreading & Synchronization
   - BookingService.java uses synchronized methods to prevent race conditions
     and overbooking when multiple users book seats simultaneously.
   - Includes a "Group Book (3)" feature that spawns 3 concurrent worker
     threads to demonstrate thread-safe execution live in the UI.

4) Networking & File I/O
   - SimpleNetAndFile.java runs a background TCP ServerSocket on port 9096 and
     uses a Socket client to verify service availability.
   - Supports one-click CSV export using BufferedWriter and java.nio.file.Files.

5) Object-Oriented Design
   - Encapsulated Event model class (Event.java) with private fields and
     accessor methods.

--------------------------------------------------------------------------------
3. PROJECT DIRECTORY STRUCTURE
--------------------------------------------------------------------------------
EasyCampusEvents/
|-- pom.xml                                  (Maven configuration & dependencies)
|-- README.txt                               (Project documentation)
|-- Campus_Events_Portal_Presentation.pptx   (Project presentation slides)
|-- src/main/java/com/easycampus/
|   |-- Main.java                            (Embedded Apache Tomcat 10.1 runner)
|   |-- model/Event.java                     (Event entity class)
|   |-- db/EventDAO.java                     (JDBC database operations)
|   |-- service/BookingService.java          (Thread-safe booking service)
|   |-- network/SimpleNetAndFile.java        (TCP Socket & CSV File I/O)
|   |-- servlet/EventServlet.java            (Main HTTP Servlet controller)
|-- src/main/webapp/
    |-- WEB-INF/web.xml                      (Web deployment descriptor)
    |-- index.jsp                            (User Interface)

--------------------------------------------------------------------------------
4. HOW TO RUN THE PROJECT
--------------------------------------------------------------------------------
Prerequisites: Java 17+ and Apache Maven installed.

Step 1: Open a terminal inside the EasyCampusEvents folder.
Step 2: Run the following command:
        mvn compile exec:java
Step 3: Open a web browser and visit:
        http://localhost:8080/events

================================================================================
