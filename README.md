# University Login Portal — JavaFX

A JavaFX student portal with login, forgot-password, and a dashboard matching the GJU student portal layout.

---

## Project Structure

```
src/main/java/university/
├── Main.java                        ← Entry point
├── model/
│   ├── Student.java                 ← Student data model
│   └── Subject.java                 ← Subject data model
├── data/
│   └── StudentDatabase.java        ← In-memory student "database"
├── controller/
│   └── LoginController.java        ← Login/auth logic
└── view/
    ├── LoginView.java               ← Login screen
    ├── ForgotPasswordView.java      ← Forgot password dialog
    └── DashboardView.java          ← Student dashboard
```

---

## Requirements

- Java 11+ with **JavaFX** (JDK 17 recommended)
- IntelliJ IDEA **or** compile manually

---

## How to Run in IntelliJ

1. Open the project folder in IntelliJ.
2. Go to **File → Project Structure → Libraries** and add your JavaFX SDK `lib` folder.
3. Go to **Run → Edit Configurations → VM Options** and add:
   ```
   --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml
   ```
4. Set **Main class** to `university.Main`.
5. Click **Run**.

---

## Test Accounts

| Student ID   | Password     |
|------------- |------------- |
| 32201001065  | password123  |
| 12345678     | sara2024     |

---

## GUI Components Used

| Component       | Where Used                        |
|----------------- |---------------------------------- |
| `TextField`      | Login: student ID input           |
| `PasswordField`  | Login: password input             |
| `Button`         | Login, logout, reset link         |
| `Hyperlink`      | "Forgot your password?" link      |
| `Label`          | All info display                  |
| `ComboBox`       | Semester selector (dashboard)     |
| `CheckBox`       | Notification settings (dashboard) |
| `Slider`         | Absence limit setting (dashboard) |
| `TableView`      | Grades table, exam schedule       |
| `Alert`          | Logout confirmation dialog        |
| `Separator`      | Section dividers                  |
| `ScrollPane`     | Dashboard scroll wrapper          |
| `MenuBar`        | (can be added via LoginView)      |

---

## OOP Design

- **Model**: `Student`, `Subject` — pure data classes with getters
- **Data layer**: `StudentDatabase` — simulates a DB, easy to swap for real DB
- **Controller**: `LoginController` — all business logic, no UI code
- **Views**: `LoginView`, `ForgotPasswordView`, `DashboardView` — UI only, call controller
- **Main**: launches the app, passes `Stage` to first view
# university
