# Guess Who? 🤷‍♀️

## Table of Contents 🕵️‍♂️

1. [Project Overview 🥸](#project-overview)
2. [Installation and Setup 🏃🏼‍♀️](#installation-and-setup)
3. [Figma Prototype 📷](#figma-prototype)
4. [Features 👨🏼‍💻](#features)
5. [Structure and Key Components 🧠](#structure-and-key-components)
6. [Technical Architecture 🏠](#technical-architecture)
7. [Architecture Pattern 🏗️](#architecture-pattern)


<a id="project-overview"></a>

## Project Overview 🥸

"Guess Who?" is a mobile adaptation of the classic board game, developed using Android Studio and libGDX with Firebase Realtime database. The game supports both single-player and multiplayer modes, allowing players to guess their opponent's chosen character through a series of yes/no questions.

<a id="installation-and-setup"></a>

## Installation and Setup 🏃🏼‍♀️

### Prerequisites

- Android device running **Android 7.0 (Nougat) or later**

### Running the Game

To install the game on an Android device:

1. Clone or download the project from the GitHub repository. To do so, use the following command: 

    ```
    git clone git@git.ntnu.no:henriesn/TDT4240-02.git.
    ```

2. Open the project in Android Studio. To do this, navigate to File > Import, and then select the project.
3. Open Device Manager and click the plus sign to add a new device. This can be found in the sidebar or in the toolbar at the top Tools > Device Manager.
4. Launch the Medium Phone Android Virtual Device with API 35 running Android 15.0 “VanillaIceCream"
5. Build and run the project using Android Studio’s Run button, or go to Run > Run 'Android' in the toolbar.
6. If you experience any difficulties when trying to run the project, try cleaning and rebuilding it by going to Build > Clean Project, and then Build > Rebuild Project. After that, try running the project again.


Alternatively, you can run it natively on your Android device, either via USB or by generating an APK file, however we have not tested this configuration as we did not have an Android device available during development.


<a id="figma-prototype"></a>

## Figma Prototype 📷

### For mobile 📱

| Login view                                                         | Choose multiplayer or single player                               |
|--------------------------------------------------------------------|-------------------------------------------------------------------|
| <img src="TDT4240-02-main/assets/Figma/loginview.png" alt="alt text" width="250"/> | <img src="TDT4240-02-main/assets/Figma/gamemode.png" alt="alt text" width="250"/> |

| Start a game                                                       | Create a game                                                       |
|--------------------------------------------------------------------|---------------------------------------------------------------------|
| <img src="TDT4240-02-main/assets/Figma/startgame.png" alt="alt text" width="250"/> | <img src="TDT4240-02-main/assets/Figma/creategame.png" alt="alt text" width="250"/> |

| Join a game                                                       | Choose a character                                                       |
|-------------------------------------------------------------------|--------------------------------------------------------------------------|
| <img src="TDT4240-02-main/assets/Figma/joingame.png" alt="alt text" width="250"/> | <img src="TDT4240-02-main/assets/Figma/choosecharacter.png" alt="alt text" width="250"/> |

| Multiplayer view - sending question                                | Multiplayer view - receiving question                              |
|--------------------------------------------------------------------|--------------------------------------------------------------------|
| <img src="TDT4240-02-main/assets/Figma/multiSend.png" alt="alt text" width="294"/> | <img src="TDT4240-02-main/assets/Figma/multiWait.png" alt="alt text" width="300"/> |

| Singleplayer view                                                     |                                                                 |
|-----------------------------------------------------------------------| --------------------------------------------------------------- |
| <img src="TDT4240-02-main/assets/Figma/single.png" alt="alt text" width="300"/> | |

| Guess character                                                | Leaderboard                                                          |
|----------------------------------------------------------------|----------------------------------------------------------------------|
| <img src="TDT4240-02-main/assets/Figma/guess.png" alt="alt text" width="294"/> | <img src="TDT4240-02-main/assets/Figma/leaderboard.png" alt="alt text" width="300"/> |

| Loosing view                                                     | Winning view                                                     |
|------------------------------------------------------------------|------------------------------------------------------------------|
| <img src="TDT4240-02-main/assets/Figma/loosing.png" alt="alt text" width="294"/> | <img src="TDT4240-02-main/assets/Figma/winning.png" alt="alt text" width="300"/> |

<a id="features"></a>

## Structure and Key Components 🧠


### 🔹 `controller/`
Handles **user input and state transitions**. 

- `buttonControllers/`: Manages button-specific interactions.
- `state/`: Contains the logic for different game states (e.g., `GamePlayState`, `EndGameState`, `LoginState`).

### 🔹 `model/`
Contains all **data structures and business logic**. Models represent the core of the game’s information — characters, users, questions, and gameplay data.

### 🔹 `view/`
Includes all **visual components and UI elements**. Views are responsible for rendering content and displaying feedback to the player. They are stateless and rely on models/controllers for updates.

### 🔹 `utils/`
A collection of **helper classes**, **shared logic**, and **backend integrations**. This folder supports reusable logic like Firebase callbacks, enums, and utility methods used across the app.

### 🔹 `FirebaseInterface.java`
Acts as the **bridge between the app and the Firebase backend**. Handles tasks like database read/write operations, and multiplayer syncing.

### 🔹 `GameStateManager.java`
The central controller that **manages state transitions**. It controls when the app moves from login to gameplay to leaderboard, etc.

### 🔹 `GuessWho.java`
The **entry point** of the application. This class initializes the game and sets up the starting state.

---

## Architecture Pattern 🏗️ 

This project uses the **Model-View-Controller (MVC)** pattern to ensure a clean separation between data (`Model`), presentation (`View`), and logic (`Controller`). This structure improves maintainability, supports parallel development, and allows for easier testing and scaling.

---

## Features 👨🏼‍💻

### Main Functional Requirements

- **Log in:** Log in with a new or existing username.
- **Character Board:** A board displaying 16 characters.
- **Character Selection:** Players choose a character that their opponent must guess.
- **Question System:** Players send questions and receive yes/no responses
- **Cross Out Cards**: Cross out the character cards based on questions.
- **Guess Character**: Guess character and know if they won or lost.
- **Game mode:** Player can choose between multiplayer and single player.
- **Multiplayer Mode:** Two players can compete in real-time, and send custom questions. Player can either ‘join a game’ or ‘create a game’.
- **Single Player Mode:** A player guesses a randomly assigned character with predefined questions.
- **Game Control:** Quit options.
- **End Game Handling:** Displays the correct character and declares the winner.
- **Leaderboard:** Tracks the number of won games.

### Quality Attributes

### **Primary Attribute:**

- **Modifiability**: Designed for ease of updating game rules, character rosters, and difficulty settings.

### **Secondary Attributes:**

- **Usability**: Intuitive UI with easily accessible help screens for first-time players.
- **Performance**: Low latency in multiplayer interactions (<1sec leaderboard update time, <1sec game session setup).


<a id="technical-architecture"></a>

## Technical Architecture 🏠

### **Core Technologies & Frameworks**

- **Android Studio**: Development environment.
- **libGDX**: Handles game logic, rendering, and input management.

### **Key Architectural Considerations**

- **Screen-based game flow**: LibGDX enforces a stack-based screen structure.
- **Game State Management**: Firebase Realtime Database is used to store and synchronize player selections and game progress.

<a id="feature-improvements"></a>

---

This project is developed a part of the **TDT4240** course. Contributions and feedback are welcome!
