package com.notification.engine.util;

import java.time.LocalTime;

public class QuietHoursUtil {

    public static boolean isQuietHours() {

        LocalTime currentTime =
                LocalTime.now();

        LocalTime startTime =
                LocalTime.of(22, 0);

        LocalTime endTime =
                LocalTime.of(7, 0);

        return currentTime.isAfter(startTime)
                || currentTime.isBefore(endTime);
    }
}