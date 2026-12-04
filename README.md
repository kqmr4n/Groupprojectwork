# Costway — AI Tourism & Budget Planner

A clean, beginner-friendly AI-powered tourism web application built with **Java Spring Boot, Thymeleaf, HTML, and CSS**.

---

## Clean Top-Level Team Folders

When you open the project, every team member's code is in their own top-level folder (no deep nested `src/main/java/com/...` folders):

```
ai-tourism-planner/
├── kamran/
│   ├── AiTourismApplication.java
│   ├── TravelController.java
│   ├── TravelPlan.java
│   └── TravelRequest.java
├── deniz/
│   ├── CurrencyService.java
│   ├── DestinationDataRepository.java
│   ├── RecommendationItem.java
│   └── TravelRecommendationService.java
├── nihad/
│   ├── templates/
│   │   ├── index.html
│   │   └── result.html
│   └── static/
│       └── style.css
├── application.properties
├── pom.xml
├── start-website.bat
└── README.md
```

---

## How to Run
Double-click `start-website.bat` or run `mvn spring-boot:run`, then open `http://localhost:8080`.
