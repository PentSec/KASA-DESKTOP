package gj;

import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: compiled from: CameraHubChildSetupHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static boolean a(DeviceContext deviceContext) {
        return (org.apache.commons.lang.b.d(deviceContext.isRemote()) && org.apache.commons.lang.b.d(deviceContext.isLocal())) ? false : true;
    }
}
