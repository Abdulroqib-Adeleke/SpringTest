# MyApp — Spring Boot + Thymeleaf Web App

A clean, ready-to-run Spring Boot web application with Thymeleaf templating.

## 🚀 Getting Started

### Prerequisites
- Java 17+
- Maven 3.6+

### Run the App
```bash
mvn spring-boot:run
```

Then open your browser at: **http://localhost:8080**

### Build a JAR
```bash
mvn clean package
java -jar target/webapp-0.0.1-SNAPSHOT.jar
```

## 📁 Project Structure

```
src/
└── main/
    ├── java/com/example/webapp/
    │   ├── WebappApplication.java       # Main entry point
    │   ├── controller/
    │   │   └── HomeController.java      # Route handlers
    │   └── model/
    │       └── ContactForm.java         # Form model
    └── resources/
        ├── application.properties
        ├── templates/
        │   ├── layout.html              # Shared layout (nav/footer)
        │   ├── index.html               # Home page
        │   ├── about.html               # About page
        │   └── contact.html             # Contact form page
        └── static/
            ├── css/style.css
            └── js/app.js
```

## 🛠 Tech Stack
- **Spring Boot 3.2**
- **Thymeleaf**
- **Maven**
- **Java 17**

## ➕ Adding a New Page

1. Add a new route in `HomeController.java`
2. Create a new template in `src/main/resources/templates/`
3. Add a nav link in `layout.html`
