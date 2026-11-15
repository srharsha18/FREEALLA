# PROJECT CONTEXT: FREEALLA

> **Note for AI Assistant**: Read this document at the start of every task to maintain consistency with project goals, persona, architecture, and design system.

---

## 1. Project Overview & Persona

* **Project Name**: **FREEALLA** (ಫ್ರೀ ಅಲ್ಲ / Free Alla)
* **Description**: A Karnataka-themed bus reservation website built as a Java Object-Oriented Programming (OOPS) mini-project for college evaluation.
* **Builder Persona**: A second-year Computer Science & Engineering (CSE) student who knows basic Python and is new to Java/Spring Boot.
* **Instructional Requirement**: Every class and significant method must contain clear, beginner-friendly comments and brief explanations explaining the *why* and *how* in simple terms.

---

## 2. Brand Concept & Humor

* **Concept**: A lighthearted parody "free scheme" brand where tickets are **strictly paid** (playing on the name *Free Alla* = *"It's NOT Free!"*).
* **Primary Tagline**: *"Free ride bekandre bere kade hogi guru!"* (If you want a free ride, go somewhere else, boss!)
* **Secondary Tagline**: *"Illi seat booking ide, payment compulsory ide!"* (Here seat booking is there, payment is compulsory!)
* **Humour Tone**: Friendly Kannada-English ("Kanglish") banter with relatable local travel context.
* **Important Safety Rule**: Never imply that real government schemes charge users. The footer must explicitly state that **FREEALLA** is a fictional educational parody project.

---

## 3. Technology Stack & Architecture

* **Backend**:
  * Language: Java 17
  * Framework: Spring Boot 3, Spring MVC, Spring Data JPA
  * Database: MySQL 8 (with dual H2 in-memory mode support for zero-setup demo)
  * Build Tool: Maven
  * Security: Spring Security + JWT (BCrypt password encoding)
  * Target Package: `com.freealla` (migrating from `com.busora`)
* **Frontend**:
  * HTML5 + Tailwind CSS + Vanilla JavaScript (served directly from `src/main/resources/static`)
  * REST API integration via standard `fetch()`
  * Chart.js for interactive analytics in the Admin Dashboard
* **Architecture Pattern**:
  * Layered Architecture: **Controller ➔ Service ➔ Repository**
  * **Business Logic Rule**: Strict separation of concerns — business logic resides *exclusively* in Services.
  * **Payloads**: Use Data Transfer Objects (DTOs) for all API request and response payloads.
  * **Payments**: Simulated real-world workflows (UPI QR, Mock Gateway) — strictly no real transactions.

---

## 4. Visual Identity & Design System

* **Design Source of Truth**:
  * Stitch Preview: [Stitch Preview 11283896874486101481](https://stitch.google.com/preview/11283896874486101481?node-id=4021ef69d9e4400ca285b94782ab542c)
  * Local Design Assets: `/design/DESIGN.md`, `/design/code.html`, and `/design/screen.png`
* **Color Palette**:
  * **Canvas / Background**: Ivory `#FAFAF7`
  * **Primary Brand**: Royal Burgundy `#8B1E2D`
  * **Accent Color**: Champagne Gold `#C5A059`
  * **Deep Contrast / Obsidian**: `#0A0A0A`
  * **Hairline Borders**: `#E5E0D8`
* **Typography**:
  * **Headings**: `'Playfair Display', serif`
  * **Body Text**: `'Raleway', sans-serif`
  * **Labels & Badges**: Uppercase with wide letter-spacing (`tracking-wider` / `letter-spacing: 0.05em;`)
* **Design Philosophy & Geometry**:
  * **0px border-radius everywhere** — sharp, architectural, luxury editorial aesthetic (no rounded pills or bubbly cards).
  * Hairline luxury borders (`1px solid #E5E0D8`).
  * Support for both **Light Mode** and **Dark Mode**.
* **Seat Map Status Colors**:
  * Available: Green (`#10B981` / Emerald)
  * Selected: Orange / Coral (`#F97316` / `#FF5A5F`)
  * Booked: Clean Slate Grey (`#94A3B8` / `#6B7280`)

---

## 5. Development & Engineering Rules

1. **Complete Working Code**: Never leave placeholders, `// TODO`, or incomplete snippets.
2. **Explicit File Paths**: Always cite and link exact file paths (`file:///...`) for every modified or referenced file.
3. **Small & Logical Git Commits**: Commit changes in small, clean steps with descriptive commit messages.
4. **Actionable Verification**: After every step, provide exact testing instructions (how to run, what endpoint to visit, and expected output).
