package com.example.workermanager.util;

import android.content.Context;

public class Prefs {
    private static final String FILE = "wm_prefs";

    private static final String KEY_CURRENCY = "currency";
    private static final String KEY_DARK = "dark";
    private static final String KEY_USERNAME = "username";
    private static final String KEY_PASSWORD = "password";
    private static final String KEY_LOGGED_IN = "loggethis what are responsabled_in";

    public static void ensureDefaults(Context c) {
        var sp = c.getSharedPreferences(FILE, Context.MODE_PRIVATE);
        if (!sp.contains(KEY_USERNAME)) {
            sp.edit()
                    .putString(KEY_USERNAME, "admin")
                    .putString(KEY_PASSWORD, "1234")
                    .putString(KEY_CURRENCY, "IQD")
                    .putBoolean(KEY_DARK, false)
                    .putBoolean(KEY_LOGGED_IN, false)
                    .apply();
        }
    }

    public static String getCurrency(Context c) {
        return c.getSharedPreferences(FILE, Context.MODE_PRIVATE).getString(KEY_CURRENCY, "IQD");
    }

    public static void setCurrency(Context c, String currency) {
        c.getSharedPreferences(FILE, Context.MODE_PRIVATE).edit().putString(KEY_CURRENCY, currency).apply();
    }

    public static boolean isDark(Context c) {
        return c.getSharedPreferences(FILE, Context.MODE_PRIVATE).getBoolean(KEY_DARK, false);
    }

    public static void setDark(Context c, boolean dark) {
        c.getSharedPreferences(FILE, Context.MODE_PRIVATE).edit().putBoolean(KEY_DARK, dark).apply();
    }

    public static String getUsername(Context c) {
        return c.getSharedPreferences(FILE, Context.MODE_PRIVATE).getString(KEY_USERNAME, "admin");
    }

    public static String getPassword(Context c) {
        return c.getSharedPreferences(FILE, Context.MODE_PRIVATE).getString(KEY_PASSWORD, "1234");
    }

    public static void changePassword(Context c, String newPass) {
        c.getSharedPreferences(FILE, Context.MODE_PRIVATE).edit().putString(KEY_PASSWORD, newPass).apply();
    }

    public static boolean isLoggedIn(Context c) {
        return c.getSharedPreferences(FILE, Context.MODE_PRIVATE).getBoolean(KEY_LOGGED_IN, false);
    }

    public static void setLoggedIn(Context c, boolean loggedIn) {
        c.getSharedPreferences(FILE, Context.MODE_PRIVATE).edit().putBoolean(KEY_LOGGED_IN, loggedIn).apply();
    }
}
