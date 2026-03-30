package xg;

import android.util.Log;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.GetSupHoldOnRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.GetSupHoldOnResponse;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SetSupHoldOnRequest;

/* JADX INFO: compiled from: SwitchHoldOnPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<xg.b> implements xg.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f92741d = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f92742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceContext f92743c;

    /* JADX INFO: compiled from: SwitchHoldOnPresenter.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            GetSupHoldOnResponse getSupHoldOnResponse;
            if (td0.c.c(iOTResponse, GetSupHoldOnResponse.class) && (getSupHoldOnResponse = (GetSupHoldOnResponse) iOTResponse.getData()) != null && c.this.C8()) {
                Integer supHoldOn = getSupHoldOnResponse.getSupHoldOn();
                Integer hoTime = getSupHoldOnResponse.getHoTime();
                if (c.this.B8() != null) {
                    c.this.B8().Pa(supHoldOn, hoTime);
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            Log.e(c.f92741d, "onFailed: " + iOTResponse.getException().getMessage());
            if (c.this.B8() != null) {
                c.this.B8().i();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            Log.e(c.f92741d, "onFailed: " + iOTResponse.getMsg());
            if (c.this.B8() != null) {
                c.this.B8().i();
            }
        }
    }

    /* JADX INFO: compiled from: SwitchHoldOnPresenter.java */
    class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (c.this.B8() != null) {
                c.this.B8().wa();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            Log.e(c.f92741d, "onFailed: " + iOTResponse.getException().getMessage());
            if (c.this.B8() != null) {
                c.this.B8().i();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            Log.e(c.f92741d, "onFailed: " + iOTResponse.getMsg());
            if (c.this.B8() != null) {
                c.this.B8().i();
            }
        }
    }

    public c(zd0.a aVar, DeviceContext deviceContext) {
        this.f92742b = aVar;
        this.f92743c = deviceContext;
    }

    @Override // xg.a
    public void M2(Integer num, Integer num2) {
        SmartDevice smartDeviceResolve;
        IOTContext iOTContextI = td0.c.i(this.f92742b, this.f92743c);
        SetSupHoldOnRequest setSupHoldOnRequest = new SetSupHoldOnRequest();
        setSupHoldOnRequest.setHoldOnConfig(num, num2);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextI).withRequest(setSupHoldOnRequest).build();
        try {
            smartDeviceResolve = DeviceFactory.resolve(iOTRequestBuild, this.f92743c);
        } catch (UnknownDeviceException e11) {
            Log.e(f92741d, Log.getStackTraceString(e11));
            smartDeviceResolve = null;
        }
        if (smartDeviceResolve == null) {
            Log.e(f92741d, "Could not resolve smart device");
        } else {
            smartDeviceResolve.invoke(iOTRequestBuild, new b());
        }
    }

    @Override // xg.a
    public void q1() {
        SmartDevice smartDeviceResolve;
        IOTContext iOTContextI = td0.c.i(this.f92742b, this.f92743c);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextI).withRequest(new GetSupHoldOnRequest()).build();
        try {
            smartDeviceResolve = DeviceFactory.resolve(iOTRequestBuild, this.f92743c);
        } catch (UnknownDeviceException e11) {
            Log.e(f92741d, Log.getStackTraceString(e11));
            smartDeviceResolve = null;
        }
        if (smartDeviceResolve == null) {
            Log.e(f92741d, "Could not resolve smart device");
        } else {
            smartDeviceResolve.invoke(iOTRequestBuild, new a());
        }
    }
}
