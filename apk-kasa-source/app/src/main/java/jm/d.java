package jm;

import com.tplink.hellotp.model.AccountManager;
import com.tplink.hellotp.model.AppSettingsManager;
import com.tplink.hellotp.util.r;
import com.tplink.smarthome.model.TimeZoneInfo;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.authentication.model.Location;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.BindCloudRequest;
import com.tplinkra.iot.devices.common.SetDeviceLocationRequest;
import com.tplinkra.iot.devices.common.SetTimeZoneRequest;
import com.tplinkra.iot.devices.rangeextender.impl.SetLoginCredentialsRequest;
import com.tplinkra.rangeextender.linkie.LinkieRE;
import com.tplinkra.smartplug.linkie.LinkieSmartPlug;
import gm.o;
import gm.p;
import vm.h;
import x7.i;

/* JADX INFO: compiled from: SmartREQuickSetupSetPasswordPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends com.tplink.hellotp.ui.mvp.a<p> implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AppSettingsManager f80212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private zd0.c f80213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private zd0.a f80214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DeviceContext f80215e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TimeZoneInfo f80216f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f80217g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private AccountManager f80218i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private vm.a f80219k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected h f80220o;

    /* JADX INFO: compiled from: SmartREQuickSetupSetPasswordPresenter.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f80221c;

        a(String str) {
            this.f80221c = str;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.e("SmartREQuickSetupSetPasswordPresenter", "RE270 set login credentials success");
            if (d.this.C8()) {
                ((DeviceContextImpl) d.this.f80215e).setUsername("admin");
                ((DeviceContextImpl) d.this.f80215e).setPassword(this.f80221c);
                d.this.B8().Xe();
                d.this.B8().Z0();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.e("SmartREQuickSetupSetPasswordPresenter", "RE270 set login credentials exception");
            if (d.this.C8()) {
                d.this.B8().X7(iOTResponse);
                d.this.B8().Z0();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.e("SmartREQuickSetupSetPasswordPresenter", "RE270 set login credentials failed");
            if (d.this.C8()) {
                d.this.B8().X7(iOTResponse);
                d.this.B8().Z0();
            }
        }
    }

    /* JADX INFO: compiled from: SmartREQuickSetupSetPasswordPresenter.java */
    class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.e("SmartREQuickSetupSetPasswordPresenter", "RE270 set time success");
            d.this.f80220o.q();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.e("SmartREQuickSetupSetPasswordPresenter", "RE270 set time exception" + iOTResponse.getMsg());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.e("SmartREQuickSetupSetPasswordPresenter", "RE270 set time failed" + iOTResponse.getMsg());
        }
    }

    /* JADX INFO: compiled from: SmartREQuickSetupSetPasswordPresenter.java */
    class c extends AndroidResponseHandler {
        c() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.e("SmartREQuickSetupSetPasswordPresenter", "RE270 set dev location success");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.e("SmartREQuickSetupSetPasswordPresenter", "RE270 set dev location exception" + iOTResponse.getMsg());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.e("SmartREQuickSetupSetPasswordPresenter", "RE270 set dev location failed" + iOTResponse.getMsg());
        }
    }

    /* JADX INFO: renamed from: jm.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SmartREQuickSetupSetPasswordPresenter.java */
    class C0571d extends AndroidResponseHandler {
        C0571d() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.e("SmartREQuickSetupSetPasswordPresenter", "RE270: bind succeed");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getException() == null) {
                return;
            }
            r.e("SmartREQuickSetupSetPasswordPresenter", "RE270 : bind onException" + iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse != null) {
                r.e("SmartREQuickSetupSetPasswordPresenter", "RE270 : bind onFail" + iOTResponse.getMsg());
            }
        }
    }

    public d(AppSettingsManager appSettingsManager, zd0.c cVar, zd0.a aVar, DeviceContext deviceContext, TimeZoneInfo timeZoneInfo, String str, AccountManager accountManager, vm.a aVar2, h hVar) {
        this.f80212b = appSettingsManager;
        this.f80213c = cVar;
        this.f80214d = aVar;
        this.f80215e = deviceContext;
        this.f80216f = timeZoneInfo;
        this.f80217g = str;
        this.f80218i = accountManager;
        this.f80219k = aVar2;
        this.f80220o = hVar;
    }

    private void D8(double d11, double d12) {
        SetDeviceLocationRequest setDeviceLocationRequest = new SetDeviceLocationRequest();
        setDeviceLocationRequest.setLongitude(Double.valueOf(d12));
        setDeviceLocationRequest.setLatitude(Double.valueOf(d11));
        LinkieRE linkieRE = (LinkieRE) td0.c.n(this.f80215e.getDeviceType(), this.f80215e.getModel());
        if (linkieRE == null) {
            return;
        }
        linkieRE.invoke(td0.c.l(td0.c.i(this.f80214d, this.f80215e), setDeviceLocationRequest), new c());
    }

    @Override // gm.o
    public void G() {
        Location locationG = i.u().i().a().g();
        if (vm.i.c(locationG)) {
            D8(locationG.getLatitude().doubleValue(), locationG.getLongitude().doubleValue());
        } else {
            this.f80219k.b(this.f80215e, td0.c.o(this.f80214d));
        }
    }

    @Override // gm.o
    public void J0() {
        SetTimeZoneRequest setTimeZoneRequest = new SetTimeZoneRequest();
        setTimeZoneRequest.setTimezoneId(this.f80217g);
        LinkieSmartPlug linkieSmartPlug = (LinkieSmartPlug) td0.c.n("IOT.SMARTPLUGSWITCH", this.f80215e.getModel());
        if (linkieSmartPlug == null) {
            return;
        }
        linkieSmartPlug.invoke(td0.c.l(td0.c.i(this.f80214d, this.f80215e), setTimeZoneRequest), new b());
    }

    @Override // gm.o
    public void b2(String str) {
        LinkieRE linkieRE;
        try {
            linkieRE = (LinkieRE) td0.c.n(this.f80215e.getDeviceType(), this.f80215e.getModel());
        } catch (UnknownDeviceException e11) {
            e11.printStackTrace();
            linkieRE = null;
        }
        if (linkieRE != null) {
            B8().t();
            ((DeviceContextImpl) this.f80215e).setIsLocal(Boolean.TRUE);
            IOTContext iOTContextI = td0.c.i(this.f80214d, this.f80215e);
            SetLoginCredentialsRequest setLoginCredentialsRequest = new SetLoginCredentialsRequest();
            setLoginCredentialsRequest.setUsername("admin");
            setLoginCredentialsRequest.setPassword(str);
            linkieRE.invoke(td0.c.l(iOTContextI, setLoginCredentialsRequest), new a(str));
        }
    }

    @Override // gm.o
    public void m3() {
        LinkieRE linkieRE;
        if (!this.f80214d.c0() || (linkieRE = (LinkieRE) td0.c.n(this.f80215e.getDeviceType(), this.f80215e.getModel())) == null) {
            return;
        }
        BindCloudRequest bindCloudRequest = new BindCloudRequest();
        bindCloudRequest.setUsername(this.f80214d.E());
        bindCloudRequest.setPassword(this.f80214d.P());
        linkieRE.invoke(td0.c.l(td0.c.i(this.f80214d, this.f80215e), bindCloudRequest), new C0571d());
    }
}
