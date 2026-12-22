# Game World (CS 341 Final Project)

Java 17, Swing, JUnit 5.

## Run
Eclipse: create a Java project, copy in `src/`, `test/` and `images/`, mark `test` as a source folder,
add the JUnit 5 library, then run `MyMain`. The working directory must be the project root.

Terminal: `javac -d bin src/*.java && java -cp bin MyMain`

## Controls
TAB selects the next object. Arrow keys move the selected object (within its allowed directions).

## Structure
- Model: `GameWorld`, `GameObject` and subclasses, movement strategies, `Direction`
- View: `Canvas`
- Controller: `GameController`
- Patterns: Strategy (`MovementStrategy`), Factory (`GameObjectFactory`)
