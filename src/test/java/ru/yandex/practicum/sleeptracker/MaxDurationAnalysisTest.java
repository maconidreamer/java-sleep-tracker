package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MaxDurationAnalysisTest {

    @Test
    void shouldFindMaximumDuration() {
        List<SleepingSession> sessions = List.of(
                createSession(22, 0, 23, 0),
                createSession(22, 0, 22, 30),
                createSession(22, 0, 0, 0)
        );

        MaxDurationAnalysis analysis = new MaxDurationAnalysis();

        SleepAnalysisResult<?> result = analysis.apply(sessions);

        assertEquals(120L, result.getValue());
    }

    @Test
    void shouldReturnZeroForEmptyList() {
        MaxDurationAnalysis analysis = new MaxDurationAnalysis();

        SleepAnalysisResult<?> result = analysis.apply(List.of());

        assertEquals(0L, result.getValue());
    }

    private SleepingSession createSession(
            int startHour,
            int startMinute,
            int endHour,
            int endMinute
    ) {
        LocalDateTime start =
                LocalDateTime.of(2025, 10, 1, startHour, startMinute);

        LocalDateTime end =
                LocalDateTime.of(2025, 10, 1, endHour, endMinute);

        if (!end.isAfter(start)) {
            end = end.plusDays(1);
        }

        return new SleepingSession(
                start,
                end,
                SleepQuality.NORMAL
        );
    }
}