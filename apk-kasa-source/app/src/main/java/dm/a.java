package dm;

import android.os.Handler;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.router.impl.GetIOTDeviceRemoveStatusRequest;
import com.tplinkra.iot.devices.router.impl.GetIOTDeviceRemoveStatusResponse;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: DeviceResetHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f74800i = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ScheduledExecutorService f74801a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f74803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f74804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private UserContext f74805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DeviceContext f74806f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private InterfaceC0455a f74808h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f74802b = new Handler();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c f74807g = new c();

    /* JADX INFO: renamed from: dm.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DeviceResetHandler.java */
    public interface InterfaceC0455a {
        void c3();

        void s8();
    }

    /* JADX INFO: compiled from: DeviceResetHandler.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f();
            if (a.this.f74808h != null) {
                a.this.f74808h.s8();
            }
        }
    }

    /* JADX INFO: compiled from: DeviceResetHandler.java */
    class c implements Runnable {

        /* JADX INFO: renamed from: dm.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DeviceResetHandler.java */
        class C0456a extends AndroidResponseHandler {
            C0456a() {
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void d(IOTResponse iOTResponse) {
                r.a(a.f74800i, "GetIOTDeviceRemoveStatusRequest success");
                GetIOTDeviceRemoveStatusResponse getIOTDeviceRemoveStatusResponse = (GetIOTDeviceRemoveStatusResponse) iOTResponse.getData();
                if (getIOTDeviceRemoveStatusResponse == null || getIOTDeviceRemoveStatusResponse.getStatus() == null || getIOTDeviceRemoveStatusResponse.getStatus().intValue() != 1) {
                    return;
                }
                a.this.f74808h.c3();
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void f(IOTResponse iOTResponse) {
                r.a(a.f74800i, "GetIOTDeviceRemoveStatusRequest exception");
                a.this.f74808h.s8();
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void g(IOTResponse iOTResponse) {
                r.a(a.f74800i, "GetIOTDeviceRemoveStatusRequest failed");
                a.this.f74808h.s8();
            }
        }

        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DeviceFactory.resolve(a.this.f74806f.getDeviceType(), a.this.f74806f.getModel()).invoke(new IOTRequest(new IOTContextImpl(a.this.f74805e, a.this.f74806f), new GetIOTDeviceRemoveStatusRequest()), new C0456a());
        }
    }

    public a(InterfaceC0455a interfaceC0455a, int i11, UserContext userContext, DeviceContext deviceContext) {
        this.f74804d = i11;
        this.f74805e = userContext;
        this.f74806f = deviceContext;
        this.f74808h = interfaceC0455a;
    }

    public void e() {
        b bVar = new b();
        this.f74803c = bVar;
        this.f74802b.postDelayed(bVar, this.f74804d);
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        this.f74801a = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleWithFixedDelay(this.f74807g, 0L, 5000L, TimeUnit.MILLISECONDS);
    }

    public void f() {
        b bVar = this.f74803c;
        if (bVar != null) {
            this.f74802b.removeCallbacks(bVar);
            this.f74803c = null;
        }
        ScheduledExecutorService scheduledExecutorService = this.f74801a;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
            this.f74801a = null;
        }
    }
}
