[简体中文](README_zh.md) | English
# 📚 ZenRead: My Java Media Library Project

A small personal project built with **Java 17** to manage books and audiobooks 📖🎧.

I mainly used this project to practice combining **Object-Oriented Programming (OOP)** with some **Functional Programming (FP)** ideas (like Java Streams).

## 🌱 What I Learned & Practiced

* **Advanced OOP:** Used **private classes** (Java 17) for a strict `MediaItem` hierarchy, applied polymorphism, and enforced encapsulation with `private final` fields and strict constructor validation.
* **Stream API & Generics:** Replaced iterative loops with declarative `.stream()` pipelines for filtering, grouping, and aggregations. Wrote generic methods like `filterByType(Class<T>)`.
* **Defensive Programming:** Extensively used `Optional` to eliminate `NullPointerException` risks. Ensured data integrity by returning **immutable lists** (`.toList()`) and creating custom checked exceptions (`MediaNotFoundException`).
  
## ▶️ How to Run
Make sure you have Java 17 (or higher) installed.

Open the project in IntelliJ IDEA (or your preferred IDE).

Run Main.java to see the engine in action!

🧪 Testing

I also wrote unit tests using JUnit 5 to verify the core logic of the MediaLibrary (like ensuring duplicates are rejected properly). You can run them via the tests/ directory.

💻 Example Output
`Library size: 5 items
--- Top Rated ---
[Novel] Circe by Madeline Miller | Fantasy | ★ 4.9 | 393 pages`

## 🤔 Why I Built This
As a Year 1 CS student, I wanted to:
Practice writing clean, readable Java code outside of assignments.

Get more comfortable with the Streams API.

Understand how OOP principles and FP concepts can work together in a practical scenario.

## 🚀 Possible Improvements (if I continue this)
Add file saving/loading (e.g., JSON or a simple database).

Build a simple CLI (Command Line Interface) for user interaction.

Turn it into a backend service using Spring Boot in the future.

## 🗂️ Project Structure

```text
## Project Structure

📦 your-project-name
┣ 📂 src                    # Source files
┃ ┣ 📂 main                 # Main application code
┃ ┗ 📂 test                 # Unit tests and testing resources
┣ 📂 docs                   # Project documentation
┣ 📂 assets                 # Static assets (images, media, etc.)
┣ 📜 README.md              # Project overview and instructions
┣ 📜 README_zh.md           # Chinese version of the README
┣ 📜 requirements.txt       # Project dependencies (or pom.xml if using Java/Maven)
┗ 📜 .gitignore             # Git ignore rules
