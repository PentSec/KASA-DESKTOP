package ra;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.Action;
import com.tplinkra.iot.devices.common.CreateTimerRequest;
import com.tplinkra.iot.devices.common.CreateTimerResponse;
import com.tplinkra.iot.devices.common.DeleteAllTimersRequest;
import com.tplinkra.iot.devices.common.GetTimersRequest;
import com.tplinkra.iot.devices.common.GetTimersResponse;
import com.tplinkra.iot.devices.common.Timer;
import com.tplinkra.iot.devices.common.UpdateTimerRequest;
import java.util.List;

/* JADX INFO: compiled from: DeviceCountDownPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<ra.b> implements ra.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f87808f = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f87809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f87810c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AppManager f87811d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DeviceContext f87812e = getDeviceContext();

    /* JADX INFO: compiled from: DeviceCountDownPresenter.java */
    class a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Timer f87813d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, Timer timer) {
            super(bVar);
            this.f87813d = timer;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            c.this.G8(this.f87813d);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (iOTResponse == null || iOTResponse.getException() == null || !c.this.C8()) {
                return;
            }
            r.b(c.f87808f, r.d(iOTResponse.getException()));
            c.this.B8().b(iOTResponse.getException().getMessage());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f87808f, "onFailed to delete rules");
            if (iOTResponse == null || TextUtils.isEmpty(iOTResponse.getMsg()) || !c.this.C8()) {
                return;
            }
            c.this.B8().b(iOTResponse.getMsg());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            if (c.this.C8()) {
                c.this.B8().onFinish();
            }
        }
    }

    /* JADX INFO: compiled from: DeviceCountDownPresenter.java */
    class b extends com.tplink.hellotp.util.c {
        b(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (iOTResponse == null || iOTResponse.getData() == null || !c.this.C8()) {
                return;
            }
            GetTimersResponse getTimersResponse = (GetTimersResponse) iOTResponse.getData();
            Timer timer = new Timer();
            timer.setEnable(Boolean.FALSE);
            timer.setAction(Action.ON);
            timer.setDelay(1800);
            timer.setRemain(1800);
            if (getTimersResponse != null && getTimersResponse.getTimers() != null) {
                List<Timer> timers = getTimersResponse.getTimers();
                if (!timers.isEmpty()) {
                    timer = timers.get(0);
                }
            }
            c.this.B8().I3(timer);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (iOTResponse == null || iOTResponse.getException() == null || !c.this.C8()) {
                return;
            }
            c.this.B8().b(iOTResponse.getException().getMessage());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || TextUtils.isEmpty(iOTResponse.getMsg()) || !c.this.C8()) {
                return;
            }
            c.this.B8().b(iOTResponse.getMsg());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            if (c.this.C8()) {
                c.this.B8().onFinish();
            }
        }
    }

    /* JADX INFO: renamed from: ra.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DeviceCountDownPresenter.java */
    class C0701c extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Timer f87816d;

        public C0701c(Timer timer, com.tplink.hellotp.util.b bVar) {
            super(bVar);
            this.f87816d = timer;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (iOTResponse != null) {
                if (iOTResponse.getData() != null && (iOTResponse.getData() instanceof CreateTimerResponse)) {
                    this.f87816d.setId(((CreateTimerResponse) iOTResponse.getData()).getId());
                }
                if (c.this.C8()) {
                    c.this.B8().I3(this.f87816d);
                }
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (iOTResponse == null || iOTResponse.getException() == null || !c.this.C8()) {
                return;
            }
            c.this.B8().b(iOTResponse.getException().getMessage());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || TextUtils.isEmpty(iOTResponse.getMsg()) || !c.this.C8()) {
                return;
            }
            c.this.B8().b(iOTResponse.getMsg());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            if (c.this.C8()) {
                c.this.B8().onFinish();
            }
        }
    }

    public c(zd0.a aVar, String str, AppManager appManager) {
        this.f87809b = aVar;
        this.f87810c = str;
        this.f87811d = appManager;
    }

    private void D8() {
        IOTRequest iOTRequestL = td0.c.l(td0.c.i(this.f87809b, this.f87812e), new GetTimersRequest());
        AbstractSmartDevice abstractSmartDeviceJ8 = J8();
        if (abstractSmartDeviceJ8 == null) {
            return;
        }
        abstractSmartDeviceJ8.invoke(iOTRequestL, new b(new b.C0358b().g(this.f87812e).j(td0.c.o(this.f87809b)).i(Boolean.TRUE).f()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G8(Timer timer) {
        IOTContext iOTContextI = td0.c.i(this.f87809b, this.f87812e);
        CreateTimerRequest createTimerRequest = new CreateTimerRequest();
        timer.setName("add timer");
        createTimerRequest.setTimer(timer);
        IOTRequest iOTRequestL = td0.c.l(iOTContextI, createTimerRequest);
        AbstractSmartDevice abstractSmartDeviceJ8 = J8();
        if (abstractSmartDeviceJ8 == null) {
            return;
        }
        abstractSmartDeviceJ8.invoke(iOTRequestL, new C0701c(timer, new b.C0358b().g(this.f87812e).j(td0.c.o(this.f87809b)).i(Boolean.TRUE).f()));
    }

    private void H8(AndroidResponseHandler androidResponseHandler) {
        IOTContext iOTContextI = td0.c.i(this.f87809b, this.f87812e);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextI).withRequest(new DeleteAllTimersRequest()).build();
        AbstractSmartDevice abstractSmartDeviceJ8 = J8();
        if (abstractSmartDeviceJ8 == null) {
            return;
        }
        abstractSmartDeviceJ8.invoke(iOTRequestBuild, androidResponseHandler);
    }

    private void I8(Timer timer) {
        IOTContext iOTContextI = td0.c.i(this.f87809b, this.f87812e);
        UpdateTimerRequest updateTimerRequest = new UpdateTimerRequest();
        updateTimerRequest.setTimer(timer);
        IOTRequest iOTRequestL = td0.c.l(iOTContextI, updateTimerRequest);
        AbstractSmartDevice abstractSmartDeviceJ8 = J8();
        if (abstractSmartDeviceJ8 == null) {
            return;
        }
        abstractSmartDeviceJ8.invoke(iOTRequestL, new C0701c(timer, new b.C0358b().g(this.f87812e).j(td0.c.o(this.f87809b)).i(Boolean.TRUE).f()));
    }

    @Nullable
    private AbstractSmartDevice J8() {
        try {
            return (AbstractSmartDevice) DeviceFactory.resolve("IOT.SMARTPLUGSWITCH", this.f87812e.getModel());
        } catch (UnknownDeviceException e11) {
            r.c(f87808f, "Failed to resolve device", e11);
            return null;
        }
    }

    @Nullable
    private DeviceContext getDeviceContext() {
        if (TextUtils.isEmpty(this.f87810c)) {
            return null;
        }
        return this.f87811d.z(this.f87810c);
    }

    @Override // ra.a
    public void U3() {
        if (this.f87812e == null) {
            return;
        }
        D8();
    }

    @Override // ra.a
    public void m2(Timer timer) {
        if (timer == null || this.f87812e == null) {
            return;
        }
        if (TextUtils.isEmpty(timer.getId())) {
            H8(new a(new b.C0358b().g(this.f87812e).j(td0.c.o(this.f87809b)).i(Boolean.TRUE).f(), timer));
        } else {
            I8(timer);
        }
    }
}
