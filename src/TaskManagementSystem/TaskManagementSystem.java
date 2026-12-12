package TaskManagementSystem;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class TaskManagementSystem {
    private Map<String,Task> tasks=new ConcurrentHashMap();
    private ReminderService reminderService=new ReminderService();

    public List<Task> sortTasks(TaskSortStrategy strategy) {
        if (strategy==null) {
            throw new IllegalArgumentException("Sort strategy cannot be null");
        }
        return strategy.sort(tasks);
    }
    public List<Task> filterTasks(TaskFilterStrategy filterStrategy) {
        if (filterStrategy == null) {
            throw new IllegalArgumentException("Filter strategy cannot be null");
        }
        return filterStrategy.filter(tasks);
    }
    public List<Task> filterAndSortTasks(TaskFilterStrategy filterStrategy, TaskSortStrategy sortStrategy) {
        if (filterStrategy == null || sortStrategy == null) {
            throw new IllegalArgumentException("Filter and sort strategies cannot be null");
        }
        Map<String, Task> filteredMap = filterStrategy.filter(tasks).stream()
                .collect(Collectors.toMap(Task::getTaskId, task -> task));
        return sortStrategy.sort(filteredMap);
    }

    public void assignReminderService(ReminderService reminderService){
        this.reminderService=reminderService;
    }
    public void createTask(String taskId,User assigner,User assignee,String title, String desc, LocalDateTime duedatetime,Priority priority){
        Task task= new Task(taskId,assigner,assignee,title,desc,duedatetime,Status.PLANNING,priority);
        tasks.put(taskId,task);
        assignee.addTask(task);
    }

    public void updateTaskStatus(String taskId,Status newStatus,User requestedBy){
        Task task = getTaskOrThrow(taskId);
        synchronized (task){
            if (!task.getAssignee().equals(requestedBy) && !task.getAssigner().equals(requestedBy)){
                throw new SecurityException("Not authorized to update this task");
            }
            task.setStatus(newStatus);
        }
    }
    public void updateTaskDetails(String taskId, String title,String description,LocalDateTime dueDate,Priority priority){
        Task task = getTaskOrThrow(taskId);

       synchronized (task){
           if (title!=null && !title.isBlank())
               task.setTitle(title);
           if (description!=null)
               task.setDescription(description);
           if (dueDate!=null)
               task.setDueDate(dueDate);
           if (priority!=null)
               task.setPriority(priority);
       }

    }

    private Task getTaskOrThrow(String taskId) {
        Task task =tasks.get(taskId);
        if (task==null){
            throw new IllegalArgumentException("Task not found: " + taskId);
        }
        return task;
    }
    public void deleteTask(String taskId){
        tasks.get(taskId).setStatus(Status.DROPPED);
        tasks.remove(taskId);
    }

    public void setReminder(String taskId,LocalDateTime reminderTime){
        this.reminderService.scheduleReminder(getTaskOrThrow(taskId),reminderTime);
    }

    public void cancelReminder(String taskId){
        this.reminderService.cancel(taskId);
    }
    public String viewTaskHistory(String taskId){
        return tasks.get(taskId).toString();
    }
    public ArrayList<Task> getTaskHistory(User user){
        return user.getTaskHistory();
    }
}
