package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AverageDurationAnalysisTest {

    @Test
    void shouldCalculateAverageDuration() {
        List<SleepingSession> sessions = List.of(
                createSession(22, 0, 23, 0),
                createSession(22, 0, 0, 0)
        );

        AverageDurationAnalysis analysis = new AverageDurationAnalysis();

        SleepAnalysisResult<?> result = analysis.apply(sessions);

        assertEquals(90.0, result.getValue());
    }

    @Test
    void shouldReturnZeroForEmptyList() {
        AverageDurationAnalysis analysis = new AverageDurationAnalysis();

        SleepAnalysisResult<?> result = analysis.apply(List.of());

        assertEquals(0.0, result.getValue());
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