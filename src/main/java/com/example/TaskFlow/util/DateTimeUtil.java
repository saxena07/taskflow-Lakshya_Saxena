package com.example.TaskFlow.util;

public final class DateTimeUtil {

    public static long getCurrentEpochSeconds() {
        return System.currentTimeMillis() / 1000;
    }
}
