package com.oplus.hardware.camera2;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import java.util.Objects;

public interface OplusCaptureResult {
    String getCameraId();
    CaptureRequest getCaptureRequest();
    CaptureResult getCaptureResult();
    long getFrameNumber();
    int getResultType();
    long getTimestamp();
    <T> T get(CaptureResult.Key<T> key);
    boolean isCloseable();
    boolean isClosed();
    boolean isPreviewResult();
    CloseHandle addResultRefCount(String tag);

    public @interface CaptureResultType {
        int CAPTURE_RESULT = 1;
        int PREVIEW_RESULT = 0;
    }

    public static final class CloseHandle {
        public static final CloseHandle INVALID = new CloseHandle();

        private volatile boolean mIsValid = false;
        private volatile String mReason = "";
        private volatile OplusCaptureResult mOPlusCaptureResult = null;
        private volatile OplusCaptureResultManager mOplusResultManager = null;

        public CloseHandle() {
        }

        public CloseHandle(OplusCaptureResultManager manager, OplusCaptureResult result, String tag) {
            init(manager, result, tag);
        }

        public synchronized void init(OplusCaptureResultManager manager, OplusCaptureResult result, String tag) {
            mOPlusCaptureResult = result;
            mOplusResultManager = manager;
            mReason = tag;
            mIsValid = true;
        }

        public synchronized void reset() {
            mOPlusCaptureResult = null;
            mOplusResultManager = null;
            mReason = "";
            mIsValid = false;
        }

        public static boolean isValid(CloseHandle handle) {
            if (handle == null) {
                return false;
            }
            return handle.mIsValid && handle.mOPlusCaptureResult != null;
        }

        public static void a(CloseHandle handle, OplusCaptureResultManager manager) {
            if (manager != null) {
                manager.reduceResultRefCount(handle);
            }
        }

        public static CloseHandle close(CloseHandle handle) {
            if (isValid(handle)) {
                handle.onClose();
            }
            return INVALID;
        }

        public OplusCaptureResult getOPlusCaptureResult() {
            return mOPlusCaptureResult;
        }

        public OplusCaptureResultManager getOplusResultManager() {
            return mOplusResultManager;
        }

        public String getReason() {
            return mReason;
        }

        protected void onClose() {
            OplusCaptureResultManager manager = mOplusResultManager;
            if (manager != null) {
                manager.reduceResultRefCount(this);
            }
        }

        public static void lambda$onClose$0(OplusCaptureResultManager manager) {
        }

        @Override
        public boolean equals(Object other) {
            return Objects.hash(this) == Objects.hash(other);
        }

        @Override
        public int hashCode() {
            return super.hashCode();
        }
    }
}
