/*
 * SPDX-FileCopyrightText: 2026 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.wrapper.view;

public class WindowManagerGlobal {
    private static final WindowManagerGlobal sInstance = new WindowManagerGlobal();

    private WindowManagerGlobal() {
    }

    public static WindowManagerGlobal getInstance() {
        return sInstance;
    }

    public void trimMemory(int level) {
        android.view.WindowManagerGlobal.getInstance().trimMemory(level);
    }
}
