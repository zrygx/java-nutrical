# NutriCal — Desktop Nutrition & Calorie Tracker

**NutriCal** is a Java Swing desktop application built in Apache NetBeans that helps users track their daily calorie intake and macronutrients (protein, carbohydrates, and fat) against a personalized daily calorie goal.

---

## Features

* **User Authentication System:**
  * Account registration with duplicate-username validation, password confirmation, and calorie goal parsing.
  * Login system with brute-force protection (locks after 3 failed login attempts).
* **Multi-Frame Navigation:**
  * Clean separation between authentication (`Register`, `LogIn`), the main hub (`TrackerMenu`), log creation (`CreateLog`), and log management (`ViewUpdateLog`).
* **Daily Log & Food CRUD Management:**
  * Create date-specific daily logs (`MM/DD/YYYY`) with duplicate-date prevention.
  * Add, view, update, and delete food entries along with calories, protein, carbs, and fats.
  * Real-time calculation of total calories consumed versus remaining (or exceeded) daily calorie allowance.
* **Plain-Text File Persistence (`FileHandler`):**
  * Automatically saves and loads all registered users, daily logs, and food items to `nutrical_data.txt` using pipe-delimited (`|`) records so data persists across application restarts.

---

## Project Structure

### Data Models & Storage
* **`User.java`** — Stores user credentials (`username`, `password`), daily `calorieGoal`, and an `ArrayList<DailyLog>` representing the user's personal log history.
* **`DailyLog.java`** — Represents a single day's intake (`date`), manages an `ArrayList<Food>` of consumed items, and calculates total daily calories.
* **`Food.java`** — Models an individual food item with `foodName`, `calories`, `protein`, `carbs`, and `fat`.
* **`FileHandler.java`** — Handles reading from and writing to `nutrical_data.txt` using `PrintWriter` and `Scanner`.

### GUI Frames (`javax.swing.JFrame`)
* **`Register.java`** — New account creation screen and static `ArrayList<User>` user registry.
* **`LogIn.java`** — User authentication screen that validates credentials and passes the active `User` object to the main menu.
* **`TrackerMenu.java`** — Main dashboard hub linking to **Create Log**, **View Log**, and **Log Out**.
* **`CreateLog.java`** — Screen for initializing a new date log and adding food entries with a live preview list.
* **`ViewUpdateLog.java`** — Screen for selecting saved dates via dropdown and adding, editing, or deleting food items.

---

## Data File Format (`nutrical_data.txt`)

Application state is saved automatically in the project root directory using human-readable tagged lines:

```text
USER|username|password|calorieGoal
LOG|MM/DD/YYYY
FOOD|foodName|calories|protein|carbs|fat
