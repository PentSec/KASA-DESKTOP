package gm;

import android.os.Handler;
import android.os.Looper;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.helpers.AsyncHelper;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.common.DeleteAllAwayModeScheduledEventsRequest;
import com.tplinkra.iot.devices.common.DeleteAllScheduledEventsRequest;
import com.tplinkra.iot.devices.common.DeleteAllTimersRequest;
import com.tplinkra.iot.devices.common.EraseRuntimeStatsRequest;
import com.tplinkra.iot.devices.common.SetDeviceAliasRequest;
import com.tplinkra.iot.devices.common.UnbindCloudRequest;
import com.tplinkra.iot.devices.light.impl.ErasePowerConsumptionStatsRequest;
import com.tplinkra.iot.discovery.DiscoveryUtils;

/* JADX INFO: compiled from: QuickSetupDeviceConfiguredPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class f extends com.tplink.hellotp.ui.mvp.a<e> implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    zd0.a f76720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    DeviceContext f76721c;

    /* JADX INFO: compiled from: QuickSetupDeviceConfiguredPresenter.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AsyncHelper f76722a;

        a(AsyncHelper asyncHelper) {
            this.f76722a = asyncHelper;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f76722a.await();
            f.this.K8();
        }
    }

    /* JADX INFO: compiled from: QuickSetupDeviceConfiguredPresenter.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (f.this.C8()) {
                ((DeviceContextImpl) f.this.f76721c).setDeviceAlias("");
                f.this.B8().t5();
            }
        }
    }

    /* JADX INFO: compiled from: QuickSetupDeviceConfiguredPresenter.java */
    class c extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f76725c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        AsyncHelper f76726d;

        public c(String str, AsyncHelper asyncHelper) {
            this.f76725c = str;
            this.f76726d = asyncHelper;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.e("QuickSetupDeviceConfiguredPresenter", this.f76725c + " succeed");
            AsyncHelper asyncHelper = this.f76726d;
            if (asyncHelper != null) {
                asyncHelper.countDown();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse != null && iOTResponse.getException() != null) {
                r.e("QuickSetupDeviceConfiguredPresenter", this.f76725c + " exception" + iOTResponse.getException().getMessage());
            }
            AsyncHelper asyncHelper = this.f76726d;
            if (asyncHelper != null) {
                asyncHelper.countDown();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse != null) {
                r.e("QuickSetupDeviceConfiguredPresenter", this.f76725c + " failed" + iOTResponse.getMsg());
            }
            AsyncHelper asyncHelper = this.f76726d;
            if (asyncHelper != null) {
                asyncHelper.countDown();
            }
        }
    }

    public f(zd0.a aVar, DeviceContext deviceContext) {
        this.f76720b = aVar;
        this.f76721c = deviceContext;
    }

    private void E8(AsyncHelper asyncHelper) {
        SmartDevice smartDeviceN = td0.c.n(this.f76721c.getDeviceType(), DiscoveryUtils.a(this.f76721c.getModel(), this.f76721c.getHardwareVersion()));
        if (smartDeviceN == null) {
            return;
        }
        SetDeviceAliasRequest setDeviceAliasRequest = new SetDeviceAliasRequest();
        setDeviceAliasRequest.setAlias("");
        smartDeviceN.invoke(td0.c.l(td0.c.i(this.f76720b, this.f76721c), setDeviceAliasRequest), new c("reset alias", asyncHelper));
    }

    private void F8(AsyncHelper asyncHelper) {
        SmartDevice smartDeviceN = td0.c.n(this.f76721c.getDeviceType(), DiscoveryUtils.a(this.f76721c.getModel(), this.f76721c.getHardwareVersion()));
        if (smartDeviceN == null) {
            return;
        }
        smartDeviceN.invoke(td0.c.l(td0.c.i(this.f76720b, this.f76721c), new DeleteAllAwayModeScheduledEventsRequest()), new c("erase away mode schedules", asyncHelper));
    }

    private void G8(AsyncHelper asyncHelper) {
        SmartDevice smartDeviceN = td0.c.n(this.f76721c.getDeviceType(), DiscoveryUtils.a(this.f76721c.getModel(), this.f76721c.getHardwareVersion()));
        if (smartDeviceN == null) {
            return;
        }
        smartDeviceN.invoke(td0.c.l(td0.c.i(this.f76720b, this.f76721c), new ErasePowerConsumptionStatsRequest()), new c("erase emeter stats", asyncHelper));
    }

    private void H8(AsyncHelper asyncHelper) {
        SmartDevice smartDeviceN = td0.c.n(this.f76721c.getDeviceType(), DiscoveryUtils.a(this.f76721c.getModel(), this.f76721c.getHardwareVersion()));
        if (smartDeviceN == null) {
            return;
        }
        smartDeviceN.invoke(td0.c.l(td0.c.i(this.f76720b, this.f76721c), new EraseRuntimeStatsRequest()), new c("erase runtime info", asyncHelper));
    }

    private void I8(AsyncHelper asyncHelper) {
        SmartDevice smartDeviceN = td0.c.n(this.f76721c.getDeviceType(), DiscoveryUtils.a(this.f76721c.getModel(), this.f76721c.getHardwareVersion()));
        if (smartDeviceN == null) {
            return;
        }
        smartDeviceN.invoke(td0.c.l(td0.c.i(this.f76720b, this.f76721c), new DeleteAllScheduledEventsRequest()), new c("erase schedule", asyncHelper));
    }

    private void J8(AsyncHelper asyncHelper) {
        SmartDevice smartDeviceN = td0.c.n(this.f76721c.getDeviceType(), DiscoveryUtils.a(this.f76721c.getModel(), this.f76721c.getHardwareVersion()));
        if (smartDeviceN == null) {
            return;
        }
        smartDeviceN.invoke(td0.c.l(td0.c.i(this.f76720b, this.f76721c), new DeleteAllTimersRequest()), new c("erase timers", asyncHelper));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K8() {
        new Handler(Looper.getMainLooper()).post(new b());
    }

    @Override // gm.d
    public void j() {
        SmartDevice smartDeviceN = td0.c.n(this.f76721c.getDeviceType(), DiscoveryUtils.a(this.f76721c.getModel(), this.f76721c.getHardwareVersion()));
        if (smartDeviceN == null) {
            return;
        }
        smartDeviceN.invoke(td0.c.l(td0.c.i(this.f76720b, this.f76721c), new UnbindCloudRequest()), new c("unbind", null));
    }

    @Override // gm.d
    public void reset() {
        AsyncHelper asyncHelper = new AsyncHelper();
        asyncHelper.setCountDownLatch(6);
        E8(asyncHelper);
        G8(asyncHelper);
        H8(asyncHelper);
        I8(asyncHelper);
        J8(asyncHelper);
        F8(asyncHelper);
        j();
        new Thread(new a(asyncHelper)).start();
    }
}
