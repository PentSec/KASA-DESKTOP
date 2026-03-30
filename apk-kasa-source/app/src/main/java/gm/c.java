package gm;

import android.text.TextUtils;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.model.AppSettingsManager;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.util.r;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.authentication.model.Location;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.common.BindCloudRequest;
import com.tplinkra.iot.devices.common.SetDeviceAliasRequest;
import com.tplinkra.iot.devices.common.SetDeviceLocationRequest;
import com.tplinkra.iot.devices.common.SetTimeZoneRequest;

/* JADX INFO: compiled from: QuickSetupChangeAliasPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<gm.b> implements gm.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    AppSettingsManager f76707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    vm.h f76708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f76709d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    vm.a f76710e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Location f76711f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    zd0.a f76712g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    UserContext f76713i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    DeviceContext f76714k;

    /* JADX INFO: compiled from: QuickSetupChangeAliasPresenter.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f76715c;

        a(String str) {
            this.f76715c = str;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.e("QuickSetupChangeAliasPresenter", "succeed");
            if (!c.this.C8() || iOTResponse == null) {
                return;
            }
            c.this.B8().q6();
            ((DeviceContextImpl) c.this.f76714k).setDeviceAlias(this.f76715c);
            if (DeviceType.getDeviceTypeFrom(c.this.f76714k) != DeviceType.EXTENDER_SMART_PLUG) {
                c.this.G8();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.e("QuickSetupChangeAliasPresenter", "exception" + iOTResponse.getException().getMessage());
            if (c.this.C8()) {
                c.this.B8().N7();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b("QuickSetupChangeAliasPresenter", " failed " + iOTResponse.getMsg());
            DeviceContext deviceContext = c.this.f76714k;
            if (deviceContext != null && !TextUtils.isEmpty(deviceContext.getUsername()) && !TextUtils.isEmpty(c.this.f76714k.getPassword())) {
                r.b("QuickSetupChangeAliasPresenter", "After Set Alias DeviceContext is: username/password: " + c.this.f76714k.getUsername() + SSLClient.WHITE_SPACE + c.this.f76714k.getPassword());
            }
            if (c.this.C8()) {
                c.this.B8().N7();
            }
        }
    }

    /* JADX INFO: compiled from: QuickSetupChangeAliasPresenter.java */
    class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.e("QuickSetupChangeAliasPresenter", "bind succeed");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getException() == null) {
                return;
            }
            r.e("QuickSetupChangeAliasPresenter", "bind onException" + iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse != null) {
                r.e("QuickSetupChangeAliasPresenter", "bind onFail" + iOTResponse.getMsg());
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            c cVar = c.this;
            cVar.H8(cVar.f76714k, iOTResponse);
        }
    }

    /* JADX INFO: renamed from: gm.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: QuickSetupChangeAliasPresenter.java */
    class C0506c extends AndroidResponseHandler {
        C0506c() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.e("QuickSetupChangeAliasPresenter", "setTimeZone: onComplete");
            c.this.f76708c.q();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b("QuickSetupChangeAliasPresenter", "setTimeZone: onException" + iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b("QuickSetupChangeAliasPresenter", "setTimeZone: onFailed" + iOTResponse.getMsg());
        }
    }

    /* JADX INFO: compiled from: QuickSetupChangeAliasPresenter.java */
    class d extends AndroidResponseHandler {
        d() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.e("QuickSetupChangeAliasPresenter", "set dev location success");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.e("QuickSetupChangeAliasPresenter", "set dev location exception" + iOTResponse.getMsg());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.e("QuickSetupChangeAliasPresenter", "set dev location failed" + iOTResponse.getMsg());
        }
    }

    public c(AppSettingsManager appSettingsManager, vm.h hVar, String str, vm.a aVar, Location location, zd0.a aVar2, UserContext userContext, DeviceContext deviceContext) {
        this.f76707b = appSettingsManager;
        this.f76708c = hVar;
        this.f76709d = str;
        this.f76710e = aVar;
        this.f76711f = location;
        this.f76712g = aVar2;
        this.f76713i = userContext;
        this.f76714k = deviceContext;
    }

    private void D8(double d11, double d12) {
        SmartDevice smartDeviceN = td0.c.n(this.f76714k.getDeviceType(), td0.c.t(this.f76714k.getModel()));
        if (smartDeviceN == null) {
            return;
        }
        SetDeviceLocationRequest setDeviceLocationRequest = new SetDeviceLocationRequest();
        setDeviceLocationRequest.setLongitude(Double.valueOf(d12));
        setDeviceLocationRequest.setLatitude(Double.valueOf(d11));
        smartDeviceN.invoke(td0.c.l(td0.c.i(this.f76712g, this.f76714k), setDeviceLocationRequest), new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G8() {
        SmartDevice smartDeviceN;
        if (!this.f76712g.c0() || (smartDeviceN = td0.c.n(this.f76714k.getDeviceType(), td0.c.t(this.f76714k.getModel()))) == null) {
            return;
        }
        BindCloudRequest bindCloudRequest = new BindCloudRequest();
        bindCloudRequest.setUsername(this.f76712g.E());
        bindCloudRequest.setPassword(this.f76712g.P());
        smartDeviceN.invoke(td0.c.l(td0.c.i(this.f76712g, this.f76714k), bindCloudRequest), new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H8(DeviceContext deviceContext, IOTResponse iOTResponse) {
        com.tplink.hellotp.tpanalytics.a.c(com.tplink.hellotp.tpanalytics.b.c().i("device_control").e(FirebaseAnalytics.Param.METHOD, AbstractSmartDevice.bindCloud).c("error_code", AnalyticsUtil.e(iOTResponse)).e("context", ResetParams.ON_BOARDING).g(AnalyticsUtil.a(deviceContext)).h());
    }

    @Override // gm.a
    public void G() {
        if (vm.i.c(this.f76711f)) {
            D8(this.f76711f.getLatitude().doubleValue(), this.f76711f.getLongitude().doubleValue());
        } else {
            this.f76710e.b(this.f76714k, this.f76713i);
        }
    }

    @Override // gm.a
    public void Q4() {
        SmartDevice smartDeviceN = td0.c.n(this.f76714k.getDeviceType(), td0.c.t(this.f76714k.getModel()));
        if (smartDeviceN == null) {
            return;
        }
        SetTimeZoneRequest setTimeZoneRequest = new SetTimeZoneRequest();
        setTimeZoneRequest.setTimezoneId(this.f76709d);
        smartDeviceN.invoke(td0.c.l(td0.c.i(this.f76712g, this.f76714k), setTimeZoneRequest), new C0506c());
    }

    @Override // gm.a
    public void j3(String str) {
        r.e("QuickSetupChangeAliasPresenter", "change alias");
        SmartDevice smartDeviceN = td0.c.n(this.f76714k.getDeviceType(), td0.c.t(this.f76714k.getModel()));
        if (smartDeviceN == null) {
            return;
        }
        SetDeviceAliasRequest setDeviceAliasRequest = new SetDeviceAliasRequest();
        setDeviceAliasRequest.setAlias(str);
        smartDeviceN.invoke(td0.c.l(td0.c.i(this.f76712g, this.f76714k), setDeviceAliasRequest), new a(str));
    }
}
