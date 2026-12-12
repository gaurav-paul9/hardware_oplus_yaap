package android.view;

import java.util.Collections;
import java.util.List;

public class OplusWindowManager {

    public OplusWindowManager() {}

    public void requestKeyguard(String command) {}

    // OplusCamera CameraPreviewAnimator -> DisplayUtil calls this; missing -> NoSuchMethodError
    // crash. Stub per dodge oplus-fwk parity.
    public boolean setPreferredDisplayMode(int mode) { return false; }

    public List<Object> getAllVisibleWindowInfo() {
        return Collections.emptyList();
    }
}
