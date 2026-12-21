# TaskScheduler — Task Management with Data Structures

A console-based task scheduler built with Java. The queue, stack and list that hold the tasks are written from scratch with linked nodes (no `java.util` collections).

## Data Structures Used

- **Queue** (`TaskQueue`) — pending tasks wait in line and are processed in the order they were added (FIFO)
- **Stack** (`TaskStack`) — completed tasks are stored; undo takes the last completed one (LIFO) and puts it back at the front of the queue
- **Linked list** (`TaskList`) — keeps every task, for the "view all" screen

## Features

- Add tasks with a priority label (HIGH, MEDIUM, LOW)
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

```
src/
├── Main.java                   # Console menu
└── com/taskscheduler/
    ├── model/
    │   ├── Task.java           # Task with id, name, priority, status
    │   └── Priority.java       # Enum: HIGH, MEDIUM, LOW
    ├── datastructures/
    │   ├── TaskQueue.java      # Queue of tasks (linked nodes)
    │   ├── TaskStack.java      # Stack of tasks (linked nodes)
    │   └── TaskList.java       # Linked list of all tasks
    └── service/
        └── TaskScheduler.java  # Core logic
```

## Next Steps

- Process HIGH priority tasks first (priority queue)
- Make the data structures generic (`Queue<T>`, `Stack<T>`)

## What I Learned

- Implementing a linked list, a stack and a queue from scratch
- Using Stack for undo functionality
- Using Queue for ordered task processing
- Understanding LIFO and FIFO in a real-world scenario
- Combining multiple data structures in a single project