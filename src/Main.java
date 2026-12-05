//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Main {

    // Deque used as a Stack to store previous states
    static Deque<String> history = new ArrayDeque<>();

    static String text = "";

    // Add Text
    static void addText(String newText) {

        history.push(text);

        text = text + newText;

        System.out.println("Text added successfully!");
    }

    // Delete Last Character
    static void deleteText() {

        if (text.isEmpty()) {
            System.out.println("No text available to delete!");
            return;
        }

        history.push(text);

        text = text.substring(0, text.length() - 1);

        System.out.println("Last character deleted successfully!");
    }

    // Undo Operation
    static void undo() {

        if (history.isEmpty()) {
            System.out.println("Nothing to undo!");
            return;
        }

        text = history.pop();

        System.out.println("Undo successful!");
    }

    // Display Current Text
    static void displayText() {

        System.out.println("\nCurrent Text: " + text);
    }

    // Main Method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== STACK BASED UNDO SYSTEM =====");
            System.out.println("1. Add Text");
            System.out.println("2. Delete Last Character");
            System.out.println("3. Undo");
            System.out.println("4. Display Text");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter text to add: ");
                    String newText = sc.nextLine();

                    addText(newText);
                    break;

                case 2:
                    deleteText();
                    break;

                case 3:
                    undo();
                    break;

                case 4:
                    displayText();
                    break;

                case 5:
                    System.out.println("Thank you for using Undo System!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}
