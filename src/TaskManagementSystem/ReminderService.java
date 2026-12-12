package TaskManagementSystem;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.concurrent.*;

public class ReminderService {
    private final Map<String, ScheduledFuture<?>> reminders=new ConcurrentHashMap<>();
    private final ScheduledExecutorService scheduler= Executors.newScheduledThreadPool(2);

    public void scheduleReminder(Task task, LocalDateTime reminderTime){
        long millis= Duration.between(LocalDateTime.now(),reminderTime).toMillis();
        if(millis<0){
            throw new IllegalArgumentException("Enter a time in the future");
        }
        this.cancel(task.getTaskId());

        ScheduledFuture<?> future = scheduler.schedule(() -> {
            if (task.getStatus() != Status.COMPLETED) {
                System.out.println("[REMINDER] " + task.getAssignee().getName()
                        + ": '" + task.getTitle() + "' is due at " + task.getDueDate());
            }
            reminders.remove(task.getTaskId());
        }, millis, TimeUnit.MILLISECONDS);

        reminders.put(task.getTaskId(), future);

    }
    public void cancel(String taskId){
        ScheduledFuture<?> curr=reminders.remove(taskId);
        if (curr != null) {
            curr.cancel(false);
        }
    }

}
