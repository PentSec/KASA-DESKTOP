package com.tplink.hellotp.features.device.detail.zdevice.lock;

import com.tplink.hellotp.model.AppManager;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.lock.impl.LockDeviceState;
import com.tplinkra.iot.devices.lock.impl.LockState;
import com.tplinkra.iot.devices.lock.impl.SetLockStateRequest;
import com.tplinkra.iot.devices.lock.impl.SetLockStateResponse;

/* JADX INFO: compiled from: LockDetailPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends jd.a<b> implements com.tplink.hellotp.features.device.detail.zdevice.lock.a {

    /* JADX INFO: compiled from: LockDetailPresenter.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f14655c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f14656d;

        a(boolean z11, DeviceContext deviceContext) {
            this.f14655c = z11;
            this.f14656d = deviceContext;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (td0.c.c(iOTResponse, SetLockStateResponse.class)) {
                if (this.f14655c) {
                    c.this.H8(this.f14656d, LockState.DOOR_LOCK_ON);
                } else {
                    c.this.H8(this.f14656d, LockState.DOOR_LOCK_OFF);
                }
                if (c.this.C8()) {
                    ((b) c.this.B8()).U2(this.f14656d);
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getException() == null || !c.this.C8()) {
                return;
            }
            ((b) c.this.B8()).a(iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getMsg() == null || !c.this.C8()) {
                return;
            }
            ((b) c.this.B8()).a(iOTResponse.getMsg());
        }
    }

    public c(AppManager appManager, String str, zd0.a aVar) {
        super(appManager, str, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H8(DeviceContext deviceContext, LockState lockState) {
        LockDeviceState lockDeviceState = (LockDeviceState) td0.b.e((DeviceContextImpl) deviceContext, LockDeviceState.class);
        if (lockDeviceState != null) {
            lockDeviceState.setLockState(lockState);
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.zdevice.lock.a
    public void g2(boolean z11) {
        DeviceContext deviceContextZ = this.f79958b.z(this.f79959c);
        if (deviceContextZ == null) {
            return;
        }
        SetLockStateRequest setLockStateRequest = new SetLockStateRequest();
        if (z11) {
            setLockStateRequest.setLockState(LockState.DOOR_LOCK_ON);
        } else {
            setLockStateRequest.setLockState(LockState.DOOR_LOCK_OFF);
        }
        AbstractSmartDevice abstractSmartDeviceE8 = E8(deviceContextZ);
        if (abstractSmartDeviceE8 != null) {
            abstractSmartDeviceE8.invoke(td0.c.l(td0.c.i(this.f79960d, deviceContextZ), setLockStateRequest), new a(z11, deviceContextZ));
        } else if (C8()) {
            ((b) B8()).a("Can not resolve device");
        }
    }
}
