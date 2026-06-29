import java.util.List;
import java.util.Scanner;

/**
 * Simple CLI runner for TodoManager.
 *
 * Commands:
 *   add <title>        – Add a new task
 *   done <id>          – Mark task complete
 *   undo <id>          – Mark task incomplete
 *   edit <id> <title>  – Edit task title
 *   delete <id>        – Delete a task
 *   list               – Show all tasks
 *   pending            – Show incomplete tasks
 *   completed          – Show completed tasks
 *   help               – Show this menu
 *   quit               – Exit
 */
public class TodoApp {

    public static void main(String[] args) {
        TodoManager manager = new TodoManager();
        Scanner scanner = new Scanner(System.in);

        printHeader();
        printHelp();

        while (true) {
            System.out.print("\n> ");
            String line = scanner.nextLine().trim();
            if (line.isBlank()) continue;

            String[] parts = line.split("\\s+", 3);
            String cmd = parts[0].toLowerCase();

            try {
                switch (cmd) {

                    case "add" -> {
                        if (parts.length < 2) { System.out.println("Usage: add <title>"); break; }
                        String title = line.substring(4).trim();
                        TodoManager.Task t = manager.add(title);
                        System.out.println("Added: " + t);
                    }

                    case "done" -> {
                        int id = parseId(parts);
                        System.out.println(manager.complete(id)
                            ? "Completed task #" + id
                            : "No task found with ID " + id);
                    }

                    case "undo" -> {
                        int id = parseId(parts);
                        System.out.println(manager.uncomplete(id)
                            ? "Marked task #" + id + " incomplete"
                            : "No task found with ID " + id);
                    }

                    case "edit" -> {
                        if (parts.length < 3) { System.out.println("Usage: edit <id> <new title>"); break; }
                        int id = Integer.parseInt(parts[1]);
                        String newTitle = parts[2];
                        System.out.println(manager.edit(id, newTitle)
                            ? "Updated task #" + id
                            : "No task found with ID " + id);
                    }

                    case "delete" -> {
                        int id = parseId(parts);
                        System.out.println(manager.delete(id)
                            ? "Deleted task #" + id
                            : "No task found with ID " + id);
                    }

                    case "list"      -> printTasks("All Tasks", manager.getAll());
                    case "pending"   -> printTasks("Pending Tasks", manager.getPending());
                    case "completed" -> printTasks("Completed Tasks", manager.getCompleted());
                    case "help"      -> printHelp();

                    case "quit", "exit" -> {
                        System.out.println("Goodbye!");
                        return;
                    }

                    default -> System.out.println("Unknown command. Type 'help' for options.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid ID — please enter a number.");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // ── helpers ──────────────────────────────────────────────────────────────

    private static int parseId(String[] parts) {
        if (parts.length < 2) throw new NumberFormatException();
        return Integer.parseInt(parts[1]);
    }

    private static void printTasks(String label, List<TodoManager.Task> tasks) {
        System.out.println("\n── " + label + " (" + tasks.size() + ") ──");
        if (tasks.isEmpty()) {
            System.out.println("  (none)");
        } else {
            tasks.forEach(t -> System.out.println("  " + t));
        }
    }

    private static void printHeader() {
        System.out.println("╔══════════════════════════╗");
        System.out.println("║     Java To-Do List      ║");
        System.out.println("╚══════════════════════════╝");
    }

    private static void printHelp() {
        System.out.println("""
            Commands:
              add <title>         Add a new task
              done <id>           Mark task complete
              undo <id>           Mark task incomplete
              edit <id> <title>   Edit task title
              delete <id>         Delete a task
              list                Show all tasks
              pending             Show incomplete tasks
              completed           Show completed tasks
              help                Show this menu
              quit                Exit""");
    }
}
