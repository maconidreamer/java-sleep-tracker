package ru.yandex.practicum.sleeptracker;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.function.Function;

public class ChronotypeAnalysis
        implements Function<List<SleepingSession>, SleepAnalysisResult<?>> {

    private static final LocalTime NIGHT_END = LocalTime.of(6, 0);

    private static final LocalTime OWL_SLEEP_TIME = LocalTime.of(23, 0);
    private static final LocalTime OWL_WAKE_TIME = LocalTime.of(9, 0);

    private static final LocalTime LARK_SLEEP_TIME = LocalTime.of(22, 0);
    private static final LocalTime LARK_WAKE_TIME = LocalTime.of(7, 0);

    @Override
    public SleepAnalysisResult<String> apply(List<SleepingSession> sessions) {

        long owlCount = sessions.stream()
                .filter(this::isNightSession)
                .filter(this::isOwl)
                .count();

        long larkCount = sessions.stream()
                .filter(this::isNightSession)
                .filter(this::isLark)
                .count();

        long pigeonCount = sessions.stream()
                .filter(this::isNightSession)
                .filter(session -> !isOwl(session) && !isLark(session))
                .count();

        String chronotype;

        if (owlCount > larkCount && owlCount > pigeonCount) {
            chronotype = "Сова";
        } else if (larkCount > owlCount && larkCount > pigeonCount) {
            chronotype = "Жаворонок";
        } else {
            chronotype = "Голубь";
        }

        return new SleepAnalysisResult<>(
                "Хронотип пользователя",
                chronotype
        );
    }

    private boolean isOwl(SleepingSession session) {
        LocalTime sleepTime = session.getStart().toLocalTime();
        LocalTime wakeTime = session.getEnd().toLocalTime();

        return sleepTime.isAfter(OWL_SLEEP_TIME)
                && wakeTime.isAfter(OWL_WAKE_TIME);
    }

    private boolean isLark(SleepingSession session) {
        LocalTime sleepTime = session.getStart().toLocalTime();
        LocalTime wakeTime = session.getEnd().toLocalTime();

        return sleepTime.isBefore(LARK_SLEEP_TIME)
                && wakeTime.isBefore(LARK_WAKE_TIME);
    }

    private boolean isNightSession(SleepingSession session) {
        LocalDate firstDate = session.getStart().toLocalDate();
        LocalDate lastDate = session.getEnd().toLocalDate();

        return firstDate
                .datesUntil(lastDate.plusDays(1))
                .anyMatch(date -> overlapsNightInterval(session, date));
    }

    private boolean overlapsNightInterval(
            SleepingSession session,
            LocalDate date
    ) {
        LocalDateTime nightStart = date.atStartOfDay();
        LocalDateTime nightEnd = LocalDateTime.of(date, NIGHT_END);

        return session.getStart().isBefore(nightEnd)
                && session.getEnd().isAfter(nightStart);
    }
}
