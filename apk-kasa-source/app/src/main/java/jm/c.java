package jm;

import android.os.Handler;
import android.os.Looper;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.helpers.AsyncHelper;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.DeleteAllScheduledEventsRequest;
import com.tplinkra.iot.devices.common.DeleteAllTimersRequest;
import com.tplinkra.iot.devices.common.EraseRuntimeStatsRequest;
import com.tplinkra.iot.devices.common.SetDeviceAliasRequest;
import com.tplinkra.iot.devices.common.UnbindCloudRequest;
import com.tplinkra.iot.devices.rangeextender.impl.ResetACLListRequest;
import com.tplinkra.rangeextender.linkie.LinkieRE;
import com.tplinkra.smartplug.linkie.LinkieSmartPlug;

/* JADX INFO: compiled from: SmartREQuickSetupDeviceConfiguredPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<gm.e> implements gm.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    zd0.a f80204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    DeviceContext f80205c;

    /* JADX INFO: compiled from: SmartREQuickSetupDeviceConfiguredPresenter.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AsyncHelper f80206a;

        a(AsyncHelper asyncHelper) {
            this.f80206a = asyncHelper;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f80206a.await();
            c.this.K8();
        }
    }

    /* JADX INFO: compiled from: SmartREQuickSetupDeviceConfiguredPresenter.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.this.C8()) {
                DeviceContextImpl deviceContextImpl = (DeviceContextImpl) c.this.f80205c;
                deviceContextImpl.setDeviceAlias("");
                deviceContextImpl.setIsBoundToCloud(Boolean.FALSE);
                c.this.B8().t5();
            }
        }
    }

    /* JADX INFO: renamed from: jm.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SmartREQuickSetupDeviceConfiguredPresenter.java */
    class C0570c extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f80209c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        AsyncHelper f80210d;

        public C0570c(String str, AsyncHelper asyncHelper) {
            this.f80209c = str;
            this.f80210d = asyncHelper;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.e("SmartREQuickSetupDeviceConfiguredPresenter", this.f80209c + " succeed");
            AsyncHelper asyncHelper = this.f80210d;
            if (asyncHelper != null) {
                asyncHelper.countDown();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse != null && iOTResponse.getException() != null) {
                r.e("SmartREQuickSetupDeviceConfiguredPresenter", this.f80209c + " exception" + iOTResponse.getException().getMessage());
            }
            AsyncHelper asyncHelper = this.f80210d;
            if (asyncHelper != null) {
                asyncHelper.countDown();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse != null) {
                r.e("SmartREQuickSetupDeviceConfiguredPresenter", this.f80209c + " failed" + iOTResponse.getMsg());
            }
            AsyncHelper asyncHelper = this.f80210d;
            if (asyncHelper != null) {
                asyncHelper.countDown();
            }
        }
    }

    public c(zd0.a aVar, DeviceContext deviceContext) {
        this.f80204b = aVar;
        this.f80205c = deviceContext;
    }

    private void D8(AsyncHelper asyncHelper) {
        LinkieSmartPlug linkieSmartPlug = (LinkieSmartPlug) td0.c.n("IOT.SMARTPLUGSWITCH", this.f80205c.getModel());
        if (linkieSmartPlug == null) {
            return;
        }
        linkieSmartPlug.invoke(td0.c.l(td0.c.i(this.f80204b, this.f80205c), new DeleteAllTimersRequest()), new C0570c("delete all timers", asyncHelper));
    }

    private void E8(AsyncHelper asyncHelper) {
        LinkieSmartPlug linkieSmartPlug = (LinkieSmartPlug) td0.c.n("IOT.SMARTPLUGSWITCH", this.f80205c.getModel());
        if (linkieSmartPlug == null) {
            return;
        }
        linkieSmartPlug.invoke(td0.c.l(td0.c.i(this.f80204b, this.f80205c), new DeleteAllScheduledEventsRequest()), new C0570c("delete all scheduled events", asyncHelper));
    }

    private void F8(AsyncHelper asyncHelper) {
        LinkieSmartPlug linkieSmartPlug = (LinkieSmartPlug) td0.c.n("IOT.SMARTPLUGSWITCH", this.f80205c.getModel());
        if (linkieSmartPlug == null) {
            return;
        }
        linkieSmartPlug.invoke(td0.c.l(td0.c.i(this.f80204b, this.f80205c), new EraseRuntimeStatsRequest()), new C0570c("erase runtime stats", asyncHelper));
    }

    private void H8(AsyncHelper asyncHelper) {
        LinkieRE linkieRE = (LinkieRE) td0.c.n(this.f80205c.getDeviceType(), this.f80205c.getModel());
        if (linkieRE == null) {
            return;
        }
        SetDeviceAliasRequest setDeviceAliasRequest = new SetDeviceAliasRequest();
        setDeviceAliasRequest.setAlias("");
        linkieRE.invoke(td0.c.l(td0.c.i(this.f80204b, this.f80205c), setDeviceAliasRequest), new C0570c("set device alias", asyncHelper));
    }

    private void I8(AsyncHelper asyncHelper) {
        LinkieSmartPlug linkieSmartPlug = (LinkieSmartPlug) td0.c.n("IOT.SMARTPLUGSWITCH", this.f80205c.getModel());
        if (linkieSmartPlug == null) {
            return;
        }
        linkieSmartPlug.invoke(td0.c.l(td0.c.i(this.f80204b, this.f80205c), new UnbindCloudRequest()), new C0570c("unbind cloud", asyncHelper));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K8() {
        new Handler(Looper.getMainLooper()).post(new b());
    }

    public void G8(AsyncHelper asyncHelper) {
        LinkieRE linkieRE = (LinkieRE) td0.c.n(this.f80205c.getDeviceType(), this.f80205c.getModel());
        if (linkieRE == null) {
            return;
        }
        linkieRE.invoke(td0.c.l(td0.c.i(this.f80204b, this.f80205c), new ResetACLListRequest()), new C0570c("reset ACL list", asyncHelper));
    }

    @Override // gm.d
    public void j() {
        I8(null);
    }

    @Override // gm.d
    public void reset() {
        AsyncHelper asyncHelper = new AsyncHelper();
        asyncHelper.setCountDownLatch(6);
        F8(asyncHelper);
        D8(asyncHelper);
        E8(asyncHelper);
        I8(asyncHelper);
        H8(asyncHelper);
        G8(asyncHelper);
        new Thread(new a(asyncHelper)).start();
    }
}
