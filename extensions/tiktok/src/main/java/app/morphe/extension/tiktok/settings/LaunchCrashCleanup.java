/*
 * Copyright 2026 LumTok contributors
 * https://github.com/yyat0874-code/LumTok
 */
package app.morphe.extension.tiktok.settings;

import app.morphe.extension.shared.settings.Setting;
import app.morphe.extension.tiktok.featuregatelab.FeatureGateLabStore;
import app.morphe.extension.tiktok.privacy.DeviceIdentity;
import app.morphe.extension.tiktok.settings.preference.ReleaseNotes;

import java.util.Arrays;

/**
 * TikTok's own recovery from crashes at launch. On the third launch crash in a row it deletes
 * every preferences file whose name isn't on its keep-list, and LumTok's weren't on it: a crash
 * loop erased every setting, the Lab's rules and the Calm feed undo one start before LumTok's
 * safe mode could pause anything.
 *
 * <p>This runs where TikTok builds that list, which can be inside its crash handler and before
 * LumTok has a context, so it touches nothing but the array it is given. The names are
 * compile-time constants, and reading them loads none of the classes they come from.
 */
public final class LaunchCrashCleanup {
    /** Every preferences file LumTok writes. A new one belongs here as well. */
    static final String[] LUMTOK_FILES = {
            Setting.PREFERENCES_NAME,
            FeatureGateLabStore.PREFS_NAME,
            CalmFeedPreset.PREFERENCES,
            ReleaseNotes.PREFS_NAME,
            DeviceIdentity.PREFERENCES,
    };

    private LaunchCrashCleanup() {
    }

    /** TikTok's keep-list with LumTok's files after it. */
    public static String[] keepLumTokFiles(String[] kept) {
        if (kept == null) return LUMTOK_FILES.clone();
        String[] joined = Arrays.copyOf(kept, kept.length + LUMTOK_FILES.length);
        System.arraycopy(LUMTOK_FILES, 0, joined, kept.length, LUMTOK_FILES.length);
        return joined;
    }
}
