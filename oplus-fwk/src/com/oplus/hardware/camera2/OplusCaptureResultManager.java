package com.oplus.hardware.camera2;

import android.hardware.camera2.CaptureResult;

public class OplusCaptureResultManager {
    public OplusCaptureResult.CloseHandle addResultRefCount(OplusCaptureResult result, String tag) {
        return OplusCaptureResult.CloseHandle.INVALID;
    }

    public void reduceResultRefCount(OplusCaptureResult.CloseHandle handle) {
    }

    public OplusCaptureResult obtainOplusCaptureResult(CaptureResult result, int sequenceId, long frameNumber) {
        return null;
    }

    public void removeOplusCaptureResult(OplusCaptureResult result) {
    }

    public void clearOplusCaptureResults() {
    }
}
