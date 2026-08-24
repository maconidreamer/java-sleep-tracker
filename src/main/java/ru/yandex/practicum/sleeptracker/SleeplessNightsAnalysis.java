package ru.yandex.practicum.sleeptracker;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.function.Function;

public class SleeplessNightsAnalysis
        implements Function<List<SleepingSession>, SleepAnalysisResult<?>> {

    private static final LocalTime NIGHT_START = LocalTime.of(0, 0);
    private static final LocalTime NIGHT_END = LocalTime.of(6, 0);

    @Override
    public SleepAnalysisResult<Long> apply(List<SleepingSession> sessions) {

        if (sessions.isEmpty()) {
            return new SleepAnalysisResult<>(
                    "Количество бессонных ночей",
                    0L
            );
        }

        LocalDateTime logStart = sessions.get(0).getStart();
        LocalDateTime logEnd = sessions.get(sessions.size() - 1).getEnd();

        LocalDate firstNightDate;

        if (logStart.toLocalTime().isBefore(LocalTime.NOON)) {
            firstNightDate = logStart.toLocalDate();
        } else {
            firstNightDate = logStart.toLocalDate().plusDays(1);
        }

        LocalDate lastNightDate = logEnd.toLocalDate();

        if (firstNightDate.isAfter(lastNightDate)) {
            return new SleepAnalysisResult<>(
                    "Количество бессонных ночей",
                    0L
            );
        }

        long sleeplessNights = firstNightDate
                .datesUntil(lastNightDate.plusDays(1))
                .filter(nightDate -> !hasSleepDuringNight(nightDate, sessions))
                .count();

        return new SleepAnalysisResult<>(
                "Количество бессонных ночей",
                sleeplessNights
        );
    }

    private boolean hasSleepDuringNight(
            LocalDate nightDate,
            List<SleepingSession> sessions
    ) {
        LocalDateTime nightStart =
                LocalDateTime.of(nightDate, NIGHT_START);

        LocalDateTime nightEnd =
                LocalDateTime.of(nightDate, NIGHT_END);

        return sessions.stream()
                .anyMatch(session ->
                        session.getStart().isBefore(nightEnd)
                                && session.getEnd().isAfter(nightStart)
                );
    }
}