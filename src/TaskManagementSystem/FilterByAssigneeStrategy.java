package TaskManagementSystem;

import java.util.List;
import java.util.Map;

public class FilterByAssigneeStrategy implements TaskFilterStrategy{
    private final User assignee;

    public FilterByAssigneeStrategy(User assignee) {
        this.assignee = assignee;
    }

    @Override
    public List<Task> filter(Map<String, Task> tasksMap) {
        return tasksMap.values().stream()
                .filter(t -> assignee != null && assignee.equals(t.getAssignee()))
                .toList();
    }
}
