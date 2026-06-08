# 🐍 Classic Snake Game in Java

An interactive, classic 2D Snake Game built from scratch using the **Java Swing** framework[cite: 1, 5]. This project demonstrates core Object-Oriented Programming (OOP) concepts, graphical user interface (GUI) handling, and custom event-driven game loops[cite: 1, 2, 5, 8].

---

## 🎮 Features

*   **Responsive Grid Controls:** Smooth grid-based movement handled by active event listeners using `KeyAdapter`.
*   **Dynamic Collision Detection:** Built-in validation checks to see if the snake collides with itself or hits the outer window walls.
*   **Procedural Food Generation:** Food items are randomly distributed across the calculated dimensions of the playing grid every time a score is updated.
*   **Real-time Score Tracker:** Tracks your progressive score and updates the live scoreboard dynamically on the screen.

---

## 🛠️ Project Structure & Architecture

The project is broken down into structured, reusable components adhering to clean programming principles:

```text
├── Main.java               # Entry point of the application; launches the frame
├── GameFrame.java          # The GUI window housing the game display
├── GamePanel.java          # Main engine containing the loop, physics, rendering, and logic

Component Breakdown
Main.java: Contains the program's main method to spin up the window frame instance[cite: 7].
GameFrame.java: Sets up the outer window dimensions, default close window protocols, and centres the container[cite: 1].
GamePanel.java: Uses a custom JPanel combined with an Swing Timer to handle logic ticks, board repainting, and inner class arrow-key controls[cite: 5].
GameObject.java: Encapsulates simple properties (x and y tracking variables) to form the base coordinates for on-screen tracking[cite: 2].
Moveable.java: An interface dictating structure for layout elements meant to dynamically re-adjust spatial coordinates[cite: 8].
🚀 How to Run the GamePrerequisites
Make sure you have the Java Development Kit (JDK 8 or higher) installed on your machine.
Installation & ExecutionClone the Repository:Bash   git clone [https://github.com/YOUR_USERNAME/Snake-Game-Java.git](https://github.com/YOUR_USERNAME/Snake-Game-Java.git)
   cd Snake-Game-Java
Compile the Source Files:Compile all the .java files together using your terminal:Bash   javac Main.java GameFrame.java GamePanel.java GameObject.java Moveable.java
Run the Application:Execute the compiled Main class file:Bash   java Main
🕹️ ControlsInteract with the game using standard keyboard keys:KeyAction▲ Up ArrowMove Snake Up (Allowed if not moving Down)[cite: 5]▼ Down ArrowMove Snake Down (Allowed if not moving Up)[cite: 5]◀ Left ArrowMove Snake Left (Allowed if not moving Right)[cite: 5]▶ Right ArrowMove Snake Right (Allowed if not moving Left)[cite: 5]📝 Roadmap & Future Ideas[ ] Implement a local high-score tracking system using file storage.[ ] Add varying levels of game difficulties (increasing speed over time).[ ] Integrate customizable themes (color schemes, different snake skins).[ ] Introduce sound effects when eating food and on a game-over screen.
---

### 💡 Tips for Customization
* **Add a Gameplay GIF:** Recording a brief 5-second clip of your gameplay and adding an image tag under the main heading is the absolute best way to make a GitHub repository look interactive!
* **Replace the Username:** Don't forget to swap out `YOUR_USERNAME` in the installation step 
