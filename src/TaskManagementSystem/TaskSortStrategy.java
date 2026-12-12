package TaskManagementSystem;

import java.util.ArrayList;
import java.util.Map;

public interface TaskSortStrategy {
    public abstract ArrayList<Task> sort(Map<String,Task> tasksMap);
}
