package edu.course.lab07;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

class DataAnalyticsTest {

    private final DataAnalytics analytics = new DataAnalytics();

    @Test
    void filterByStatusReturnsCorrectTasks() {
        List<Task> tasks = List.of(
                new Task("1", "T1", "backend", "READY", 5),
                new Task("2", "T2", "frontend", "DONE", 3),
                new Task("3", "T3", "backend", "READY", 8)
        );
        List<Task> result = analytics.filterByStatus(tasks, "READY");
        assertEquals(2, result.size());
    }

    @Test
    void filterByStatusReturnsEmptyForUnknown() {
        List<Task> tasks = List.of(
                new Task("1", "T1", "backend", "READY", 5)
        );
        List<Task> result = analytics.filterByStatus(tasks, "UNKNOWN");
        assertTrue(result.isEmpty());
    }

    @Test
    void getSortedCategoriesReturnsUniqueSortedCategories() {
        List<Task> tasks = List.of(
                new Task("1", "T1", "backend", "READY", 5),
                new Task("2", "T2", "frontend", "DONE", 3),
                new Task("3", "T3", "backend", "READY", 8)
        );
        List<String> result = analytics.getSortedCategories(tasks);
        assertEquals(List.of("backend", "frontend"), result);
    }

    @Test
    void countByCategoryWorks() {
        List<Task> tasks = List.of(
                new Task("1", "T1", "backend", "READY", 5),
                new Task("2", "T2", "frontend", "DONE", 3),
                new Task("3", "T3", "backend", "READY", 8)
        );
        Map<String, Long> result = analytics.countByCategory(tasks);
        assertEquals(2L, result.get("backend"));
        assertEquals(1L, result.get("frontend"));
    }

    @Test
    void findMaxHoursTaskReturnsOptionalWithMax() {
        List<Task> tasks = List.of(
                new Task("1", "T1", "backend", "READY", 5),
                new Task("2", "T2", "frontend", "DONE", 8),
                new Task("3", "T3", "backend", "READY", 3)
        );
        Optional<Task> result = analytics.findMaxHoursTask(tasks);
        assertTrue(result.isPresent());
        assertEquals("2", result.get().getId());
    }

    @Test
    void findMaxHoursTaskReturnsEmptyOptionalForEmptyList() {
        List<Task> tasks = List.of();
        Optional<Task> result = analytics.findMaxHoursTask(tasks);
        assertTrue(result.isEmpty());
    }

    @Test
    void sortTasksByCategoryThenHours() {
        List<Task> tasks = List.of(
                new Task("1", "T1", "backend", "READY", 8),
                new Task("2", "T2", "frontend", "DONE", 3),
                new Task("3", "T3", "backend", "READY", 2)
        );
        List<Task> result = analytics.sortTasks(tasks);
        assertEquals("3", result.get(0).getId());
        assertEquals("1", result.get(1).getId());
        assertEquals("2", result.get(2).getId());
    }

    @Test
    void doesNotModifyOriginalList() {
        List<Task> original = new ArrayList<>(List.of(
                new Task("1", "T1", "backend", "READY", 5)
        ));
        List<Task> copy = new ArrayList<>(original);
        analytics.sortTasks(original);
        assertEquals(copy, original);
    }
}