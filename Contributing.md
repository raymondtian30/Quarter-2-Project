# Contributing Guidelines

## Overview

This project is a two-player remake of the classic Asteroids game, developed in Java.

These guidelines help keep code organized, readable, and consistent.

## 1. Code Style

- Use `PascalCase` for class names (e.g., `GamePanel`).
- Use `camelCase` for variables and methods (e.g., `playerScore`).
- Use meaningful names for variables and methods.
- Keep code simple and avoid unnecessary complexity.
- Use comments to explain complicated logic.
- Follow the existing code style.

## 2. Project Structure

Each class should have its own `.java` file.

- `Runner.java` — Starts the game.
- `GamePanel.java` — Manages the game loop and rendering.
- `Player.java` — Handles player movement, lives, and scoring.
- `Asteroid.java` — Handles asteroid movement and splitting.
- `Projectile.java` — Handles projectiles and shooting.

Only create additional classes when necessary.

## 3. Making Changes

1. Pull the latest changes before starting.
2. Work on one feature or bug at a time.
3. Avoid modifying unrelated code.
4. Test your changes before committing.
5. Write clear commit messages.
6. Push your changes to GitHub.

## 4. Git Guidelines

- Do not overwrite another contributor's work.
- Use separate branches for larger changes.
- Use descriptive commit messages.
- Resolve merge conflicts carefully.
- Avoid committing unnecessary files, such as compiled `.class` files.

Example commit messages:

- `Add player movement`
- `Implement asteroid splitting`
- `Fix projectile collision detection`
- `Add scoring system`

## 5. Testing

Before committing, make sure:

- The code compiles without errors.
- Both players can move independently.
- Shooting and collision detection work correctly.
- Asteroids split and disappear properly.
- Scores and lives update correctly.
- Existing features still work.

## 6. Team Collaboration

- Communicate before making major changes.
- Divide tasks between contributors when possible.
- Review each other's code.
- Keep changes small and understandable.
- Ask teammates before removing existing features.

## 7. Keep It Simple

Our goal is to create a functional game without overcomplicating the code.

- Prefer shorter, readable solutions.
- Avoid unnecessary classes, methods, and variables.
- Reuse existing code when possible.
- Focus on completing the required game features before adding extras.