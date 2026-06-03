# Employee Management System

A desktop-based Employee Management System built with **Java Swing**. Allows managing part-time, present, and ex-employees through a simple GUI.

---

## Features

- Secure login screen
- View employee details by category:
  - Part-Time Employees
  - Present Employees
  - Ex-Employees
- Update information for all employee types
- Clean GUI built with Java Swing (no database required)

---

## Requirements

- Java JDK 11 or higher (tested on JDK 21)
- IntelliJ IDEA Community Edition (recommended)

---

## How to Run

### Option 1 — IntelliJ IDEA (Recommended)

1. Clone the repository:
   ```
   git clone https://github.com/rsf-rawnak/Employee-Management-System.git
   ```

2. Open IntelliJ IDEA → **File → Open** → select the project folder

3. Go to **File → Project Structure → Project**
   - Set SDK to Java 21 (or your installed version)
   - Set Language Level to match

4. Open `TestEmployee.java` and hit the green **Run** button (or `Shift + F10`)

5. Login with:
   - **Username:** `aaaa`
   - **Password:** `1111`

---

### Option 2 — Command Line

1. Navigate to the project folder:
   ```
   cd Employee-Management-System
   ```

2. Compile:
   ```
   javac -d out *.java
   ```

3. Run:
   ```
   java -cp out JavaFinalProject.TestEmployee
   ```

---

## Project Structure

```
Employee-Management-System/
│
├── TestEmployee.java        # Entry point / main class
├── jframePractice.java      # Login screen
├── jFrame.java              # Main dashboard
├── Details.java             # Employee details menu
├── UpdateInfo.java          # Update information menu
├── PartTable.java           # Part-time employee table
├── PresTable.java           # Present employee table
├── ExTable.java             # Ex-employee table
├── PartTimeUpdate.java      # Update part-time employee info
├── PresentUpdate.java       # Update present employee info
├── ExUpdate.java            # Update ex-employee info
├── Increase.java            # Salary increase logic
├── Percent.java             # Percentage calculation
└── DemoTab.java             # Demo/test table
```

---

## Tech Stack

- **Language:** Java
- **UI Framework:** Java Swing (AWT)
- **IDE:** IntelliJ IDEA
- **Storage:** In-memory (no database)

---

## Author

**Rawnak** — [@rsf-rawnak](https://github.com/rsf-rawnak)
