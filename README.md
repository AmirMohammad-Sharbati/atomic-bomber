# ✈️ Atomic Bomber

[![Java](https://img.shields.io/badge/Java-orange?logo=openjdk)](https://openjdk.org/)  [![JavaFX](https://img.shields.io/badge/JavaFX-blue)](https://openjfx.io/)  [![Maven](https://img.shields.io/badge/Maven-C71A36?logo=apachemaven)](https://maven.apache.org/)
[![MVC](https://img.shields.io/badge/Architecture-MVC-success)]() [![License](https://img.shields.io/badge/License-MIT-purple)](LICENSE)

A 2D arcade game inspired by the classic **Atomic Bomber**, developed as the second programming assignment for the **Advanced Programming (AP)** course at **Sharif University of Technology (SUT)**.

The project was implemented in **Java** using **JavaFX** and follows the **Model–View–Controller (MVC)** architectural pattern. It includes a complete game with multiple menus, user management, animations, audio effects, configurable settings, persistent data storage, and multiple gameplay mechanics.

> **Note:** This repository is an archived university project originally developed in 2024 and is published for educational purposes.

---

## ✨ Features

### User Management

* User registration and login
* Guest mode
* Profile management
* Username and password modification
* Account deletion
* Persistent user data

<img src="game_screenshots/registration_login.png" width="40%">

### Main Menu

* Start a new game
* Profile menu
* Avatar selection
* Scoreboard
* Game settings
* Exit

<img src="game_screenshots/main_menu.png" width="40%"> 
<img src="game_screenshots/avatar.png" width="40%">  
<img src="game_screenshots/settings.png" width="40%">  


### 🎮 Gameplay

* Plane movement using keyboard controls
* Customizable key bindings
* Multiple enemy types:
    * Tanks
    * Trucks
    * Buildings
    * Bunkers
    * Trees
* Three gameplay waves
* Cluster bombs
* Radioactive bombs
* Pause menu
* Accuracy calculation
* Kill counter
* Difficulty levels
* Multiple background musics
* Cheat codes for testing

<img src="game_screenshots/gameplay1.png" width="40%">
<img src="game_screenshots/gameplay2.png" width="40%">
<img src="game_screenshots/gameplay3.png" width="40%">


### Visual Effects

* Explosion animations
* Tank destruction animations
* Building and bunker explosions
* Missile explosions
* Plane destruction animations
* Bonus animations
* Sound effects
* Background music

<img src="game_screenshots/gameplay4.png" width="40%">

### Scoreboard

* Top players
* Ranking by score
* Ranking by kills
* Ranking by difficulty
* Ranking by accuracy

<img src="game_screenshots/scoreboard.png" width="35%">

---

## 📂 Project Structure

The project follows the **Model–View–Controller (MVC)** architectural pattern and the standard **Maven** directory layout.

```text
.
├── src
│   └── main
│       ├── java
│       │   ├── controller
│       │   ├── model
│       │   └── view
│       │       └── animations
│       └── resources
│           ├── FXML
│           ├── Images
│           └── Media
├── game_screenshots
├── .gitignore
├── description.pdf
├── LICENSE
├── pom.xml
└── README.md
```

| Path | Description |
|------|-------------|
| `src/main/java` | Java source code organized using the **MVC** design pattern (`model`, `view`, and `controller`). |
| `src/main/resources` | JavaFX resources including FXML layouts, images, sprites, animations, sound effects, and background music. |
| `game_screenshots` | Screenshots of the game used throughout this README. |
| `pom.xml` | Maven configuration, project dependencies, and build settings. |
| `.gitignore` | Specifies files and directories ignored by Git. |
| `description.pdf` | Original assignment specification for the project (in Persian). |
| `LICENSE` | MIT license for this repository. |
| `README.md` | Project overview, features, screenshots, build instructions, and documentation. |

---

## MVC Architecture

The project follows the **Model–View–Controller (MVC)** design pattern.

### Model

Contains the game's core logic and data structures.

Examples:

* User
* Game
* Tank
* Truck
* Plane
* Missile
* Building
* Bunker
* Tree
* Score

The model is responsible for storing and updating the game state independently from the user interface.


### View

Responsible for rendering the user interface using JavaFX.

It includes:

* Login menu
* Main menu
* Pause menu
* Game launcher
* Animations
* FXML layouts
* Images
* Audio resources


### Controller

Acts as the bridge between the user interface and the game logic.

Controllers handle:

* User interactions
* Menu navigation
* Game events
* Profile management
* Settings
* Scoreboard
* Gameplay logic

---

## 🛠️ Technologies

* Java
* JavaFX
* Maven
* Gson
* FXML

---

## 🚀 Build & Run

Requirements:

* Java 8+
* Maven

Clone the repository:

```bash
git clone https://github.com/<your-username>/atomic-bomber.git
```

Build the project:

```bash
mvn clean package
```

Then run it easily:

```bash
mvn javafx:run
```

---

## 📚 Learning Objectives

This project provided hands-on experience with:

* Object-Oriented Programming
* MVC Architecture
* JavaFX
* Event-driven programming
* Animation systems
* Game loop design
* Resource management
* JSON serialization
* File persistence
* Software architecture

---

## 🔮 Future Improvements

Potential future enhancements include:

* Additional levels
* Smarter enemy AI
* Particle effects
* Improved collision detection
* Better game balancing
* Save-game improvements
* Unit tests

---

## 👨‍💻 Author

Developed by [**Amir Mohammad Sharbati**](https://github.com/AmirMohammad-Sharbati) as part of the Advanced Programming course at Sharif University of Technology.
