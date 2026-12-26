/*
 * Copyright 2026 LumTok contributors
 * https://github.com/yyat0874-code/LumTok
 */
package com.ss.android.ugc.aweme.compliance.api.services.teenmode;

import com.ss.android.ugc.aweme.compliance.api.model.UserDetailsInfoBean;

/** Stands in for TikTok's protection service: one method hands out the saved user details. */
public interface IProtectionService {
    UserDetailsInfoBean details();

    boolean sleepHourEnabled();
}
