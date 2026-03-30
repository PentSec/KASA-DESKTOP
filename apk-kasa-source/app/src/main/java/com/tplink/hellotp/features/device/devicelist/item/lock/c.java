package com.tplink.hellotp.features.device.devicelist.item.lock;

import android.util.Log;
import com.tplink.hellotp.discovery.d;
import com.tplink.hellotp.features.device.devicelist.DeviceListItemViewModel;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.lock.impl.LockDeviceState;
import com.tplinkra.iot.devices.lock.impl.LockState;
import com.tplinkra.iot.devices.lock.impl.SetLockStateRequest;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import com.tplinkra.iot.factory.ContextFactory;

/* JADX INFO: compiled from: LockListItemPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
class c extends com.tplink.hellotp.ui.mvp.a<com.tplink.hellotp.features.device.devicelist.item.lock.b> implements com.tplink.hellotp.features.device.devicelist.item.lock.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f15106d = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zd0.a f15107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f15108c;

    /* JADX INFO: compiled from: LockListItemPresenter.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceListItemViewModel f15109c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f15110d;

        a(DeviceListItemViewModel deviceListItemViewModel, boolean z11) {
            this.f15109c = deviceListItemViewModel;
            this.f15110d = z11;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a(c.f15106d, "successfully completed unlock/lock control");
            c.this.K8(this.f15109c, this.f15110d);
            if (c.this.C8()) {
                c.this.B8().setLockButtonView(this.f15110d, this.f15109c.a(), false);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f15106d, Log.getStackTraceString(iOTResponse.getException()));
            if (c.this.C8()) {
                c.this.B8().q(iOTResponse);
                boolean zA = this.f15109c.a();
                c.this.B8().setLockButtonView(c.this.J8(this.f15109c), zA, false);
            }
            c.this.I8();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f15106d, "failed to control unlock/lock");
            if (c.this.C8()) {
                c.this.B8().q(iOTResponse);
                boolean zA = this.f15109c.a();
                c.this.B8().setLockButtonView(c.this.J8(this.f15109c), zA, false);
            }
            c.this.I8();
        }
    }

    /* JADX INFO: compiled from: LockListItemPresenter.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.f15108c.o();
        }
    }

    c(zd0.a aVar, d dVar) {
        this.f15107b = aVar;
        this.f15108c = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I8() {
        new Thread(new b()).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean J8(DeviceListItemViewModel deviceListItemViewModel) {
        LockDeviceState lockDeviceState = (LockDeviceState) deviceListItemViewModel.c().getDeviceState();
        return (lockDeviceState == null || lockDeviceState.getLockState() == null || lockDeviceState.getLockState() != LockState.DOOR_LOCK_ON) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K8(DeviceListItemViewModel deviceListItemViewModel, boolean z11) {
        DeviceContext deviceContextC = deviceListItemViewModel.c();
        ((LockDeviceState) deviceContextC.getDeviceState()).setLockState(z11 ? LockState.DOOR_LOCK_ON : LockState.DOOR_LOCK_OFF);
        deviceListItemViewModel.k(deviceContextC);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.lock.a
    public void L2(DeviceListItemViewModel deviceListItemViewModel, boolean z11) {
        AbstractSmartDevice abstractSmartDevice;
        SetLockStateRequest setLockStateRequest = new SetLockStateRequest();
        setLockStateRequest.setLockState(z11 ? LockState.DOOR_LOCK_ON : LockState.DOOR_LOCK_OFF);
        DeviceContext deviceContextC = deviceListItemViewModel.c();
        IOTRequest iOTRequest = new IOTRequest(ContextFactory.b(td0.c.o(this.f15107b), deviceContextC), setLockStateRequest);
        try {
            abstractSmartDevice = (AbstractSmartDevice) DeviceFactory.resolve(deviceContextC.getDeviceType(), DiscoveryUtils.a(deviceContextC.getModel(), deviceContextC.getHardwareVersion()));
        } catch (UnknownDeviceException e11) {
            r.b(f15106d, Log.getStackTraceString(e11));
            abstractSmartDevice = null;
        }
        if (abstractSmartDevice != null) {
            abstractSmartDevice.invoke(iOTRequest, new a(deviceListItemViewModel, z11));
        }
    }
}
