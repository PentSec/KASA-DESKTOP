package tl;

import android.os.Handler;
import com.tplink.hellotp.features.powerstats.CallType;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.common.helpers.AsyncHelper;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.smartplug.impl.GetPowerConsumptionDailyStatsRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetPowerConsumptionDailyStatsResponse;
import com.tplinkra.iot.devices.smartplug.impl.GetRealTimePowerConsumptionRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetRealTimePowerConsumptionResponse;
import com.tplinkra.iot.discovery.DiscoveryUtils;

/* JADX INFO: compiled from: EnergyPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<tl.b> implements tl.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    zd0.a f90162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    DeviceContext f90163d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Runnable f90165f = new d();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Runnable f90166g = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ql.a f90161b = new ql.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Handler f90164e = new Handler();

    /* JADX INFO: compiled from: EnergyPresenter.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AsyncHelper f90167a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ql.a f90168b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CallType f90169c;

        a(AsyncHelper asyncHelper, ql.a aVar, CallType callType) {
            this.f90167a = asyncHelper;
            this.f90168b = aVar;
            this.f90169c = callType;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f90167a.await();
            c.this.N8(this.f90168b, this.f90169c);
        }
    }

    /* JADX INFO: compiled from: EnergyPresenter.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AsyncHelper f90171a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ql.a f90172b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CallType f90173c;

        b(AsyncHelper asyncHelper, ql.a aVar, CallType callType) {
            this.f90171a = asyncHelper;
            this.f90172b = aVar;
            this.f90173c = callType;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f90171a.await();
            c.this.N8(this.f90172b, this.f90173c);
        }
    }

    /* JADX INFO: renamed from: tl.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EnergyPresenter.java */
    class C0741c extends com.tplink.hellotp.util.c {
        C0741c(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (iOTResponse == null || iOTResponse.getData() == null || !(iOTResponse.getData() instanceof GetRealTimePowerConsumptionResponse)) {
                return;
            }
            GetRealTimePowerConsumptionResponse getRealTimePowerConsumptionResponse = (GetRealTimePowerConsumptionResponse) iOTResponse.getData();
            if (c.this.C8()) {
                c.this.B8().K5(String.valueOf(getRealTimePowerConsumptionResponse.getPower()));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b("RunTimePresenter", r.d(iOTResponse.getException()));
            if (!c.this.C8() || iOTResponse.getException() == null) {
                return;
            }
            c.this.B8().b(iOTResponse.getException().getMessage());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || TextUtils.a(iOTResponse.getMsg()) || !c.this.C8()) {
                return;
            }
            r.b("RunTimePresenter", iOTResponse.getMsg());
            c.this.B8().b(iOTResponse.getMsg());
        }
    }

    /* JADX INFO: compiled from: EnergyPresenter.java */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c cVar = c.this;
            cVar.f90164e.removeCallbacks(cVar.f90165f);
            c.this.J8();
            c cVar2 = c.this;
            cVar2.f90164e.postDelayed(cVar2.f90165f, 2000L);
        }
    }

    /* JADX INFO: compiled from: EnergyPresenter.java */
    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c cVar = c.this;
            cVar.f90164e.removeCallbacks(cVar.f90166g);
            c.this.M8();
            c cVar2 = c.this;
            cVar2.f90164e.postDelayed(cVar2.f90166g, 120000L);
        }
    }

    /* JADX INFO: compiled from: EnergyPresenter.java */
    class f extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        AsyncHelper f90178d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        ql.a f90179e;

        public f(AsyncHelper asyncHelper, ql.a aVar, com.tplink.hellotp.util.b bVar) {
            super(bVar);
            this.f90178d = asyncHelper;
            this.f90179e = aVar;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            r.e("RunTimePresenter", "get power stats succeed");
            if (iOTResponse == null || iOTResponse.getData() == null || !(iOTResponse.getData() instanceof GetPowerConsumptionDailyStatsResponse)) {
                return;
            }
            this.f90179e.o(((GetPowerConsumptionDailyStatsResponse) iOTResponse.getData()).getStats());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b("RunTimePresenter", r.d(iOTResponse.getException()));
            if (!c.this.C8() || iOTResponse.getException() == null) {
                return;
            }
            c.this.B8().b(iOTResponse.getException().getMessage());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            c.this.L8(iOTResponse.getMsg());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            AsyncHelper asyncHelper = this.f90178d;
            if (asyncHelper != null) {
                asyncHelper.countDown();
            }
        }
    }

    public c(zd0.a aVar, DeviceContext deviceContext) {
        this.f90162c = aVar;
        this.f90163d = deviceContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J8() {
        try {
            AbstractSmartDevice abstractSmartDevice = (AbstractSmartDevice) td0.c.n(this.f90163d.getDeviceType(), DiscoveryUtils.a(this.f90163d.getModel(), this.f90163d.getHardwareVersion()));
            if (abstractSmartDevice == null) {
                return;
            }
            GetRealTimePowerConsumptionRequest getRealTimePowerConsumptionRequest = new GetRealTimePowerConsumptionRequest();
            IOTContext iOTContextI = td0.c.i(this.f90162c, this.f90163d);
            abstractSmartDevice.invoke(td0.c.l(iOTContextI, getRealTimePowerConsumptionRequest), new C0741c(new b.C0358b().g(this.f90163d).j(iOTContextI.getUserContext()).i(Boolean.TRUE).f()));
        } catch (IOTRuntimeException e11) {
            r.c("RunTimePresenter", "can not resolve device", e11);
            if (C8()) {
                B8().b(e11.getMessage());
            }
        }
    }

    private void K8(int i11, int i12, AsyncHelper asyncHelper) {
        try {
            AbstractSmartDevice abstractSmartDevice = (AbstractSmartDevice) td0.c.n(this.f90163d.getDeviceType(), DiscoveryUtils.a(this.f90163d.getModel(), this.f90163d.getHardwareVersion()));
            if (abstractSmartDevice == null) {
                return;
            }
            GetPowerConsumptionDailyStatsRequest getPowerConsumptionDailyStatsRequest = new GetPowerConsumptionDailyStatsRequest();
            getPowerConsumptionDailyStatsRequest.setYear(Integer.valueOf(i11));
            getPowerConsumptionDailyStatsRequest.setMonth(Integer.valueOf(i12));
            IOTContext iOTContextI = td0.c.i(this.f90162c, this.f90163d);
            abstractSmartDevice.invoke(td0.c.l(iOTContextI, getPowerConsumptionDailyStatsRequest), new f(asyncHelper, this.f90161b, new b.C0358b().g(this.f90163d).j(iOTContextI.getUserContext()).i(Boolean.TRUE).f()));
        } catch (IOTRuntimeException e11) {
            r.c("RunTimePresenter", "can not resolve device", e11);
            asyncHelper.countDown();
            L8(e11.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L8(String str) {
        r.b("RunTimePresenter", str);
        if (C8()) {
            B8().b(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M8() {
        this.f90161b.p();
        if (this.f90161b.m()) {
            P8(this.f90161b, CallType.energy);
        } else {
            O8(this.f90161b, CallType.energy);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N8(ql.a aVar, CallType callType) {
        aVar.a();
        if (C8()) {
            B8().x0(new ql.b(aVar, callType, false));
        }
    }

    private void O8(ql.a aVar, CallType callType) {
        AsyncHelper asyncHelper = new AsyncHelper();
        asyncHelper.setCountDownLatch(1);
        K8(aVar.h(), aVar.g(), asyncHelper);
        new Thread(new b(asyncHelper, aVar, callType)).start();
    }

    private void P8(ql.a aVar, CallType callType) {
        AsyncHelper asyncHelper = new AsyncHelper();
        asyncHelper.setCountDownLatch(2);
        if (aVar.n()) {
            K8(aVar.j(), aVar.i(), asyncHelper);
            K8(aVar.h(), aVar.g(), asyncHelper);
        } else {
            K8(aVar.h(), aVar.i(), asyncHelper);
            K8(aVar.h(), aVar.g(), asyncHelper);
        }
        new Thread(new a(asyncHelper, aVar, callType)).start();
    }

    private void Q8() {
        this.f90164e.postDelayed(this.f90165f, 2000L);
        this.f90164e.postDelayed(this.f90166g, 120000L);
    }

    @Override // tl.a
    public void i() {
        M8();
        J8();
        Q8();
    }

    @Override // tl.a
    public void k3() {
        this.f90164e.removeCallbacks(this.f90165f);
        this.f90164e.removeCallbacks(this.f90166g);
    }
}
