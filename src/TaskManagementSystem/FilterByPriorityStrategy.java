package TaskManagementSystem;

import java.util.List;
import java.util.Map;

public class FilterByPriorityStrategy implements TaskFilterStrategy {
    private final Priority priority;

    public FilterByPriorityStrategy(Priority priority) {
        this.priority = priority;
    }

    @Override
    public List<Task> filter(Map<String, Task> tasksMap) {
        return tasksMap.values().stream()
                .filter(t -> t.getPriority() == priority)
                .toList();
    }
}