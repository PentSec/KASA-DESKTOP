package com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks;

import android.location.Location;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplink.hellotp.util.r;
import com.tplink.libutility.enumerate.EnumDeviceType;
import com.tplink.smarthome.model.TimeZoneInfo;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.common.SetScheduleRequest;
import com.tplinkra.iot.devices.common.SetTimeZoneRequest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlinx.coroutines.j0;
import vm.e;
import vm.f;
import vm.h;
import vm.i;

/* JADX INFO: compiled from: PostSetupBackgroundTaskExecutor.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f19760o = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private UserContext f19761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f19762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TimeZoneInfo f19763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f f19764d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private vm.a f19765e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private li.b f19766f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private h f19767g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.tplink.hellotp.data.kasacare.d f19768h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private AppManager f19769i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private u8.a f19770j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.tplink.hellotp.data.kasacare.b f19771k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    private com.tplink.hellotp.domain.device.psecertification.a f19772l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.d f19773m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private j0 f19774n;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PostSetupBackgroundTaskExecutor.java */
    class C0328a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceContext f19775c;

        C0328a(DeviceContext deviceContext) {
            this.f19775c = deviceContext;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.e(a.f19760o, "setTimeZone: onComplete  isBoundToCloud: " + this.f19775c.isBoundToCloud() + " isLocal: " + this.f19775c.isLocal());
            a.this.a(this.f19775c);
            a.this.f19767g.q();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(a.f19760o, "setTimeZone: onException : " + iOTResponse.getException().getMessage() + " isBoundToCloud: " + this.f19775c.isBoundToCloud());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(a.f19760o, "setTimeZone: onFailed : " + iOTResponse.getMsg() + " isBoundToCloud: " + this.f19775c.isBoundToCloud());
        }
    }

    /* JADX INFO: compiled from: PostSetupBackgroundTaskExecutor.java */
    class b extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DeviceContext f19777b;

        b(DeviceContext deviceContext) {
            this.f19777b = deviceContext;
        }

        @Override // vm.e, android.location.LocationListener
        public void onLocationChanged(Location location) {
            com.tplinkra.iot.authentication.model.Location location2 = new com.tplinkra.iot.authentication.model.Location();
            location2.setLatitude(Double.valueOf(location.getLatitude()));
            location2.setLongitude(Double.valueOf(location.getLongitude()));
            a.this.f19765e.c(this.f19777b, a.this.f19761a, location2);
        }
    }

    /* JADX INFO: compiled from: PostSetupBackgroundTaskExecutor.java */
    class c extends AndroidResponseHandler {
        c() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a(a.f19760o, "setOverallEnable onComplete: ");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(a.f19760o, "setOverallEnable onException: " + iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(a.f19760o, "setOverallEnable onFailed: " + iOTResponse.getMsg());
        }
    }

    /* JADX INFO: compiled from: PostSetupBackgroundTaskExecutor.java */
    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f19780a;

        static {
            int[] iArr = new int[DeviceType.values().length];
            f19780a = iArr;
            try {
                iArr[DeviceType.IP_CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19780a[DeviceType.SMART_PLUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19780a[DeviceType.SMART_BULB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19780a[DeviceType.HUB.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public a(com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.b bVar) {
        zd0.a aVarA = bVar.a();
        this.f19762b = aVarA;
        this.f19761a = td0.c.o(aVarA);
        this.f19763c = bVar.l();
        this.f19764d = bVar.f();
        this.f19765e = bVar.c();
        this.f19766f = bVar.k();
        this.f19767g = bVar.g();
        this.f19768h = bVar.e();
        this.f19769i = bVar.b();
        this.f19770j = bVar.i();
        this.f19771k = bVar.d();
        this.f19772l = bVar.h();
        this.f19773m = bVar.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(DeviceContext deviceContext) {
        SmartDevice smartDeviceN = td0.c.n(deviceContext.getDeviceType(), td0.c.t(deviceContext.getModel()));
        if (smartDeviceN == null) {
            return;
        }
        SetScheduleRequest setScheduleRequest = new SetScheduleRequest();
        setScheduleRequest.setEnable(1);
        smartDeviceN.invoke(new IOTRequest(td0.c.i(this.f19762b, deviceContext), setScheduleRequest), new c());
    }

    private boolean g(DeviceContext deviceContext) {
        return EnumDeviceType.fromType(deviceContext.getDeviceType()).isKasaIoT() && zk.c.b(deviceContext);
    }

    private void h(DeviceContext deviceContext) {
        li.b bVar = this.f19766f;
        if (bVar == null) {
            return;
        }
        bVar.a().o(new ArrayList(Arrays.asList(deviceContext)), this.f19761a);
    }

    private void i(DeviceContext deviceContext) {
        if (this.f19768h == null) {
            return;
        }
        j0 j0VarD = io.b.d(io.b.c());
        this.f19768h.c(j0VarD);
        com.tplink.hellotp.data.kasacare.d dVar = this.f19768h;
        CachePolicy.Type type = CachePolicy.Type.NETWORK_ONLY;
        dVar.x(type);
        this.f19768h.Y();
        this.f19771k.c(j0VarD);
        this.f19771k.S(deviceContext.getDeviceId(), type);
    }

    private void k(DeviceContext deviceContext) {
        j0 j0Var;
        com.tplink.hellotp.domain.device.psecertification.a aVar = this.f19772l;
        if (aVar == null || (j0Var = this.f19774n) == null) {
            r.g(f19760o, "recordPSECertificationResponse() interactor or scope is null");
        } else {
            aVar.c(j0Var);
            this.f19772l.U(deviceContext);
        }
    }

    private void m(DeviceContext deviceContext, String str) {
        u8.a aVar = this.f19770j;
        if (aVar == null) {
            return;
        }
        aVar.z(deviceContext, str);
    }

    private void n(DeviceContext deviceContext) {
        List<DeviceContext> listE;
        if (this.f19769i == null || (listE = t7.a.e(DeviceRegistry.IOT_HUB)) == null || listE.size() > 1) {
            return;
        }
        m(deviceContext, "Kasa Hub");
    }

    private void p(DeviceContext deviceContext) {
        this.f19767g.s().d().a(new b(deviceContext)).b();
    }

    @WorkerThread
    public void j(DeviceContext deviceContext) {
        r(deviceContext);
        o(deviceContext);
        int i11 = d.f19780a[DeviceType.getDeviceTypeFrom(deviceContext).ordinal()];
        if (i11 == 1) {
            h(deviceContext);
            i(deviceContext);
        } else if (i11 == 2 || i11 == 3) {
            k(deviceContext);
        } else {
            if (i11 != 4) {
                return;
            }
            n(deviceContext);
        }
    }

    public void l(j0 j0Var) {
        this.f19774n = j0Var;
        com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.d dVar = this.f19773m;
        if (dVar == null || j0Var == null) {
            return;
        }
        dVar.c(j0Var);
    }

    public void o(DeviceContext deviceContext) {
        com.tplinkra.iot.authentication.model.Location locationG = this.f19764d.g();
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContext.m129clone();
        if (g(deviceContext)) {
            deviceContextImpl.setIsLocal(Boolean.FALSE);
        }
        if (i.c(locationG)) {
            this.f19765e.c(deviceContextImpl, this.f19761a, locationG);
        } else {
            p(deviceContextImpl);
        }
    }

    public void q(DeviceContext deviceContext) {
        com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.d dVar = this.f19773m;
        if (dVar == null || this.f19774n == null) {
            r.b(f19760o, "smartModeBackgroundInteractor or scope is null");
        } else {
            dVar.Z(deviceContext);
        }
    }

    public void r(DeviceContext deviceContext) {
        qb0.a.f(f19760o, "set_timezone: deviceModel = " + deviceContext.getDeviceModel() + "deviceIP = " + deviceContext.getIPAddress());
        SmartDevice smartDeviceN = td0.c.n(deviceContext.getDeviceType(), td0.c.t(deviceContext.getModel()));
        if (smartDeviceN == null) {
            return;
        }
        String strJ = this.f19764d.j();
        if (strJ == null) {
            strJ = this.f19763c.getTimezoneId();
        }
        SetTimeZoneRequest setTimeZoneRequest = new SetTimeZoneRequest();
        setTimeZoneRequest.setTimezoneId(strJ);
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContext.m129clone();
        if (g(deviceContext)) {
            deviceContextImpl.setIsLocal(Boolean.FALSE);
        }
        smartDeviceN.invoke(td0.c.l(td0.c.i(this.f19762b, deviceContextImpl), setTimeZoneRequest), new C0328a(deviceContext));
    }
}
