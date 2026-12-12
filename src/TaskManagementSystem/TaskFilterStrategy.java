package TaskManagementSystem;

import java.util.List;
import java.util.Map;

public interface TaskFilterStrategy {
    List<Task> filter(Map<String, Task> tasksMap);
}
