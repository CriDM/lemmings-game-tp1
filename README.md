# Lemmings Game

A Java-based implementation of the classic Lemmings game, developed as a project for **TP1 (Tecnología de la Programación I)** at **Universidad Complutense de Madrid (UCM)**.

## 📋 Description

This project is a text-based version of the classic Lemmings puzzle game where players must guide small creatures called "lemmings" through various obstacles to reach an exit door. The game features:

- Multiple game levels with increasing difficulty
- Different lemming roles (Walker, Parachuter, DownCaver, etc.)
- Interactive command-line interface
- Save/Load game functionality
- Configurable game states via text files

## 🛠️ Technologies Used

- **Java 11+** - Core programming language
- **JUnit 5** - Unit testing framework
- **Module System** - Java Platform Module System (JPMS)
- **Console-based UI** - ANSI color codes for enhanced terminal display

## 📁 Project Structure

```
Lemmin/
├── src/                    # Source code
│   ├── tp1/
│   │   ├── Main.java      # Entry point
│   │   ├── command/       # Command pattern implementation
│   │   ├── control/       # Game controller
│   │   ├── exceptions/    # Custom exceptions
│   │   ├── logic/         # Game logic and objects
│   │   ├── util/          # Utility classes
│   │   └── view/          # View layer (console output)
├── bin/                   # Compiled classes
├── tests/                 # Test files with expected outputs
├── conf_*.txt            # Game configuration files
└── module-info.java      # Java module descriptor
```

## 🚀 Getting Started

### Prerequisites

- **Java JDK 11 or higher** installed on your system
- A terminal/command prompt that supports ANSI color codes (optional, for colored output)

### Installation

1. **Clone or download the repository**

   ```bash
   cd /path/to/Lemmin
   ```

2. **Verify Java installation**
   ```bash
   java -version
   ```
   Make sure you have Java 11 or higher.

### Compilation

Compile the project from the root directory:

```bash
javac -d bin src/module-info.java src/tp1/**/*.java
```

Or, if you're using an IDE like Eclipse or IntelliJ IDEA, simply import the project and build it.

## 🎮 How to Run

### Running the Game

From the project root directory:

```bash
java -cp bin tp1.Main [level]
```

**Parameters:**

- `[level]` - Optional. Specify the level number (0, 1, or 2). Default is level 1.

**Examples:**

```bash
# Run with default level (1)
java -cp bin tp1.Main

# Run level 0
java -cp bin tp1.Main 0

# Run level 2
java -cp bin tp1.Main 2
```

### Available Commands

Once the game is running, you can use the following commands:

- `h` or `help` - Display help information
- `r` or `reset` - Reset the current game
- `e` or `exit` - Exit the game
- `n` or `none` or `""` - Skip turn (update game state)
- `s [role] (x,y)` - Set a role to a lemming at position (x,y)
- `l <filename>` - Load game from a configuration file
- `w <filename>` - Save current game state to a file

**Example commands:**

```
> h                          # Show help
> n                          # Update game (advance one cycle)
> s Parachuter (3,5)        # Assign Parachuter role to lemming at (3,5)
> w mysave.txt              # Save game to mysave.txt
> l conf_0.txt              # Load game from conf_0.txt
```

## 🎯 Game Objective

Guide the lemmings to the exit door while avoiding obstacles:

- **Walls** - Block lemming movement
- **Metal Walls** - Indestructible barriers
- **Exit Door** - Goal destination for lemmings

Assign appropriate roles to lemmings to help them overcome obstacles and reach the exit. Win the level by getting the required number of lemmings to the exit door!

## 📝 Configuration Files

The project includes several pre-configured game states (`conf_0.txt` through `conf_8.txt`). These files define:

- Game cycle
- Number of lemmings to win
- Initial lemming positions and roles
- Wall and obstacle placements
- Exit door location

You can create custom configurations following the same format.

## 🧪 Testing

The `tests/` directory contains test cases with input and expected output files for different project phases (pr1, pr21, pr22, pr3, etc.).

## 👥 Author

Developed by **Cristian Della Monica** as a project for the TP1 (Tecnología de la Programación I) course at Universidad Complutense de Madrid.

## 📄 License

Academic project for educational purposes at UCM.

## 🎓 Course Information

- **Course:** TP1 - Tecnología de la Programación I
- **Institution:** Universidad Complutense de Madrid (UCM)
- **Academic Year:** 2024/2025

---

**Note:** This is an educational project and is not affiliated with the original Lemmings game or its creators.
