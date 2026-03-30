package e20;

import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.CameraSwitchState;

/* JADX INFO: compiled from: KasaCameraUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class d {
    public static boolean a(DeviceContext deviceContext) {
        CameraDeviceState cameraDeviceState = (CameraDeviceState) b.b(deviceContext, CameraDeviceState.class);
        return cameraDeviceState != null && (cameraDeviceState.getSwitchState() == null || cameraDeviceState.getSwitchState() == CameraSwitchState.OFF);
    }
}
