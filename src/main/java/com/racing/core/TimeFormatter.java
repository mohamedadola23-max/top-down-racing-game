package com.racing.core;

import java.util.Locale;

// Member 1 - Commit 3: add GameLoop and TimeFormatter
/**
 * Turns seconds into a "m:ss.cc" string, e.g. 75.5 -> "1:15.50".
 */
public final class TimeFormatter {

    private TimeFormatter() {
    }

    public static String format(double seconds) {
        if (seconds < 0) {
            seconds = 0;
        }
        int minutes = (int) (seconds / 60);
        double rest = seconds - minutes * 60;
        return String.format(Locale.US, "%d:%05.2f", minutes, rest);
    }
}
