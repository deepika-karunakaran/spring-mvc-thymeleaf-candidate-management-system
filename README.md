# Spring MVC with Thymeleaf - Candidate Management System

A simple web application built with Spring MVC and Thymeleaf to demonstrate form handling, session management, and the MVC architecture pattern without using a database.

## Project Overview

This application allows users to add candidate information along with their marks in 5 subjects, calculates the total and percentage, and displays the results using Thymeleaf as the template engine.

## Technologies Used

- **Spring Boot** - Framework for building the application
- **Spring MVC** - Web framework for handling HTTP requests
- **Thymeleaf** - Modern server-side Java template engine for web applications
- **Jakarta Servlet API** - For session management
- **CSS** - For styling the user interface

---

## Why Thymeleaf?

### Advantages over JSP

1. **Natural Templates**: HTML files can be opened directly in browsers without running the server
2. **Better IDE Support**: Full HTML5 support with autocomplete
3. **No Servlet Container Required**: Works with any Java environment
4. **Modern Syntax**: Clean and readable template expressions
5. **Spring Integration**: Seamless integration with Spring MVC and Spring Security
6. **Testability**: Can be tested without a web container

### JSP vs Thymeleaf

| Feature | JSP | Thymeleaf |
|---------|-----|-----------|
| File Extension | .jsp | .html |
| Location | /WEB-INF/views/ | /resources/templates/ |
| Syntax | `${candidate.cid}` | `th:text="${candidate.cid}"` |
| Preview | Needs server | Works in browser |
| HTML Valid | No | Yes |

---

## Spring MVC Architecture with Thymeleaf

```
User Request → DispatcherServlet → Controller → Service/Logic → Model → Thymeleaf Template → Response
```

1. **DispatcherServlet**: Front controller that receives all requests
2. **Controller**: Handles the request and processes business logic
3. **Model**: Holds the data to be displayed
4. **Thymeleaf Template**: Renders the final HTML response
5. **ThymeleafViewResolver**: Resolves the logical view name to actual HTML template

---

## Project Structure

### Old Structure (JSP)
```
src/main/webapp/
├── WEB-INF/
│   └── views/
│       ├── index.jsp
│       ├── addCandidate.jsp
│       └── candidateResult.jsp
└── css/
    └── style.css
```

### New Structure (Thymeleaf)
```
src/main/resources/
├── templates/
│   ├── index.html
│   ├── addCandidate.html
│   └── candidateResult.html
└── static/
    └── css/
        └── style.css
```

**Key Changes**:
- Templates moved from `webapp/WEB-INF/views/` to `resources/templates/`
- File extension changed from `.jsp` to `.html`
- Static resources (CSS, JS, images) moved to `resources/static/`

---

## Annotations Explained

### 1. `@Controller`

```java
@Controller
public class HomeController {
    // controller methods
}
```

**Purpose**: Marks a class as a Spring MVC controller that handles web requests.

**How it works**: 
- Spring automatically detects classes annotated with `@Controller` during component scanning
- Converts the class into a bean managed by Spring's IoC container
- Enables the class to handle HTTP requests and return views
- Works identically with both JSP and Thymeleaf

---

### 2. `@RequestMapping`

```java
@RequestMapping("/")
public String home() {
    return "index";
}
```

**Purpose**: Maps HTTP requests to specific handler methods.

**How it works**:
- Can be used at class level (to map base URL) or method level
- Supports different HTTP methods (GET, POST, PUT, DELETE)
- The value "/" means this method handles requests to the root URL
- Returns a view name ("index" → resolves to index.html with Thymeleaf)

**Attributes**:
- `value` or `path`: URL pattern
- `method`: HTTP method (GET, POST, etc.)
- `params`: Required request parameters
- `headers`: Required headers

---

### 3. `@GetMapping`

```java
@GetMapping("/addCandidate")
public String showAddCandidateForm() {
    return "addCandidate";
}
```

**Purpose**: Shortcut for `@RequestMapping(method = RequestMethod.GET)`

**How it works**:
- Handles HTTP GET requests specifically
- Used when you want to display a page or retrieve data
- More readable and concise than `@RequestMapping`
- In our app: Shows the form to add candidate details

**When to use**: Fetching/displaying data, showing forms, safe operations

---

### 4. `@PostMapping`

```java
@PostMapping("/addCandidate")
public String addCandidate(@RequestParam("cid") int cid, ...) {
    // process form data
    return "candidateResult";
}
```

**Purpose**: Shortcut for `@RequestMapping(method = RequestMethod.POST)`

**How it works**:
- Handles HTTP POST requests specifically
- Used when submitting forms or modifying data
- More secure for sensitive data (not visible in URL)
- In our app: Processes the submitted candidate form

**When to use**: Form submissions, creating/updating data, non-idempotent operations

---

### 5. `@RequestParam`

```java
public String addCandidate(@RequestParam("cid") int cid,
                          @RequestParam("cname") String cname,
                          @RequestParam("mark1") int mark1) {
    // use parameters
}
```

**Purpose**: Binds HTTP request parameters to method arguments.

**How it works**:
- Extracts data from query strings (GET) or form data (POST)
- Automatically converts String values to the specified type (int, String, etc.)
- The name in quotes must match the form input name

**Example with Thymeleaf**:
```html
<input type="text" name="cid" th:field="*{cid}">
```
Maps to:
```java
@RequestParam("cid") int cid
```

**Attributes**:
- `value` or `name`: Parameter name
- `required`: Whether parameter is mandatory (default: true)
- `defaultValue`: Default value if parameter is missing

**Example with optional parameters**:
```java
@RequestParam(value = "page", defaultValue = "1") int page
```

---

### 6. `@ModelAttribute`

```java
@ModelAttribute("course")
public String course() {
    return "Java";
}
```

**Purpose**: Adds attributes to the model that are available to all views.

**How it works**:
- Method-level: Automatically called before any request handler
- Adds data to the Model that can be accessed in Thymeleaf templates
- Available across all views rendered by this controller
- In our app: Adds "course" attribute with value "Java" to all views

**Usage in Thymeleaf**:
```html
<h2 th:text="'Welcome to ' + ${course} + ' Course'"></h2>
```

**Can also be used at parameter level**:
```java
public String processForm(@ModelAttribute Candidate candidate) {
    // Automatically binds form data to Candidate object
}
```

---

## Model Object Explained

### What is Model?

```java
public String addCandidate(..., Model model) {
    model.addAttribute("candidate", candidate);
    model.addAttribute("total", total);
    return "candidateResult";
}
```

**Purpose**: Container for data that needs to be passed from Controller to View.

**How it works**:
- Spring automatically injects Model object into handler methods
- Use `addAttribute(key, value)` to add data
- Data is accessible in Thymeleaf using expressions: `${key}`

**Example**:
```java
model.addAttribute("total", 450);
```
Accessible in Thymeleaf as:
```html
<p th:text="'Total Marks: ' + ${total}"></p>
```

---

## Session Management

### HttpSession

```java
public String addCandidate(..., HttpSession session) {
    session.setAttribute("candidate", candidate);
}
```

**Purpose**: Stores data that persists across multiple requests for the same user.

**How it works**:
- Spring automatically injects HttpSession object
- Data stored in session remains available until session expires or is invalidated
- Different from Model (which is request-scoped)

**Difference between Model and Session**:
- **Model**: Data available only for current request
- **Session**: Data available across multiple requests until session ends

**Accessing Session Data in Thymeleaf**:
```html
<p th:text="${session.candidate.cname}"></p>
```

---

## Thymeleaf Syntax Guide

### Basic Expressions

#### 1. Variable Expressions `${...}`

Used to access model attributes or session data.

```html
<!-- Simple variable -->
<h2 th:text="${course}">Course Name</h2>

<!-- Object property -->
<p th:text="${candidate.cname}">Candidate Name</p>

<!-- Concatenation -->
<h2 th:text="'Welcome to ' + ${course} + ' Course'">Welcome</h2>
```

#### 2. Selection Expressions `*{...}`

Used with `th:object` for form binding.

```html
<form th:object="${candidate}">
    <input type="text" th:field="*{cid}">
    <input type="text" th:field="*{cname}">
</form>
```

#### 3. Link URL Expressions `@{...}`

Used for creating URLs.

```html
<!-- Simple link -->
<a th:href="@{/}">Home</a>

<!-- Link with context path -->
<a th:href="@{/addCandidate}">Add Candidate</a>

<!-- CSS link -->
<link rel="stylesheet" th:href="@{/css/style.css}">
```

---

## Thymeleaf Attributes

### Common Attributes

#### `th:text`
Sets the text content of an element.

```html
<p th:text="${total}">0</p>
<!-- Replaces '0' with actual value of total -->
```

#### `th:href`
Sets the href attribute for links.

```html
<a th:href="@{/addCandidate}">Add Candidate</a>
```

#### `th:action`
Sets the form action URL.

```html
<form th:action="@{/addCandidate}" method="post">
```

#### `th:field`
Binds input fields to object properties (for forms).

```html
<input type="text" th:field="*{cid}">
<!-- Generates: name="cid" id="cid" value="${candidate.cid}" -->
```

#### `th:object`
Defines the object for form binding.

```html
<form th:object="${candidate}" method="post">
    <input type="text" th:field="*{cname}">
</form>
```

#### `th:if` and `th:unless`
Conditional rendering.

```html
<div th:if="${total > 250}">
    <p>Passed!</p>
</div>

<div th:unless="${total > 250}">
    <p>Failed!</p>
</div>
```

#### `th:each`
Iteration over collections.

```html
<div th:each="mark : ${marks}">
    <p th:text="${mark}">0</p>
</div>
```

---

## Code Conversion Examples

### 1. index.html

**JSP Version**:
```jsp
<%@ page language="java" %>
<html>
<body>
<h2>Welcome to Deepi's Course</h2>
<a href="addCandidate">Add Candidate</a>
</body>
</html>
```

**Thymeleaf Version**:
```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <title>Home</title>
    <link rel="stylesheet" th:href="@{/css/style.css}">
</head>
<body>
<h2>Welcome to Deepi's Course</h2>
<div class="button-container">
    <a th:href="@{/addCandidate}" class="link-button">Add Candidate</a>
</div>
</body>
</html>
```

**Key Changes**:
- Added `xmlns:th="http://www.thymeleaf.org"` namespace
- Used `th:href="@{/addCandidate}"` instead of `href="addCandidate"`
- Added `th:href="@{/css/style.css}"` for CSS linking
- Proper DOCTYPE and HTML5 structure

---

### 2. addCandidate.html

**JSP Version**:
```jsp
<form action="addCandidate" method="post">
  Candidate ID: <input type="text" name="cid"><br>
  Candidate Name: <input type="text" name="cname"><br>
</form>
```

**Thymeleaf Version**:
```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <title>Add Candidate</title>
    <link rel="stylesheet" th:href="@{/css/style.css}">
</head>
<body>
<h2>Add Candidate</h2>
<form th:action="@{/addCandidate}" method="post">
  <label>Candidate ID:</label>
  <input type="text" name="cid" required><br>
  
  <label>Candidate Name:</label>
  <input type="text" name="cname" required><br>
  
  <h3 style="color: #795548; margin-top: 20px;">Enter 5 Subject Marks</h3>
  
  <label>Mark 1:</label>
  <input type="text" name="mark1" required><br>
  
  <label>Mark 2:</label>
  <input type="text" name="mark2" required><br>
  
  <label>Mark 3:</label>
  <input type="text" name="mark3" required><br>
  
  <label>Mark 4:</label>
  <input type="text" name="mark4" required><br>
  
  <label>Mark 5:</label>
  <input type="text" name="mark5" required><br>
  
  <input type="submit" value="Submit">
</form>
<br>
<a th:href="@{/}" class="link-button">Back to Home</a>
</body>
</html>
```

**Key Changes**:
- Used `th:action="@{/addCandidate}"` instead of `action="addCandidate"`
- Used `th:href="@{/}"` for links
- Added Thymeleaf namespace

---

### 3. candidateResult.html

**JSP Version**:
```jsp
<h2>Welcome to ${course} course</h2>
<h3>Candidate Details: ${candidate}</h3>
<p>ID: ${candidate.cid}</p>
<p>Name: ${candidate.cname}</p>
<p>Total: ${total}</p>
```

**Thymeleaf Version**:
```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <title>Candidate Result</title>
    <link rel="stylesheet" th:href="@{/css/style.css}">
</head>
<body>
<h2 th:text="'Welcome to ' + ${course} + ' Course'">Welcome to Course</h2>
<div class="result-container">
    <h3>Candidate Details</h3>
    <p><strong>ID:</strong> <span th:text="${candidate.cid}">0</span></p>
    <p><strong>Name:</strong> <span th:text="${candidate.cname}">Name</span></p>
    <p><strong>Mark 1:</strong> <span th:text="${candidate.mark1}">0</span></p>
    <p><strong>Mark 2:</strong> <span th:text="${candidate.mark2}">0</span></p>
    <p><strong>Mark 3:</strong> <span th:text="${candidate.mark3}">0</span></p>
    <p><strong>Mark 4:</strong> <span th:text="${candidate.mark4}">0</span></p>
    <p><strong>Mark 5:</strong> <span th:text="${candidate.mark5}">0</span></p>
    <hr>
    <p><strong>Total:</strong> <span th:text="${total}">0</span></p>
    <p><strong>Percentage:</strong> <span th:text="${percentage} + '%'">0%</span></p>
</div>
<br>
<a th:href="@{/}" class="link-button">Back to Home</a>
</body>
</html>
```

**Key Changes**:
- Used `th:text="${candidate.cid}"` instead of `${candidate.cid}`
- Added placeholder text for preview (e.g., "Name", "0")
- Used `th:href="@{/}"` for navigation links
- Proper HTML5 structure with DOCTYPE

---

## Controller Code (No Changes Required!)

The controller remains **exactly the same** whether using JSP or Thymeleaf:

```java
@Controller
public class HomeController {

    @RequestMapping("/")
    public String home() {
        return "index"; // Resolves to index.html
    }

    @GetMapping("/addCandidate")
    public String showAddCandidateForm() {
        return "addCandidate"; // Resolves to addCandidate.html
    }

    @PostMapping("/addCandidate")
    public String addCandidate(@RequestParam("cid") int cid,
            @RequestParam("cname") String cname,
            @RequestParam("mark1") int mark1,
            @RequestParam("mark2") int mark2,
            @RequestParam("mark3") int mark3,
            @RequestParam("mark4") int mark4,
            @RequestParam("mark5") int mark5,
            Model model, HttpSession session) {

        Candidate candidate = new Candidate();
        candidate.setCid(cid);
        candidate.setCname(cname);
        candidate.setMark1(mark1);
        candidate.setMark2(mark2);
        candidate.setMark3(mark3);
        candidate.setMark4(mark4);
        candidate.setMark5(mark5);

        int total = mark1 + mark2 + mark3 + mark4 + mark5;
        double percentage = total / 5.0;

        model.addAttribute("candidate", candidate);
        model.addAttribute("total", total);
        model.addAttribute("percentage", percentage);
        session.setAttribute("candidate", candidate);

        return "candidateResult"; // Resolves to candidateResult.html
    }

    @ModelAttribute("course")
    public String course() {
        return "Java";
    }
}
```

**Why No Changes?**
- Spring's ViewResolver automatically detects Thymeleaf
- View names resolve to `.html` files in `templates/` folder
- Model and Session work identically with both JSP and Thymeleaf

---

## View Resolution with Thymeleaf

### Auto-Configuration

Spring Boot automatically configures Thymeleaf when the dependency is present. No manual configuration needed!

### Default Settings

```properties
# Default Thymeleaf Configuration (Auto-configured)
spring.thymeleaf.prefix=classpath:/templates/
spring.thymeleaf.suffix=.html
spring.thymeleaf.cache=false  # Set to true in production
spring.thymeleaf.encoding=UTF-8
spring.thymeleaf.mode=HTML
```

### Resolution Process

```
Controller returns "index" 
→ ThymeleafViewResolver adds prefix and suffix
→ classpath:/templates/index.html
```

---

## Dependencies Required (pom.xml)

### JSP Dependencies (OLD)
```xml
<dependency>
    <groupId>org.apache.tomcat.embed</groupId>
    <artifactId>tomcat-embed-jasper</artifactId>
</dependency>
<dependency>
    <groupId>jakarta.servlet.jsp.jstl</groupId>
    <artifactId>jakarta.servlet.jsp.jstl-api</artifactId>
</dependency>
```

### Thymeleaf Dependencies (NEW)
```xml
<dependencies>
    <!-- Spring Boot Starter Web -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>
    
    <!-- Spring Boot Starter Thymeleaf -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-thymeleaf</artifactId>
    </dependency>
</dependencies>
```

**That's it!** Just one dependency for Thymeleaf instead of two for JSP.

---

## Migration Checklist

### Steps to Convert from JSP to Thymeleaf

- [x] **Step 1**: Add Thymeleaf dependency to pom.xml
- [x] **Step 2**: Remove JSP dependencies (jasper, jstl)
- [x] **Step 3**: Create `src/main/resources/templates/` folder
- [x] **Step 4**: Move JSP files from `webapp/WEB-INF/views/` to `resources/templates/`
- [x] **Step 5**: Rename `.jsp` files to `.html`
- [x] **Step 6**: Add Thymeleaf namespace: `xmlns:th="http://www.thymeleaf.org"`
- [x] **Step 7**: Replace `${...}` with `th:text="${...}"`
- [x] **Step 8**: Replace `href=""` with `th:href="@{...}"`
- [x] **Step 9**: Replace `action=""` with `th:action="@{...}"`
- [x] **Step 10**: Move static resources to `resources/static/`
- [x] **Step 11**: Update CSS links to use `th:href="@{/css/style.css}"`
- [x] **Step 12**: Test application!

---

## Running the Application

1. **Clone the repository**
```bash
git clone <repository-url>
cd candidate-management
```

2. **Run the application**
```bash
./mvnw spring-boot:run
```

3. **Access the application**
```
http://localhost:8080/
```

4. **Preview templates** (Thymeleaf advantage!)
```
Open HTML files directly in browser to see layout
```

---

## Learning Outcomes

By migrating from JSP to Thymeleaf, you learn:

1. ✅ Why Thymeleaf is preferred over JSP in modern Spring applications
2. ✅ How to use Thymeleaf syntax and expressions
3. ✅ Difference between `${}`, `*{}`, and `@{}` expressions
4. ✅ How to work with natural templates
5. ✅ Form binding with Thymeleaf
6. ✅ How Spring Boot auto-configures Thymeleaf
7. ✅ Migration strategies from JSP to Thymeleaf
8. ✅ Best practices for template organization

---

## Author

Deepi's Course - Spring MVC with Thymeleaf Tutorial
