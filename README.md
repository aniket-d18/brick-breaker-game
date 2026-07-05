# Brick Breaker — Java Swing Game

A classic **Brick Breaker** arcade game built with **Java Swing**. Break all the bricks using the ball and paddle to win!

## Gameplay

- Use **← →** arrow keys to move the paddle
- Keep the ball bouncing to break all the bricks
- Each brick is worth **5 points**
- If the ball falls below the paddle — **Game Over!**
- Break all bricks to **Win!**
- Press **Enter** to start or restart

## Features

- Smooth ball physics with wall and paddle collision
- Colorful row-based brick colors (Red, Green, Blue, Purple, Yellow)
- Dark themed UI with anti-aliased rendering
- Score tracking
- Win and Game Over screens with restart option
- Start screen with instructions

## How to Run

### Prerequisites
- Java JDK 8 or higher

### Compile and Run

```bash
cd src
javac brickbreaker/*.java
java brickbreaker.BrickBreakerApp
```

## Project Structure

```
src/
└── brickbreaker/
    ├── BrickBreakerApp.java    # Application entry point
    ├── GamePanel.java          # Core game logic, rendering & input
    └── BrickLayout.java        # Brick grid generation & drawing
```

## Screenshots

The game features a dark-themed interface with colorful bricks, a green paddle, and a yellow ball.

## Tech Stack

- **Language**: Java
- **GUI**: Swing (JPanel, JFrame, Graphics2D)
- **Rendering**: Custom paint with anti-aliasing

## Author

**Aniket Chaudhari**
- GitHub: [github.com/aniket-d18](https://github.com/aniket-d18)

## License

This project is open-source under the [MIT License](LICENSE).
