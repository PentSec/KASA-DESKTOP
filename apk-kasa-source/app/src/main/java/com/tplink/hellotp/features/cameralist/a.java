package com.tplink.hellotp.features.cameralist;

import com.tplink.hellotp.features.device.d;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.CameraSwitchState;
import td0.b;

/* JADX INFO: compiled from: CameraListItemViewModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DeviceContext f12260a;

    a(DeviceContext deviceContext) {
        this.f12260a = deviceContext;
    }

    public String a() {
        DeviceContext deviceContext = this.f12260a;
        if (deviceContext == null) {
            return null;
        }
        return deviceContext.getDeviceAlias();
    }

    public DeviceContext b() {
        return this.f12260a;
    }

    public boolean c() {
        CameraDeviceState cameraDeviceState = (CameraDeviceState) b.e(this.f12260a, CameraDeviceState.class);
        return cameraDeviceState != null && ((cameraDeviceState.getSwitchState() != null && cameraDeviceState.getSwitchState() == CameraSwitchState.OFF) || cameraDeviceState.getSwitchState() == null);
    }

    public boolean d() {
        CameraDeviceState cameraDeviceState = (CameraDeviceState) b.e(this.f12260a, CameraDeviceState.class);
        if (cameraDeviceState != null) {
            return org.apache.commons.lang.b.d(cameraDeviceState.getUpdating());
        }
        return false;
    }

    public boolean e() {
        return !new d(this.f12260a).a();
    }

    public void f(DeviceContext deviceContext) {
        this.f12260a = deviceContext;
    }
}
