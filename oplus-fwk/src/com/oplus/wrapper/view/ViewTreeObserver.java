/*
 * SPDX-FileCopyrightText: 2026 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.wrapper.view;

import android.graphics.Region;
import java.util.IdentityHashMap;
import java.util.Map;

public class ViewTreeObserver {
    private final android.view.ViewTreeObserver mObserver;
    private final Map<OnComputeInternalInsetsListener, android.view.ViewTreeObserver.OnComputeInternalInsetsListener>
            mInternalInsetsListeners = new IdentityHashMap<>();

    public ViewTreeObserver(android.view.ViewTreeObserver observer) {
        mObserver = observer;
    }

    public void addOnComputeInternalInsetsListener(OnComputeInternalInsetsListener listener) {
        if (mObserver == null || listener == null) {
            return;
        }
        android.view.ViewTreeObserver.OnComputeInternalInsetsListener platformListener;
        synchronized (mInternalInsetsListeners) {
            if (mInternalInsetsListeners.containsKey(listener)) {
                return;
            }
            platformListener = inoutInfo -> listener.onComputeInternalInsets(new InternalInsetsInfo(inoutInfo));
            mInternalInsetsListeners.put(listener, platformListener);
        }
        mObserver.addOnComputeInternalInsetsListener(platformListener);
    }

    public void removeOnComputeInternalInsetsListener(OnComputeInternalInsetsListener listener) {
        if (mObserver == null || listener == null) {
            return;
        }
        android.view.ViewTreeObserver.OnComputeInternalInsetsListener platformListener;
        synchronized (mInternalInsetsListeners) {
            platformListener = mInternalInsetsListeners.remove(listener);
        }
        if (platformListener != null) {
            mObserver.removeOnComputeInternalInsetsListener(platformListener);
        }
    }

    public interface OnComputeInternalInsetsListener {
        void onComputeInternalInsets(InternalInsetsInfo inoutInfo);
    }

    public static final class InternalInsetsInfo {
        public static final int TOUCHABLE_INSETS_REGION =
                android.view.ViewTreeObserver.InternalInsetsInfo.TOUCHABLE_INSETS_REGION;

        private final android.view.ViewTreeObserver.InternalInsetsInfo mInfo;

        public InternalInsetsInfo(android.view.ViewTreeObserver.InternalInsetsInfo info) {
            mInfo = info;
        }

        public Region getTouchableRegion() {
            return mInfo != null ? mInfo.touchableRegion : null;
        }

        public void setTouchableInsets(int val) {
            if (mInfo != null) {
                mInfo.setTouchableInsets(val);
            }
        }
    }
}
