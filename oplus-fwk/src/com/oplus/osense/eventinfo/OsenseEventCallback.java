package com.oplus.osense.eventinfo;

public class OsenseEventCallback extends IOsenseEventCallback.Stub {
    @Override
    public void onEventSceneChanged(OsenseEventResult eventResult) {
    }

    @Override
    public void onTerminateStateChanged(int pid, int uid, boolean isRegister) {
    }

    @Override
    public void onRequestTerminate(int pid, String reason) {
    }

    @Override
    public void onProcessTerminate(String reason) {
    }
}
