/*
 * Copyright 2026 LumTok contributors
 * https://github.com/yyat0874-code/LumTok
 */
package app.morphe.extension.shared.settings;

import android.content.Context;

/**
 * Hands {@link EarlySwitch} the application a test chooses, for a test outside this package. In
 * the app it comes from ActivityThread, so the source stays package-private there.
 */
public final class EarlyApplication {
    private EarlyApplication() {
    }

    public static void set(Context application) {
        EarlySwitch.source = () -> application;
    }

    public static void reset() {
        EarlySwitch.resetForTests();
    }
}
