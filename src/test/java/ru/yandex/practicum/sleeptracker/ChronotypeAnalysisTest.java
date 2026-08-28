package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ChronotypeAnalysisTest {

    @Test
    void shouldDetectOwl() {
        List<SleepingSession> sessions = List.of(
                createSession(
                        2025, 10, 1, 23, 30,
                        2025, 10, 2, 10, 0
                ),
                createSession(
                        2025, 10, 2, 23, 45,
                        2025, 10, 3, 9, 30
                ),
                createSession(
                        2025, 10, 3, 22, 30,
                        2025, 10, 4, 8, 0
                )
        );

        ChronotypeAnalysis analysis = new ChronotypeAnalysis();

        SleepAnalysisResult<?> result = analysis.apply(sessions);

        assertEquals("Сова", result.getValue());
    }

    @Test
    void shouldDetectLark() {
        List<SleepingSession> sessions = List.of(
                createSession(
                        2025, 10, 1, 21, 0,
                        2025, 10, 2, 6, 0
                ),
                createSession(
                        2025, 10, 2, 21, 30,
                        2025, 10, 3, 6, 30
                ),
                createSession(
                        2025, 10, 3, 22, 30,
                        2025, 10, 4, 8, 0
                )
        );

        ChronotypeAnalysis analysis = new ChronotypeAnalysis();

        SleepAnalysisResult<?> result = analysis.apply(sessions);

        assertEquals("Жаворонок", result.getValue());
    }

    @Test
    void shouldDetectPigeon() {
        List<SleepingSession> sessions = List.of(
                createSession(
                        2025, 10, 1, 22, 30,
                        2025, 10, 2, 8, 0
                ),
                createSession(
                        2025, 10, 2, 23, 0,
                        2025, 10, 3, 8, 30
                )
        );

        ChronotypeAnalysis analysis = new ChronotypeAnalysis();

        SleepAnalysisResult<?> result = analysis.apply(sessions);

        assertEquals("Голубь", result.getValue());
    }

    @Test
    void shouldReturnPigeonWhenTypesAreEqual() {
        List<SleepingSession> sessions = List.of(
                createSession(
                        2025, 10, 1, 23, 30,
                        2025, 10, 2, 10, 0
                ),
                createSession(
                        2025, 10, 2, 21, 0,
                        2025, 10, 3, 6, 0
                )
        );

        ChronotypeAnalysis analysis = new ChronotypeAnalysis();

        SleepAnalysisResult<?> result = analysis.apply(sessions);

        assertEquals("Голубь", result.getValue());
    }

    @Test
    void shouldIgnoreDaytimeSessions() {
        List<SleepingSession> sessions = List.of(
                createSession(
                        2025, 10, 1, 23, 30,
                        2025, 10, 2, 10, 0
                ),
                createSession(
                        2025, 10, 2, 23, 40,
                        2025, 10, 3, 9, 30
                ),
                createSession(
                        2025, 10, 3, 14, 0,
                        2025, 10, 3, 16, 0
                ),
                createSession(
                        2025, 10, 4, 15, 0,
                        2025, 10, 4, 17, 0
                )
        );

        ChronotypeAnalysis analysis = new ChronotypeAnalysis();

        SleepAnalysisResult<?> result = analysis.apply(sessions);

        assertEquals("Сова", result.getValue());
    }

    private SleepingSession createSession(
            int startYear,
            int startMonth,
            int startDay,
            int startHour,
            int startMinute,
            int endYear,
            int endMonth,
            int endDay,
            int endHour,
            int endMinute
    ) {
        return new SleepingSession(
                LocalDateTime.of(
                        startYear,
                        startMonth,
                        startDay,
                        startHour,
                        startMinute
                ),
                LocalDateTime.of(
                        endYear,
                        endMonth,
                        endDay,
                        endHour,
                        endMinute
                ),
                SleepQuality.NORMAL
        );
    }
}