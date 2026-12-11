package com.oplus.osense.eventinfo;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;

/* loaded from: classes.dex */
public interface IOsenseEventCallback extends IInterface {
    String DESCRIPTOR = "com.oplus.osense.eventinfo.IOsenseEventCallback";

    void onEventSceneChanged(OsenseEventResult eventResult) throws RemoteException;

    void onTerminateStateChanged(int pid, int uid, boolean isRegister) throws RemoteException;

    void onRequestTerminate(int pid, String reason) throws RemoteException;

    void onProcessTerminate(String reason) throws RemoteException;

    public static class Default implements IOsenseEventCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override
        public void onEventSceneChanged(OsenseEventResult eventResult) throws RemoteException {
        }

        @Override
        public void onTerminateStateChanged(int pid, int uid, boolean isRegister) throws RemoteException {
        }

        @Override
        public void onRequestTerminate(int pid, String reason) throws RemoteException {
        }

        @Override
        public void onProcessTerminate(String reason) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements IOsenseEventCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
