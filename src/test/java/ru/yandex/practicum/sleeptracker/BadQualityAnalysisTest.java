package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BadQualityAnalysisTest {

    @Test
    void shouldCountBadSessions() {
        List<SleepingSession> sessions = List.of(
                createSession(SleepQuality.GOOD),
                createSession(SleepQuality.BAD),
                createSession(SleepQuality.NORMAL),
                createSession(SleepQuality.BAD)
        );

        BadQualityAnalysis analysis = new BadQualityAnalysis();

        SleepAnalysisResult<?> result = analysis.apply(sessions);

        assertEquals(2L, result.getValue());
    }

    @Test
    void shouldReturnZeroWhenThereAreNoBadSessions() {
        List<SleepingSession> sessions = List.of(
                createSession(SleepQuality.GOOD),
                createSession(SleepQuality.NORMAL)
        );

        BadQualityAnalysis analysis = new BadQualityAnalysis();

        SleepAnalysisResult<?> result = analysis.apply(sessions);

        assertEquals(0L, result.getValue());
    }

    private SleepingSession createSession(SleepQuality quality) {
        return new SleepingSession(
                LocalDateTime.of(2025, 10, 1, 22, 0),
                LocalDateTime.of(2025, 10, 2, 6, 0),
                quality
        );
    }
}