package edu.course.lab07;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import static org.junit.jupiter.api.Assertions.*;

class StreamBasicsTest {

    @Test
    void processesListWithoutMutatingOriginal() {
        List<String> original = new ArrayList<>(Arrays.asList("java", "", "git", "maven", "api"));
        List<String> copy = new ArrayList<>(original);

        List<String> result = original.stream()
                .filter(s -> !s.isEmpty())
                .map(String::toUpperCase)
                .sorted((a, b) -> {
                    if (a.length() != b.length()) {
                        return Integer.compare(a.length(), b.length());
                    }
                    return a.compareTo(b);
                })
                .collect(Collectors.toList());

        assertEquals(List.of("API", "GIT", "JAVA", "MAVEN"), result);
        assertEquals(copy, original);
    }
}