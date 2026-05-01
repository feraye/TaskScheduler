# TaskScheduler — Task Management with Data Structures

A console-based task scheduler built with Java, implementing LinkedList, Stack, and Queue data structures from scratch.

## Data Structures Used

- **Queue** — pending tasks wait in line, processed in order (FIFO)
- **Stack** — completed tasks are stored, undo removes the last completed (LIFO)
- **LinkedList** — backbone of both Queue and Stack implementations

## Features

- Add tasks with priority levels (HIGH, MEDIUM, LOW)
- Process next pending task
- Undo last completed task
- View pending tasks
- View completed tasks
- View all tasks

## Technologies

- Java 21
- No external dependencies

## How to Run

1. Clone the repository
2. Open in IntelliJ IDEA
3. Run `Main.java`

## Project Structure
src/
├── com/taskscheduler/
│   ├── model/
│   │   ├── Task.java           # Task with id, name, priority, status
│   │   └── Priority.java       # Enum: HIGH, MEDIUM, LOW
│   ├── datastructures/
│   │   ├── Node.java
│   │   ├── LinkedList.java
│   │   ├── Stack.java
│   │   ├── Queue.java
│   │   ├── TaskQueue.java      # Queue implementation for Task objects
│   │   └── TaskStack.java      # Stack implementation for Task objects
│   ├── service/
│   │   └── TaskScheduler.java  # Core logic
└── Main.java

## What I Learned

- Implementing LinkedList, Stack, and Queue from scratch
- Using Stack for undo functionality
- Using Queue for ordered task processing
- Understanding LIFO and FIFO in a real-world scenario
- Combining multiple data structures in a single project