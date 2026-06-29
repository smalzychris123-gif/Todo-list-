import java.util.ArrayList;
import java.util.List;

public class TodoManager {

    public static class Task {
        private static int counter = 1;

        private final int id;
        private String title;
        private boolean completed;

        public Task(String title) {
            this.id = counter++;
            this.title = title;
            this.completed = false;
        }

        public int getId()          { return id; }
        public String getTitle()    { return title; }
        public boolean isDone()     { return completed; }
        public void setTitle(String t) { this.title = t; }
        public void complete()      { this.completed = true; }
        public void uncomplete()    { this.completed = false; }

        @Override
        public String toString() {
            String status = completed ? "[✓]" : "[ ]";
            return String.format("%s #%d  %s", status, id, title);
        }
    }

    private final List<Task> tasks = new ArrayList<>();

    /** Add a new task and return it. */
    public Task add(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Task title cannot be empty.");
        }
        Task t = new Task(title.trim());
        tasks.add(t);
        return t;
    }

    /** Mark a task complete by ID. Returns false if ID not found. */
    public boolean complete(int id) {
        Task t = findById(id);
        if (t == null) return false;
        t.complete();
        return true;
    }

    /** Mark a task incomplete by ID. Returns false if ID not found. */
    public boolean uncomplete(int id) {
        Task t = findById(id);
        if (t == null) return false;
        t.uncomplete();
        return true;
    }

    /** Delete a task by ID. Returns false if ID not found. */
    public boolean delete(int id) {
        return tasks.removeIf(t -> t.getId() == id);
    }

    /** Edit the title of a task by ID. Returns false if ID not found. */
    public boolean edit(int id, String newTitle) {
        Task t = findById(id);
        if (t == null) return false;
        if (newTitle == null || newTitle.isBlank()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }
        t.setTitle(newTitle.trim());
        return true;
    }

    /** Returns all tasks (a copy of the list). */
    public List<Task> getAll() {
        return new ArrayList<>(tasks);
    }

    /** Returns only incomplete tasks. */
    public List<Task> getPending() {
        return tasks.stream().filter(t -> !t.isDone()).toList();
    }

    /** Returns only completed tasks. */
    public List<Task> getCompleted() {
        return tasks.stream().filter(Task::isDone).toList();
    }

    private Task findById(int id) {
        return tasks.stream().filter(t -> t.getId() == id).findFirst().orElse(null);
    }
}
