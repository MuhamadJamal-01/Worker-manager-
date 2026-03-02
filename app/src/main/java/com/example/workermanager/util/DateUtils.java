package com.example.workermanager.util;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class DateUtils {
    public static String todayIso() {
        return new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(System.currentTimeMillis());
    }

    public static String[] monthRangeIso(int year, int month1to12) {
        Calendar c = Calendar.getInstance();
        c.set(Calendar.YEAR, year);
        c.set(Calendar.MONTH, month1to12 - 1);
        c.set(Calendar.DAY_OF_MONTH, 1);
        String start = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(c.getTime());

        c.add(Calendar.MONTH, 1);
        c.add(Calendar.DAY_OF_MONTH, -1);
        String end = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(c.getTime());

        return new String[]{start, end};
    }

    public static String monthName(int month1to12) {
        Calendar c = Calendar.getInstance();
        c.set(Calendar.MONTH, month1to12 - 1);
        return new SimpleDateFormat("MMMM", Locale.getDefault()).format(c.getTime());
    }
}
