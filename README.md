# Atomic Bomber

A 2D arcade game inspired by the classic **Atomic Bomber**, developed as the second programming assignment for the **Advanced Programming (AP)** course at **Sharif University of Technology (SUT)**.

The project was implemented in **Java** using **JavaFX** and follows the **Model–View–Controller (MVC)** architectural pattern. It includes a complete game with multiple menus, user management, animations, audio effects, configurable settings, persistent data storage, and multiple gameplay mechanics.

> **Note:** This repository is an archived university project originally developed in 2024 and is published for educational and portfolio purposes.

---

## Preview

> Screenshots/GIFs will be added here.

---

## Features

### User Management

* User registration and login
* Guest mode
* Profile management
* Username and password modification
* Account deletion
* Avatar selection
* Persistent user data

### Main Menu

* Start a new game
* Continue previous game
* Profile menu
* Scoreboard
* Game settings
* Exit

### Gameplay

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
* Freeze mode
* Pause menu
* Save and resume game
* Accuracy calculation
* Kill counter
* Difficulty levels
* Multiple background musics
* Cheat codes for testing

### Visual Effects

* Explosion animations
* Tank destruction animations
* Building and bunker explosions
* Missile explosions
* Plane destruction animations
* Freeze animation
* Bonus animations
* Sound effects
* Background music

### Scoreboard

* Top players
* Ranking by score
* Ranking by kills
* Ranking by difficulty
* Ranking by accuracy

---

## Project Structure

```text
src
└── main
    ├── java
    │   ├── controller
    │   ├── model
    │   └── view
    │       └── animations
    └── resources
        ├── FXML
        ├── Images
        └── Media
```

### MVC Architecture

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

---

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

---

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

## Technologies

* Java
* JavaFX
* Maven
* Gson
* FXML

---

## Resources

The project uses JavaFX resources stored under `src/main/resources`.

These include:

* UI layouts (FXML)
* Game sprites
* Explosion frames
* Avatar images
* Sound effects
* Background music

---

## Build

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

## Course Information

This project was developed as the **second programming assignment** for the **Advanced Programming (AP)** course at **Sharif University of Technology (SUT)**.

The assignment required students to implement the game using the **MVC architecture**, JavaFX, persistent storage, animations, menus, and object-oriented programming principles.

---

## Learning Objectives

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

## Repository Structure

```
.
├── src/
├── pom.xml
├── .gitignore
└── description.pdf
```

* `src` contains the complete source code and resources.
* `pom.xml` manages project dependencies and build configuration.
* `description.pdf` contains the original assignment specification (in Persian).

---

## Future Improvements

Potential future enhancements include:

* Additional levels
* Smarter enemy AI
* Particle effects
* Improved collision detection
* Better game balancing
* Save-game improvements
* Unit tests

---

## License

This repository is published for educational and portfolio purposes.

All game assets belong to their respective owners unless otherwise stated.

The original assignment specification was provided by the instructors of the Advanced Programming course at Sharif University of Technology.

---

## Author

Developed by **Amir Mohammad Sharifi** as part of the Advanced Programming course at Sharif University of Technology.
