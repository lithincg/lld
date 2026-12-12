package TaskManagementSystem;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Map;
import java.util.stream.Collectors;

public class SortByPriorityStrategy implements TaskSortStrategy {
    @Override
    public ArrayList<Task> sort(Map<String, Task> tasksMap) {
        return tasksMap.values().stream()
                .sorted(Comparator.comparing(
                        Task::getPriority,
                        Comparator.nullsLast(Comparator.naturalOrder())
                ))
                .collect(Collectors.toCollection(ArrayList::new));
    }
}
