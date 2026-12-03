package edu.course.lab08;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import static org.junit.jupiter.api.Assertions.*;

class BatchProcessorTest {

    private final BatchProcessor<String, Integer> processor = new BatchProcessor<>();

    @Test
    void processesSequentiallyCorrectly() {
        List<String> inputs = List.of("1", "2", "3");
        TaskFunction<String, Integer> function = Integer::parseInt;

        List<TaskResult<Integer>> results = processor.processSequentially(inputs, function);

        assertEquals(3, results.size());
        assertTrue(results.get(0).isSuccess());
        assertEquals(1, results.get(0).value());
        assertEquals(2, results.get(1).value());
        assertEquals(3, results.get(2).value());
    }

    @Test
    void sequentiallyHandlesErrorsWithoutStopping() {
        List<String> inputs = List.of("1", "bad", "3");
        TaskFunction<String, Integer> function = Integer::parseInt;

        List<TaskResult<Integer>> results = processor.processSequentially(inputs, function);

        assertEquals(3, results.size());
        assertTrue(results.get(0).isSuccess());
        assertFalse(results.get(1).isSuccess());
        assertTrue(results.get(1).error() instanceof NumberFormatException);
        assertTrue(results.get(2).isSuccess());
        assertEquals(3, results.get(2).value());
    }

    @Test
    void processesConcurrentlyCorrectly() throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(3);
        try {
            List<String> inputs = List.of("10", "20", "30");
            TaskFunction<String, Integer> function = Integer::parseInt;

            List<TaskResult<Integer>> results = processor.processConcurrently(inputs, function, executor);

            assertEquals(3, results.size());
            assertEquals(10, results.get(0).value());
            assertEquals(20, results.get(1).value());
            assertEquals(30, results.get(2).value());
        } finally {
            executor.shutdown();
            executor.awaitTermination(5, TimeUnit.SECONDS);
        }
    }

    @Test
    void concurrentErrorDoesNotDestroyOtherResults() throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(3);
        try {
            List<String> inputs = List.of("1", "bad", "3");
            TaskFunction<String, Integer> function = Integer::parseInt;

            List<TaskResult<Integer>> results = processor.processConcurrently(inputs, function, executor);

            assertEquals(3, results.size());
            assertTrue(results.get(0).isSuccess());
            assertFalse(results.get(1).isSuccess());
            assertTrue(results.get(2).isSuccess());
        } finally {
            executor.shutdown();
            executor.awaitTermination(5, TimeUnit.SECONDS);
        }
    }

    @Test
    void orderIsPreserved() throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(5);
        try {
            List<String> inputs = List.of("1", "2", "3", "4", "5");
            TaskFunction<String, Integer> function = Integer::parseInt;

            List<TaskResult<Integer>> results = processor.processConcurrently(inputs, function, executor);

            assertEquals(1, results.get(0).value());
            assertEquals(2, results.get(1).value());
            assertEquals(3, results.get(2).value());
            assertEquals(4, results.get(3).value());
            assertEquals(5, results.get(4).value());
        } finally {
            executor.shutdown();
            executor.awaitTermination(5, TimeUnit.SECONDS);
        }
    }

    @Test
    void emptyInputReturnsEmptyList() throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(2);
        try {
            List<TaskResult<Integer>> results = processor.processConcurrently(
                    List.of(), Integer::parseInt, executor);
            assertTrue(results.isEmpty());
        } finally {
            executor.shutdown();
            executor.awaitTermination(5, TimeUnit.SECONDS);
        }
    }
}