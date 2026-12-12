/*
 * SPDX-FileCopyrightText: 2026 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.wrapper.provider;

import android.content.ContentResolver;

public class Settings {
    public static class System {
        public static int getIntForUser(ContentResolver cr, String name, int def, int userId) {
            return android.provider.Settings.System.getIntForUser(cr, name, def, userId);
        }

        public static int getIntForUser(ContentResolver cr, String name, int userId)
                throws android.provider.Settings.SettingNotFoundException {
            return android.provider.Settings.System.getIntForUser(cr, name, userId);
        }
    }

    public static class Secure {
        public static int getIntForUser(ContentResolver cr, String name, int def, int userId) {
            return android.provider.Settings.Secure.getIntForUser(cr, name, def, userId);
        }

        public static int getIntForUser(ContentResolver cr, String name, int userId)
                throws android.provider.Settings.SettingNotFoundException {
            return android.provider.Settings.Secure.getIntForUser(cr, name, userId);
        }
    }
}
