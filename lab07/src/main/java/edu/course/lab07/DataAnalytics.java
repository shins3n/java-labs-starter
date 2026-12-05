package edu.course.lab07;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class DataAnalytics {

    public List<Task> filterByStatus(List<Task> tasks, String status) {
        return tasks.stream()
                .filter(t -> t.getStatus().equals(status))
                .collect(Collectors.toList());
    }

    public List<String> getSortedCategories(List<Task> tasks) {
        return tasks.stream()
                .map(Task::getCategory)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }

    public Map<String, Long> countByCategory(List<Task> tasks) {
        return tasks.stream()
                .collect(Collectors.groupingBy(Task::getCategory, Collectors.counting()));
    }

    public Optional<Task> findMaxHoursTask(List<Task> tasks) {
        return tasks.stream()
                .max(Comparator.comparingInt(Task::getHours));
    }

    public List<Task> sortTasks(List<Task> tasks) {
        return tasks.stream()
                .sorted(Comparator.comparing(Task::getCategory)
                        .thenComparing(Task::getHours))
                .collect(Collectors.toList());
    }
}