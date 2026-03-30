package rl;

import android.os.Handler;
import com.tplink.hellotp.features.powerstats.CallType;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.helpers.AsyncHelper;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.GetRuntimeDailyStatsRequest;
import com.tplinkra.iot.devices.common.GetRuntimeDailyStatsResponse;
import com.tplinkra.iot.devices.light.impl.GetLightDetailsRequest;
import com.tplinkra.iot.devices.light.impl.GetLightDetailsResponse;
import com.tplinkra.iot.devices.light.impl.GetPowerConsumptionDailyStatsRequest;
import com.tplinkra.iot.devices.light.impl.GetPowerConsumptionDailyStatsResponse;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import com.tplinkra.light.lball.SmartBulb;

/* JADX INFO: compiled from: SBUsageViewPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class e extends com.tplink.hellotp.ui.mvp.a<rl.b> implements rl.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ql.a f88395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ql.a f88396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    zd0.a f88397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    DeviceContext f88398e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    AppManager f88399f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    AsyncHelper f88400g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Handler f88401i;

    /* JADX INFO: compiled from: SBUsageViewPresenter.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.f88400g.await();
            e.this.I8();
        }
    }

    /* JADX INFO: compiled from: SBUsageViewPresenter.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AsyncHelper f88403a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ql.a f88404b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CallType f88405c;

        b(AsyncHelper asyncHelper, ql.a aVar, CallType callType) {
            this.f88403a = asyncHelper;
            this.f88404b = aVar;
            this.f88405c = callType;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f88403a.await();
            e.this.Q8(this.f88404b, this.f88405c);
        }
    }

    /* JADX INFO: compiled from: SBUsageViewPresenter.java */
    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AsyncHelper f88407a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ql.a f88408b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CallType f88409c;

        c(AsyncHelper asyncHelper, ql.a aVar, CallType callType) {
            this.f88407a = asyncHelper;
            this.f88408b = aVar;
            this.f88409c = callType;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f88407a.await();
            e.this.Q8(this.f88408b, this.f88409c);
        }
    }

    /* JADX INFO: compiled from: SBUsageViewPresenter.java */
    class d extends AndroidResponseHandler {
        d() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getData() == null || !(iOTResponse.getData() instanceof GetLightDetailsResponse)) {
                return;
            }
            e.this.R8(((GetLightDetailsResponse) iOTResponse.getData()).getIncandescentEquivalent());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (!e.this.C8() || iOTResponse.getException() == null) {
                return;
            }
            e.this.B8().b(iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (e.this.C8()) {
                e.this.B8().b(iOTResponse.getMsg());
            }
        }
    }

    /* JADX INFO: renamed from: rl.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SBUsageViewPresenter.java */
    class C0712e extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        AsyncHelper f88412c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ql.a f88413d;

        public C0712e(AsyncHelper asyncHelper, ql.a aVar) {
            this.f88412c = asyncHelper;
            this.f88413d = aVar;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.e("SBUsageViewPresenter", "get power stats succeed");
            if (this.f88412c != null) {
                if (iOTResponse != null && iOTResponse.getData() != null) {
                    if (iOTResponse.getData() instanceof GetPowerConsumptionDailyStatsResponse) {
                        this.f88413d.o(((GetPowerConsumptionDailyStatsResponse) iOTResponse.getData()).getStats());
                    } else if (iOTResponse.getData() instanceof GetRuntimeDailyStatsResponse) {
                        this.f88413d.o(((GetRuntimeDailyStatsResponse) iOTResponse.getData()).getStats());
                    }
                }
                this.f88412c.countDown();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            this.f88412c.countDown();
            if (!e.this.C8() || iOTResponse.getException() == null) {
                return;
            }
            e.this.B8().b(iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            this.f88412c.countDown();
            if (e.this.C8()) {
                e.this.B8().b(iOTResponse.getMsg());
            }
        }
    }

    public e(zd0.a aVar, AppManager appManager, String str) {
        this.f88397d = aVar;
        this.f88399f = appManager;
        this.f88398e = J8(str);
        init();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I8() {
        SmartBulb smartBulb = (SmartBulb) td0.c.n("IOT.SMARTBULB", DiscoveryUtils.a(this.f88398e.getModel(), this.f88398e.getHardwareVersion()));
        if (smartBulb == null) {
            return;
        }
        smartBulb.invoke(td0.c.l(td0.c.i(this.f88397d, this.f88398e), new GetLightDetailsRequest()), new d());
    }

    private void K8(int i11, int i12, AsyncHelper asyncHelper) {
        SmartBulb smartBulb = (SmartBulb) td0.c.n("IOT.SMARTBULB", DiscoveryUtils.a(this.f88398e.getModel(), this.f88398e.getHardwareVersion()));
        if (smartBulb == null) {
            return;
        }
        GetPowerConsumptionDailyStatsRequest getPowerConsumptionDailyStatsRequest = new GetPowerConsumptionDailyStatsRequest();
        getPowerConsumptionDailyStatsRequest.setYear(Integer.valueOf(i11));
        getPowerConsumptionDailyStatsRequest.setMonth(Integer.valueOf(i12));
        smartBulb.invoke(td0.c.l(td0.c.i(this.f88397d, this.f88398e), getPowerConsumptionDailyStatsRequest), new C0712e(asyncHelper, this.f88395b));
    }

    private void L8(int i11, int i12, AsyncHelper asyncHelper) {
        SmartBulb smartBulb = (SmartBulb) td0.c.n("IOT.SMARTBULB", DiscoveryUtils.a(this.f88398e.getModel(), this.f88398e.getHardwareVersion()));
        if (smartBulb == null) {
            return;
        }
        GetRuntimeDailyStatsRequest getRuntimeDailyStatsRequest = new GetRuntimeDailyStatsRequest();
        getRuntimeDailyStatsRequest.setYear(Integer.valueOf(i11));
        getRuntimeDailyStatsRequest.setMonth(Integer.valueOf(i12));
        smartBulb.invoke(td0.c.l(td0.c.i(this.f88397d, this.f88398e), getRuntimeDailyStatsRequest), new C0712e(asyncHelper, this.f88396c));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M8(ql.a aVar, CallType callType) {
        B8().x0(new ql.b(aVar, callType));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N8(ql.a aVar, CallType callType) {
        B8().N1(new ql.b(aVar, callType));
    }

    private void O8() {
        this.f88395b.p();
        if (this.f88395b.m()) {
            T8(this.f88395b, CallType.energy);
        } else {
            S8(this.f88395b, CallType.energy);
        }
    }

    private void P8() {
        this.f88396c.p();
        if (this.f88396c.m()) {
            T8(this.f88396c, CallType.runtime);
        } else {
            S8(this.f88396c, CallType.runtime);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q8(final ql.a aVar, final CallType callType) {
        aVar.a();
        this.f88400g.countDown();
        if (!C8() || B8() == null) {
            return;
        }
        if (callType == CallType.energy) {
            this.f88401i.post(new Runnable() { // from class: rl.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f88389a.M8(aVar, callType);
                }
            });
        } else if (callType == CallType.runtime) {
            this.f88401i.post(new Runnable() { // from class: rl.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f88392a.N8(aVar, callType);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R8(Integer num) {
        double dIntValue = ((((double) num.intValue()) / 1000.0d) * Double.valueOf(this.f88396c.b() / 60.0d).doubleValue()) - (this.f88395b.b() / 1000.0d);
        double dRound = (Math.round(dIntValue * 100.0d) * 365) / 100.0d;
        if (C8()) {
            B8().Og(num, dIntValue, dRound);
        }
    }

    private void S8(ql.a aVar, CallType callType) {
        AsyncHelper asyncHelper = new AsyncHelper();
        asyncHelper.setCountDownLatch(1);
        if (callType == CallType.energy) {
            K8(aVar.h(), aVar.g(), asyncHelper);
        } else if (callType == CallType.runtime) {
            L8(aVar.h(), aVar.g(), asyncHelper);
        }
        new Thread(new c(asyncHelper, aVar, callType)).start();
    }

    private void T8(ql.a aVar, CallType callType) {
        AsyncHelper asyncHelper = new AsyncHelper();
        asyncHelper.setCountDownLatch(2);
        if (aVar.n()) {
            if (callType == CallType.energy) {
                K8(aVar.j(), aVar.i(), asyncHelper);
                K8(aVar.h(), aVar.g(), asyncHelper);
            } else if (callType == CallType.runtime) {
                L8(aVar.j(), aVar.i(), asyncHelper);
                L8(aVar.h(), aVar.g(), asyncHelper);
            }
        } else if (callType == CallType.energy) {
            K8(aVar.h(), aVar.i(), asyncHelper);
            K8(aVar.h(), aVar.g(), asyncHelper);
        } else if (callType == CallType.runtime) {
            L8(aVar.h(), aVar.i(), asyncHelper);
            L8(aVar.h(), aVar.g(), asyncHelper);
        }
        new Thread(new b(asyncHelper, aVar, callType)).start();
    }

    private void U8() {
        if (this.f88400g == null) {
            this.f88400g = new AsyncHelper();
        }
        this.f88400g.setCountDownLatch(2);
    }

    private void init() {
        this.f88395b = new ql.a();
        this.f88396c = new ql.a();
        this.f88401i = new Handler();
    }

    protected DeviceContext J8(String str) {
        if (str == null) {
            return null;
        }
        for (DeviceContext deviceContext : this.f88399f.getSavedDevices()) {
            if (str.equalsIgnoreCase(deviceContext.getDeviceId())) {
                return deviceContext;
            }
        }
        return new DeviceContextImpl();
    }

    @Override // rl.a
    public void i() {
        U8();
        O8();
        P8();
        new Thread(new a()).start();
    }
}
