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

## 4. Visual Identity & Design System (Apple IN E-Commerce Spec)

* **Design Source of Truth**:
  * Skill: `design-system-apple-in` (Apple India Store E-Commerce Design System)
  * Experience Character: Product-focused, clean, minimalist shopping experience with high-contrast typography, generous whitespace, and signature Apple pill components.
* **Color Palette Tokens**:
  * **Canvas / Background (`color-9`)**: `#F5F5F7` (Apple signature light grey canvas)
  * **Surface Cards (`color-10` / `color-8`)**: Pure White `#FFFFFF` and Neutral Surface `#E8E8ED`
  * **Text Primary (`color-1`)**: `#1D1D1F` (Deep Apple charcoal black)
  * **Text Secondary (`color-4`)**: `#6E6E73` (Apple muted grey for captions and subheadings)
  * **Primary Accent / CTA (`color-2`)**: `#0066CC` (Apple Blue)
  * **Warm Accents (`color-5` / `color-3`)**: `#FF791B` (Vibrant Orange for seat selection & alerts), `#B64400` (Deep Amber)
  * **Ice Accent (`color-7`)**: `#ADD8FF` (Surface tint & active chips)
  * **Hairline Border (`color-6`)**: `#D2D2D7` (Apple 1px subtle divider border)
* **Typography**:
  * **Font Stack**: `-apple-system, BlinkMacSystemFont, "SF Pro Display", "SF Pro Text", "Helvetica Neue", Helvetica, Arial, sans-serif`
  * **Weights**: 400 (Regular), 600 (Semibold), 700 (Bold)
  * **Scale**:
    * `text-sm`: `12px` (Labels, metadata, micro-copy)
    * `text-base`: `14px - 16px` (Body text)
    * `text-lg`: `17px` (Subheadings, bus numbers)
    * `text-xl`: `21px` / `text-2xl`: `28px` (Section titles, route names)
    * `text-3xl`: `44px` / `text-4xl`: `56px - 64px` (Hero main headlines)
* **Shapes & Geometry**:
  * **Pill Buttons (`radius-full`)**: `border-radius: 980px !important;` (Apple's signature smooth pill buttons)
  * **Product Cards (`radius-sm`)**: `border-radius: 28px !important;` (Smooth rounded product cards)
  * **Badges & Tags**: `border-radius: 980px !important;`
  * **Search & Filter Containers (`radius-md`)**: `border-radius: 28px` to `36px`
* **Elevation & Motion**:
  * **Shadow**: `rgba(0, 0, 0, 0.08) 2px 4px 16px 0px`
  * **Motion**: `all 0.3s cubic-bezier(0, 0, 0.5, 1)` with subtle `transform: scale(1.008)` on card hover.
* **Seat Map Status Colors**:
  * Available: `#E8E8ED` with `#0066CC` border (or `#10B981` Emerald)
  * Selected: `#0066CC` (Apple Blue) or `#FF791B` (Apple Orange) with white text
  * Booked: `#D2D2D7` with `#6E6E73` icon
  * Geometry: `border-radius: 12px;`

---

## 5. Development & Engineering Rules

1. **Complete Working Code**: Never leave placeholders, `// TODO`, or incomplete snippets.
2. **Explicit File Paths**: Always cite and link exact file paths (`file:///...`) for every modified or referenced file.
3. **Small & Logical Git Commits**: Commit changes in small, clean steps with descriptive commit messages.
4. **Actionable Verification**: After every step, provide exact testing instructions (how to run, what endpoint to visit, and expected output).
