package TaskManagementSystem;

import java.util.ArrayList;

public class User {
    private  String name;
    private ArrayList<Task> taskHistory =new ArrayList<>();
    public User(String name){
        this.name=name;
    }
    public void addTask(Task task){
        taskHistory.add(task);
    }
    public String getName() {
        return name;
    }

    public ArrayList<Task> getTaskHistory() {
        return taskHistory;
    }
}
