Here’s a clean **README-style Markdown section** you can paste:

---

## 🚀 Run the Bean Graph Backend

### 📦 Build the project

```bash
mvn clean install
```

### ▶️ Run the Spring Boot application

```bash
mvn spring-boot:run
```

### 🌐 Open in browser

```
http://localhost:8080/graph/beans
```

---

## 🔌 Using This With Another Spring Boot Project

You have **two integration options**:

### Option 1 — Copy Packages (Quick Start)

Copy these packages into your target Spring Boot application:

```
collector/
model/
service/
controller/
```

Then start the target app normally.

---

### Option 2 — Build as a Starter Dependency (Recommended)

Package it as a reusable Spring Boot starter:

* Create a separate Maven module (e.g. `bean-graph-starter`)
* Move core logic into:

  * `autoconfigure`
  * `collector`
* Add `spring.factories` or `AutoConfiguration.imports`
* Publish to local/remote Maven repo

Then include in any project:

```xml
<dependency>
    <groupId>com.yourorg</groupId>
    <artifactId>bean-graph-starter</artifactId>
    <version>1.0.0</version>
</dependency>
```

---

## ⚙️ How It Works Internally

When the application starts, the module:

* Hooks into **Spring Bean lifecycle**
* Captures:

  * Bean creation order
  * Proxy chains (AOP, Security, Transactions)
  * Circular dependencies
  * Lazy vs eager initialization
* Builds a **runtime dependency graph**
* Exposes it via REST API:

```
GET /graph/beans
```

---

## 🧠 Result

You get a live visualization-ready structure of:

* Bean graph
* Proxy layers
* Startup sequence
* Dependency relationships


