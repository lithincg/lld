package TaskManagementSystem;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Task {
    private final String taskId;
    private User assigner;
    private User assignee;
    private String title;
    private String description;
    private LocalDateTime duedate;
    private Status status;
    private Priority priority;
    public Task(String taskId, User assigner,User assignee,String title,String Description,LocalDateTime localDateTime,Status status, Priority priority){
        this.assigner=assigner;
        this.assignee=assignee;
        this.title=title;
        this.description=Description;
        this.duedate=localDateTime;
        this.status=status;
        this.priority=priority;
        this.taskId=taskId;
    }

    public String getTaskId() {
        return taskId;
    }

    public LocalDateTime getDuedate() {
        return duedate;
    }

    public Priority getPriority() {
        return priority;
    }

    public Status getStatus() {
        return status;
    }

    public String getDescription() {
        return description;
    }

    public String getTitle() {
        return title;
    }

    public User getAssignee() {
        return assignee;
    }

    public User getAssigner() {
        return assigner;
    }

    public void setAssignee(User assignee) {
        this.assignee = assignee;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDueDate(LocalDateTime dueDate) {
        this.duedate=dueDate;
    }

    public String getDueDate(){
        return duedate.toString();
    }
    @Override
    public String toString() {
        return String.format(
                "Task{id='%s', title='%s', status=%s, priority=%s, assignee='%s', dueDate='%s'}",
                taskId, title, status, priority, assignee.getName(), duedate
        );
    }
}
