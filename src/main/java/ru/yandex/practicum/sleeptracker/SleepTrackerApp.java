package ru.yandex.practicum.sleeptracker;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SleepTrackerApp {

    private static final DateTimeFormatter DATE_TIME_FORMATTER =
            DateTimeFormatter.ofPattern("dd.MM.yy HH:mm");

    public static void main(String[] args) throws IOException {

        if (args.length == 0) {
            System.out.println("Укажите путь к файлу с данными о сне.");
            return;
        }

        String filePath = args[0];

        List<SleepingSession> sessions = readSessions(filePath);

        List<Function<List<SleepingSession>, SleepAnalysisResult<?>>> analyses =
                List.of(
                        new SessionCountAnalysis(),
                        new MinDurationAnalysis(),
                        new MaxDurationAnalysis(),
                        new AverageDurationAnalysis(),
                        new BadQualityAnalysis(),
                        new SleeplessNightsAnalysis(),
                        new ChronotypeAnalysis()
                );

        analyses.stream()
                .map(analysis -> analysis.apply(sessions))
                .forEach(System.out::println);
    }

    public static List<SleepingSession> readSessions(String filePath)
            throws IOException {

        try (Stream<String> lines = Files.lines(Path.of(filePath))) {
            return lines
                    .map(SleepTrackerApp::parseSession)
                    .collect(Collectors.toList());
        }
    }

    private static SleepingSession parseSession(String line) {
        String[] parts = line.split(";");

        LocalDateTime start =
                LocalDateTime.parse(parts[0], DATE_TIME_FORMATTER);

        LocalDateTime end =
                LocalDateTime.parse(parts[1], DATE_TIME_FORMATTER);

        SleepQuality quality =
                SleepQuality.valueOf(parts[2]);

        return new SleepingSession(
                start,
                end,
                quality
        );
    }
}