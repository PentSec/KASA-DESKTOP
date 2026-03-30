package sl;

import androidx.annotation.Nullable;
import com.tplink.hellotp.features.powerstats.CallType;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.helpers.AsyncHelper;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.GetRuntimeDailyStatsRequest;
import com.tplinkra.iot.devices.common.GetRuntimeDailyStatsResponse;

/* JADX INFO: compiled from: RunTimePresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<sl.b> implements sl.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ql.a f89333b = new ql.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    zd0.a f89334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    DeviceContext f89335d;

    /* JADX INFO: compiled from: RunTimePresenter.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AsyncHelper f89336a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ql.a f89337b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CallType f89338c;

        a(AsyncHelper asyncHelper, ql.a aVar, CallType callType) {
            this.f89336a = asyncHelper;
            this.f89337b = aVar;
            this.f89338c = callType;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f89336a.await();
            c.this.G8(this.f89337b, this.f89338c);
        }
    }

    /* JADX INFO: compiled from: RunTimePresenter.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AsyncHelper f89340a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ql.a f89341b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CallType f89342c;

        b(AsyncHelper asyncHelper, ql.a aVar, CallType callType) {
            this.f89340a = asyncHelper;
            this.f89341b = aVar;
            this.f89342c = callType;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f89340a.await();
            c.this.G8(this.f89341b, this.f89342c);
        }
    }

    /* JADX INFO: renamed from: sl.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RunTimePresenter.java */
    class C0728c extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        AsyncHelper f89344d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        ql.a f89345e;

        public C0728c(AsyncHelper asyncHelper, ql.a aVar, com.tplink.hellotp.util.b bVar) {
            super(bVar);
            this.f89344d = asyncHelper;
            this.f89345e = aVar;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            r.e("RunTimePresenter", "get power stats succeed");
            if (this.f89344d == null || iOTResponse == null || iOTResponse.getData() == null || !(iOTResponse.getData() instanceof GetRuntimeDailyStatsResponse)) {
                return;
            }
            this.f89345e.o(((GetRuntimeDailyStatsResponse) iOTResponse.getData()).getStats());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (!c.this.C8() || iOTResponse.getException() == null) {
                return;
            }
            c.this.B8().b(iOTResponse.getException().getMessage());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (c.this.C8()) {
                c.this.B8().b(iOTResponse.getMsg());
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            AsyncHelper asyncHelper = this.f89344d;
            if (asyncHelper != null) {
                asyncHelper.countDown();
            }
        }
    }

    public c(zd0.a aVar, DeviceContext deviceContext) {
        this.f89334c = aVar;
        this.f89335d = deviceContext;
    }

    private void E8(int i11, int i12, AsyncHelper asyncHelper) {
        AbstractSmartDevice abstractSmartDeviceJ8 = J8();
        if (abstractSmartDeviceJ8 == null) {
            return;
        }
        GetRuntimeDailyStatsRequest getRuntimeDailyStatsRequest = new GetRuntimeDailyStatsRequest();
        getRuntimeDailyStatsRequest.setYear(Integer.valueOf(i11));
        getRuntimeDailyStatsRequest.setMonth(Integer.valueOf(i12));
        IOTContext iOTContextI = td0.c.i(this.f89334c, this.f89335d);
        abstractSmartDeviceJ8.invoke(td0.c.l(iOTContextI, getRuntimeDailyStatsRequest), new C0728c(asyncHelper, this.f89333b, new b.C0358b().g(this.f89335d).j(iOTContextI.getUserContext()).i(Boolean.TRUE).f()));
    }

    private void F8() {
        this.f89333b.p();
        if (this.f89333b.m()) {
            I8(this.f89333b, CallType.runtime);
        } else {
            H8(this.f89333b, CallType.runtime);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G8(ql.a aVar, CallType callType) {
        aVar.a();
        if (C8()) {
            B8().N1(new ql.b(aVar, callType));
        }
    }

    private void H8(ql.a aVar, CallType callType) {
        AsyncHelper asyncHelper = new AsyncHelper();
        asyncHelper.setCountDownLatch(1);
        E8(aVar.h(), aVar.g(), asyncHelper);
        new Thread(new b(asyncHelper, aVar, callType)).start();
    }

    private void I8(ql.a aVar, CallType callType) {
        AsyncHelper asyncHelper = new AsyncHelper();
        asyncHelper.setCountDownLatch(2);
        if (aVar.n()) {
            E8(aVar.j(), aVar.i(), asyncHelper);
            E8(aVar.h(), aVar.g(), asyncHelper);
        } else {
            E8(aVar.h(), aVar.i(), asyncHelper);
            E8(aVar.h(), aVar.g(), asyncHelper);
        }
        new Thread(new a(asyncHelper, aVar, callType)).start();
    }

    @Nullable
    private AbstractSmartDevice J8() {
        try {
            return (AbstractSmartDevice) DeviceFactory.resolve("IOT.SMARTPLUGSWITCH", this.f89335d.getModel());
        } catch (UnknownDeviceException e11) {
            r.c("RunTimePresenter", "Failed to resolve device", e11);
            return null;
        }
    }

    @Override // sl.a
    public void i() {
        F8();
    }
}
