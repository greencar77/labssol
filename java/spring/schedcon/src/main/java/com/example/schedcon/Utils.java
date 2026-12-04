package com.example.schedcon;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Utils {

    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");

    public static void print(String line) {
        System.out.printf("%s:  %s%n", LocalTime.now().format(TIME_FORMAT), line);
    }

    public static void sleepForRandomDuration(long sleepMillis) {
        try {
            Thread.sleep(sleepMillis);
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Scheduled job sleep was interrupted", exception);
        }
    }
}
