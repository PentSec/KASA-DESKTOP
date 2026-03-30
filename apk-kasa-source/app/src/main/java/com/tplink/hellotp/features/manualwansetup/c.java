package com.tplink.hellotp.features.manualwansetup;

import android.os.AsyncTask;
import androidx.annotation.Nullable;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.model.WanConnectionType;
import com.tplink.hellotp.util.r;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.router.impl.CloneWanMacRequest;
import com.tplinkra.iot.devices.router.impl.CloneWanMacResponse;
import com.tplinkra.iot.devices.router.impl.RouterDeviceState;
import com.tplinkra.iot.devices.router.impl.SetWANConfigRequest;
import com.tplinkra.iot.devices.router.impl.SetWANConfigResponse;

/* JADX INFO: compiled from: ManualWanSetupPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<bi.c> implements bi.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f18392e = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AppManager f18393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    DeviceContext f18394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    zd0.a f18395d;

    /* JADX INFO: compiled from: ManualWanSetupPresenter.java */
    class a extends AsyncTask<Void, Void, IOTResponse> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractSmartDevice f18396a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ IOTRequest f18397b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ IOTRequest f18398c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ b f18399d;

        a(AbstractSmartDevice abstractSmartDevice, IOTRequest iOTRequest, IOTRequest iOTRequest2, b bVar) {
            this.f18396a = abstractSmartDevice;
            this.f18397b = iOTRequest;
            this.f18398c = iOTRequest2;
            this.f18399d = bVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IOTResponse doInBackground(Void... voidArr) {
            IOTResponse iOTResponseInvoke = this.f18396a.invoke(this.f18397b);
            IOTResponse iOTResponseInvoke2 = this.f18396a.invoke(this.f18398c);
            if (!td0.c.c(iOTResponseInvoke, SetWANConfigResponse.class) || !td0.c.c(iOTResponseInvoke2, CloneWanMacResponse.class)) {
                return this.f18397b.clone(IOTResponseStatus.FAILED, "setup failed");
            }
            IOTResponse iOTResponseClone = this.f18397b.clone(IOTResponseStatus.SUCCESS, (Response) iOTResponseInvoke.getData());
            c cVar = c.this;
            cVar.F8(cVar.f18394c, this.f18399d.p());
            return iOTResponseClone;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(IOTResponse iOTResponse) {
            super.onPostExecute(iOTResponse);
            if (c.this.C8()) {
                if (IOTResponseStatus.SUCCESS == iOTResponse.getStatus()) {
                    c.this.B8().q2();
                } else {
                    c.this.B8().Rg();
                }
            }
        }
    }

    public c(DeviceContext deviceContext, zd0.a aVar, AppManager appManager) {
        this.f18394c = deviceContext;
        this.f18395d = aVar;
        this.f18393b = appManager;
    }

    @Nullable
    private AbstractSmartDevice E8() {
        try {
            return (AbstractSmartDevice) DeviceFactory.resolve(this.f18394c);
        } catch (UnknownDeviceException e11) {
            r.c(f18392e, "Can not resolve device", e11);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F8(DeviceContext deviceContext, WanConnectionType wanConnectionType) {
        RouterDeviceState routerDeviceState;
        com.tplinkra.iot.devices.router.impl.WanConnectionType wanConnectionTypeFromValue;
        if (wanConnectionType == null || (routerDeviceState = (RouterDeviceState) td0.b.e(deviceContext, RouterDeviceState.class)) == null || (wanConnectionTypeFromValue = com.tplinkra.iot.devices.router.impl.WanConnectionType.fromValue(wanConnectionType.getValue())) == null) {
            return;
        }
        routerDeviceState.setWanConnectionType(wanConnectionTypeFromValue);
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContext;
        deviceContextImpl.setDeviceState(routerDeviceState);
        this.f18393b.i0(deviceContextImpl);
    }

    @Override // bi.b
    public void t1(b bVar) {
        if (this.f18394c == null || bVar.b() == null || E8() == null) {
            return;
        }
        SetWANConfigRequest setWANConfigRequestB = bVar.b();
        CloneWanMacRequest cloneWanMacRequestA = bVar.a();
        AbstractSmartDevice abstractSmartDeviceE8 = E8();
        IOTContext iOTContextI = td0.c.i(this.f18395d, this.f18394c);
        new a(abstractSmartDeviceE8, IOTRequest.builder().withIotContext(iOTContextI).withRequest(setWANConfigRequestB).build(), IOTRequest.builder().withIotContext(iOTContextI).withRequest(cloneWanMacRequestA).build(), bVar).execute(new Void[0]);
    }
}
