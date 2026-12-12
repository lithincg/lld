package TaskManagementSystem;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        TaskManagementSystem tms = new TaskManagementSystem();
        ReminderService reminderService = new ReminderService();
        tms.assignReminderService(reminderService);

        User alice = new User("Alice");
        User bob = new User("Bob");

        // 1. Create tasks
        tms.createTask("T1", alice, bob, "Fix login bug", "Handle null token",
                LocalDateTime.now().plusDays(2), Priority.HIGH);
        tms.createTask("T2", alice, alice, "Write unit tests", "Cover TaskService",
                LocalDateTime.now().plusDays(1), Priority.MEDIUM);
        tms.createTask("T3", bob, bob, "Deploy service", "Push Docker image",
                LocalDateTime.now().plusDays(3), Priority.VERY_HIGH);

        // 2. Update details & status (mark T2 completed)
        tms.updateTaskDetails("T1", "Fix JWT login bug", null, null, Priority.VERY_HIGH);
        tms.updateTaskStatus("T2", Status.IN_PROGRESS, alice);
        tms.updateTaskStatus("T2", Status.COMPLETED, alice);

        // 3. Filter, sort, and combined filter+sort
        System.out.println("=== Bob's Tasks ===");
        tms.filterTasks(new FilterByAssigneeStrategy(bob)).forEach(System.out::println);

        System.out.println("\n=== VERY_HIGH Priority Tasks (Sorted by Due Date) ===");
        tms.filterAndSortTasks(new FilterByPriorityStrategy(Priority.VERY_HIGH), new SortByDueStrategy())
                .forEach(System.out::println);

        // 4. Reminders (schedule one in 500ms and cancel another)
        tms.setReminder("T1", LocalDateTime.now().plusNanos(500_000_000L));
        tms.setReminder("T3", LocalDateTime.now().plusSeconds(10));
        tms.cancelReminder("T3");
        Thread.sleep(700);

        // 5. Task history
        System.out.println("\n=== Task History (T1 & Bob) ===");
        System.out.println(tms.viewTaskHistory("T1"));
        System.out.println("Bob total assigned tasks: " + tms.getTaskHistory(bob).size());

        // 6. Delete task
        tms.deleteTask("T3");
        System.out.println("\n=== Remaining Tasks After Deleting T3 ===");
        List<Task> remaining = tms.sortTasks(new SortByPriorityStrategy());
        remaining.forEach(System.out::println);

        // 7. Concurrent task creation & updates
        int n = 10;
        CountDownLatch latch = new CountDownLatch(n);
        try (ExecutorService pool = Executors.newFixedThreadPool(4)) {
            for (int i = 0; i < n; i++) {
                final int id = i;
                pool.submit(() -> {
                    String tid = "C" + id;
                    tms.createTask(tid, alice, bob, "Concurrent Task " + id, "Desc",
                            LocalDateTime.now().plusDays(1), Priority.LOW);
                    tms.updateTaskStatus(tid, Status.COMPLETED, bob);
                    latch.countDown();
                });
            }
            latch.await();
        }
        System.out.println("\nTotal tasks after concurrent run: " + tms.sortTasks(new SortByPriorityStrategy()).size());
        System.exit(0);
    }
}
