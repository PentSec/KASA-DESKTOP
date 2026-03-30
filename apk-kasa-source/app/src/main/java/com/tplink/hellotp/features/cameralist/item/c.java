package com.tplink.hellotp.features.cameralist.item;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.impl.CameraGetSystemInfoResponse;
import com.tplinkra.iot.devices.common.GetSystemInfoRequest;
import com.tplinkra.iot.devices.common.GetSystemInfoResponse;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import com.tplinkra.iot.factory.ContextFactory;
import li.d;

/* JADX INFO: compiled from: CameraListItemPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<com.tplink.hellotp.features.cameralist.item.b> implements com.tplink.hellotp.features.cameralist.item.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f12283i = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceContext f12284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private UserContext f12285c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private li.c f12288f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private d f12289g = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Handler f12286d = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f12287e = false;

    /* JADX INFO: compiled from: CameraListItemPresenter.java */
    class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.e(c.f12283i, "KC getSystemInfo in camera tab: onComplete");
            GetSystemInfoResponse getSystemInfoResponse = (GetSystemInfoResponse) iOTResponse.getData();
            if (getSystemInfoResponse instanceof CameraGetSystemInfoResponse) {
                DeviceContextImpl deviceContextImpl = (DeviceContextImpl) ((CameraGetSystemInfoResponse) getSystemInfoResponse).getDeviceContext();
                if (c.this.f12284b == null || !c.this.C8()) {
                    return;
                }
                ((DeviceContextImpl) c.this.f12284b).mergeFrom(deviceContextImpl);
                c.this.B8().Tb(c.this.f12284b);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f12283i, "KC getSystemInfo in camera tab: onException");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f12283i, "KC getSystemInfo in camera tab: onFailed");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            if (td0.c.q(iOTResponse) || c.this.f12284b == null || !c.this.C8()) {
                return;
            }
            DeviceContextImpl deviceContextImpl = (DeviceContextImpl) c.this.f12284b;
            Boolean bool = Boolean.FALSE;
            deviceContextImpl.setIsRemote(bool);
            ((DeviceContextImpl) c.this.f12284b).setIsLocal(bool);
            c.this.B8().Tb(c.this.f12284b);
        }
    }

    c(li.c cVar, UserContext userContext) {
        this.f12285c = userContext;
        this.f12288f = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J8() {
        SmartDevice smartDeviceResolve;
        IOTContext iOTContextB = ContextFactory.b(this.f12285c, this.f12284b);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextB).withRequest(new GetSystemInfoRequest()).build();
        try {
            smartDeviceResolve = DeviceFactory.resolve(this.f12284b.getDeviceType(), DiscoveryUtils.a(this.f12284b.getModel(), this.f12284b.getHardwareVersion()));
        } catch (UnknownDeviceException e11) {
            r.b(f12283i, Log.getStackTraceString(e11));
            smartDeviceResolve = null;
        }
        if (smartDeviceResolve != null) {
            smartDeviceResolve.invoke(iOTRequestBuild, new b());
        } else {
            r.b(f12283i, "Could not resolve smart device");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K8(Runnable runnable) {
        this.f12286d.post(runnable);
    }

    @Override // com.tplink.hellotp.features.cameralist.item.a
    @Nullable
    public li.a f4(@NonNull DeviceContext deviceContext) {
        return this.f12288f.j(deviceContext.getDeviceId());
    }

    @Override // com.tplink.hellotp.features.cameralist.item.a
    public void r3(DeviceContext deviceContext) {
        if (deviceContext != null) {
            r.a(f12283i, "Camera tab start snapshot for: " + deviceContext.getDeviceAddress());
            this.f12284b = deviceContext;
            this.f12288f.q(deviceContext, this.f12285c, this.f12289g);
        }
    }

    @Override // com.tplink.hellotp.features.cameralist.item.a
    public void x2() {
        if (this.f12284b == null) {
            r.g(f12283i, "Unable to stop snapshot, deviceContext null");
            return;
        }
        r.a(f12283i, "Camera tab stop snapshot for: " + this.f12284b.getDeviceAddress());
        this.f12288f.s(this.f12284b);
    }

    /* JADX INFO: compiled from: CameraListItemPresenter.java */
    class a implements d {

        /* JADX INFO: compiled from: CameraListItemPresenter.java */
        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (!c.this.C8() || c.this.f12287e) {
                    return;
                }
                c.this.f12287e = true;
                c.this.J8();
            }
        }

        a() {
        }

        @Override // li.d
        public void a(String str) {
            c.this.K8(new RunnableC0240a());
        }

        @Override // li.d
        public void b() {
            c.this.K8(new b());
        }

        /* JADX INFO: renamed from: com.tplink.hellotp.features.cameralist.item.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CameraListItemPresenter.java */
        class RunnableC0240a implements Runnable {
            RunnableC0240a() {
            }

            @Override // java.lang.Runnable
            public void run() {
            }
        }
    }
}
