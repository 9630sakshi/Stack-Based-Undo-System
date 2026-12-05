#  Build a Stack-Based Undo System

## Objective
To implement a simple text editor simulation using a stack-based approach and understand stack-based state management.

## Description
Developed a console-based Text Editor Simulation using Java. The application allows users to add text, delete the last character, display current text, and undo previous changes using a Stack implemented with Deque.

## Features

- **Add Text:** Add new text to the existing content.
- **Delete Text:** Delete the last character from the current text.
- **Undo Functionality:** Restore the previous text state.
- **Multiple Undo:** Undo multiple previous editing operations.
- **Display Text:** Display the current text.

## Concepts Used

- Java Programming
- Stack Data Structure
- Deque Interface
- ArrayDeque
- LIFO (Last In, First Out)
- Push() and Pop() Methods
- Scanner Class
- String Manipulation

## Implementation

Used the following Deque:

```java
Deque<String> history = new ArrayDeque<>();
```

The Deque is used as a Stack to store previous text states.

### Stack Operations

| Operation | Method | Purpose |
|---|---|---|
| Save Previous State | push() | Store previous text |
| Undo | pop() | Restore previous state |
| Check History | isEmpty() | Check if undo is available |

## How It Works

1. User enters text into the editor.
2. Previous text state is stored in the stack.
3. User can delete the last character.
4. Undo restores the most recent previous state.
5. Multiple undo operations are supported.

## Sample Output

```text
===== STACK BASED UNDO SYSTEM =====

1. Add Text
2. Delete Last Character
3. Undo
4. Display Text
5. Exit

Enter your choice: 1
Enter text to add: Hello

Text added successfully!

Enter your choice: 1
Enter text to add: Sakshi

Text added successfully!

Enter your choice: 4
Current Text: HelloSakshi

Enter your choice: 3
Undo successful!

Enter your choice: 4
Current Text: Hello
```

## Technologies Used

- Programming Language: Java
- IDE: IntelliJ IDEA
- Data Structure: Deque (ArrayDeque)

## Key Learnings

- Understood the Stack data structure.
- Learned the LIFO principle.
- Practiced using Deque as a Stack.
- Implemented multiple undo operations.
- Understood how previous states can be stored and restored.

## Conclusion

Successfully implemented a Stack-Based Undo System using Java and Deque. This project helped in understanding stack-based state management and practical applications of the LIFO principle.