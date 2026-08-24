package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SleeplessNightsAnalysisTest {

    @Test
    void shouldNotCountNightWhenSleepCrossesMidnight() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 23, 0),
                        LocalDateTime.of(2025, 10, 2, 8, 0),
                        SleepQuality.GOOD
                )
        );

        SleeplessNightsAnalysis analysis =
                new SleeplessNightsAnalysis();

        SleepAnalysisResult<?> result =
                analysis.apply(sessions);

        assertEquals(0L, result.getValue());
    }

    @Test
    void shouldNotCountNightWhenSleepIsBetweenTwoAndFive() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 2, 0),
                        LocalDateTime.of(2025, 10, 2, 5, 0),
                        SleepQuality.NORMAL
                )
        );

        SleeplessNightsAnalysis analysis =
                new SleeplessNightsAnalysis();

        SleepAnalysisResult<?> result =
                analysis.apply(sessions);

        assertEquals(0L, result.getValue());
    }

    @Test
    void shouldCountNightWhenSleepStartsAfterSix() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 7, 0),
                        LocalDateTime.of(2025, 10, 2, 11, 0),
                        SleepQuality.NORMAL
                )
        );

        SleeplessNightsAnalysis analysis =
                new SleeplessNightsAnalysis();

        SleepAnalysisResult<?> result =
                analysis.apply(sessions);

        assertEquals(1L, result.getValue());
    }

    @Test
    void shouldCountSleeplessNightAcrossDifferentMonths() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 30, 23, 0),
                        LocalDateTime.of(2025, 10, 31, 5, 0),
                        SleepQuality.GOOD
                ),
                new SleepingSession(
                        LocalDateTime.of(2025, 11, 1, 23, 0),
                        LocalDateTime.of(2025, 11, 2, 5, 0),
                        SleepQuality.GOOD
                )
        );

        SleeplessNightsAnalysis analysis =
                new SleeplessNightsAnalysis();

        SleepAnalysisResult<?> result =
                analysis.apply(sessions);

        assertEquals(1L, result.getValue());
    }
}