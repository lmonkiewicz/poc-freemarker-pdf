# Spring Boot Demo with FreeMarker

This is a simple demo project showcasing a Spring Boot application using FreeMarker as the template engine.

## Project Structure

The project follows a standard Maven layout:

-   `src/main/java`: Contains the main application source code.
    -   `com/freemarker/demo/DemoApplication.java`: The main Spring Boot application class.
-   `src/main/resources`: Contains application resources.
    -   `application.properties`: Configuration file for the application.
    -   `static/`: For static assets like CSS, JavaScript, and images.
    -   `templates/`: For FreeMarker templates.
-   `src/test/java`: Contains test source code.
-   `pom.xml`: The Maven project configuration file.

## Technologies Used

-   **Java 21**
-   **Spring Boot 3.5.6**
    -   `spring-boot-starter-web`: For building web applications.
    -   `spring-boot-starter-freemarker`: For FreeMarker templating support.
-   **Lombok**: To reduce boilerplate code.
-   **Maven**: For project build and dependency management.

## How to Run

1.  Clone the repository.
2.  Build the project using Maven:
    ```bash
    ./mvnw clean install
    ```
3.  Run the application:
    ```bash
    ./mvnw spring-boot:run
    ```

The application will be accessible at `http://localhost:8080`.
