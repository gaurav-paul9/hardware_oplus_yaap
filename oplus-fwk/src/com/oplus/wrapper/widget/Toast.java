/*
 * SPDX-FileCopyrightText: 2026 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.wrapper.widget;

import android.view.WindowManager;

public class Toast {
    private final android.widget.Toast mToast;

    public Toast(android.widget.Toast toast) {
        mToast = toast;
    }

    public WindowManager.LayoutParams getWindowParams() {
        return mToast != null ? mToast.getWindowParams() : null;
    }
}
