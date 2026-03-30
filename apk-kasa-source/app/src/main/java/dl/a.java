package dl;

import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.util.r;
import com.tplink.smarthome.model.TimeZoneInfo;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.UserContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.common.SetTimeZoneRequest;
import vm.f;

/* JADX INFO: compiled from: PreDeviceCleanUpTasks.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f74780d = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f f74781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TimeZoneInfo f74782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private zd0.a f74783c;

    /* JADX INFO: renamed from: dl.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PreDeviceCleanUpTasks.java */
    class C0453a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ c f74784c;

        C0453a(c cVar) {
            this.f74784c = cVar;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.e(a.f74780d, "setTimeZone: onComplete ");
            this.f74784c.onComplete();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(a.f74780d, "setTimeZone: onException : " + iOTResponse.getException().getMessage());
            this.f74784c.onComplete();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(a.f74780d, "setTimeZone: onFailed : " + iOTResponse.getMsg());
            this.f74784c.onComplete();
        }
    }

    /* JADX INFO: compiled from: PreDeviceCleanUpTasks.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f74786a;

        static {
            int[] iArr = new int[DeviceType.values().length];
            f74786a = iArr;
            try {
                iArr[DeviceType.SMART_PLUG_MINI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f74786a[DeviceType.SMART_SWITCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f74786a[DeviceType.SMART_DIMMER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f74786a[DeviceType.SMART_PLUG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: PreDeviceCleanUpTasks.java */
    interface c {
        void onComplete();
    }

    public a(zd0.a aVar, f fVar, TimeZoneInfo timeZoneInfo) {
        this.f74783c = aVar;
        this.f74781a = fVar;
        this.f74782b = timeZoneInfo;
    }

    private void c(DeviceContext deviceContext, c cVar) {
        SmartDevice smartDeviceN = td0.c.n(deviceContext.getDeviceType(), td0.c.t(deviceContext.getModel()));
        if (smartDeviceN == null) {
            return;
        }
        String strJ = this.f74781a.j();
        if (strJ == null) {
            strJ = this.f74782b.getTimezoneId();
        }
        SetTimeZoneRequest setTimeZoneRequest = new SetTimeZoneRequest();
        setTimeZoneRequest.setTimezoneId(strJ);
        IOTContext iOTContextI = td0.c.i(this.f74783c, deviceContext);
        if (td0.b.J(deviceContext)) {
            ((UserContextImpl) iOTContextI.getUserContext()).setEmail("kasa@tp-link.net");
        }
        smartDeviceN.invoke(td0.c.l(iOTContextI, setTimeZoneRequest), new C0453a(cVar));
    }

    private boolean d(DeviceContext deviceContext) {
        int i11 = b.f74786a[DeviceType.getDeviceTypeFrom(deviceContext).ordinal()];
        if (i11 == 1 || i11 == 2 || i11 == 3) {
            return true;
        }
        if (i11 != 4) {
            return false;
        }
        return !td0.b.y(deviceContext);
    }

    public void b(DeviceContext deviceContext, c cVar) {
        if (d(deviceContext)) {
            c(deviceContext, cVar);
        } else {
            cVar.onComplete();
        }
    }
}
