package TaskManagementSystem;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Map;
import java.util.stream.Collectors;

public class SortByAssigneeStrategy implements TaskSortStrategy {
    @Override
    public ArrayList<Task> sort(Map<String, Task> tasksMap) {
        return tasksMap.values().stream()
                .sorted(Comparator.comparing(
                        Task::getAssignee,
                        Comparator.nullsLast(Comparator.comparing(User::getName, String.CASE_INSENSITIVE_ORDER))
                ))
                .collect(Collectors.toCollection(ArrayList::new));
    }
}
