# Student 5 - FSD-II Practical Exam

## Program 1 (E01): JDBC Connection and Database Verification

Folder: `Student5_P1`

Develop a Java console application that connects to a MySQL database using JDBC. Keep the database URL, username and password in a separate configuration class. Establish the connection, display a clear success/failure message, verify the connection by retrieving the database product name or executing SELECT 1, and close all resources safely. Handle connection errors without terminating unexpectedly.

Console app: open the folder in IntelliJ as a Maven project and run the class that has `main()`.

## Program 2 (H06): Database-Backed Student Registration Web Application

Folder: `Student5_P2`

Build a Maven-based Java web application that registers students through a JSP/HTML form and stores records in MySQL using Servlet and JDBC. Collect roll number, name, gender, course, semester, email and city. Use a separate database connection utility and PreparedStatement. Validate mandatory fields, email format and duplicate roll numbers. Use a course dropdown and RequestDispatcher to show a success dashboard or a failure page with a meaningful error and return link. Apply basic CSS and organize the application using model/DAO, servlet/controller and JSP/view layers.

Web app: open the folder in IntelliJ as a Maven project and deploy it to Tomcat 10/11 (e.g. SmartTomcat).

Database: MySQL `fsd2` (user `root`, password `root@123`, change in `DBConnection.java`). Create the tables with `src/main/resources/schema.sql` if present, otherwise the program creates them.
