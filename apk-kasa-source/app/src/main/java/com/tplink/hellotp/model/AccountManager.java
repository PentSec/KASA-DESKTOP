package com.tplink.hellotp.model;

import android.util.Log;
import androidx.annotation.WorkerThread;
import com.tplink.hellotp.util.r;
import com.tplink.smarthome.model.TimeZoneInfo;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.authentication.model.Location;
import com.tplinkra.tplink.appserver.AppServer;
import com.tplinkra.tplink.appserver.AppServerFactory;
import com.tplinkra.tplink.appserver.impl.ResendRegEmailRequest;
import vm.e;
import vm.f;
import vm.h;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class AccountManager {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static AccountManager f21551d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AppServer f21552a = AppServerFactory.getInstance();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private h f21553b = i.u().i().b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f f21554c = i.u().i().a();

    class a extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Location f21555b;

        a(Location location) {
            this.f21555b = location;
        }

        @Override // vm.e, android.location.LocationListener
        public void onLocationChanged(android.location.Location location) {
            r.e("AccountManger", "update location. Lat " + location.getLatitude() + " Lon " + location.getLongitude());
            this.f21555b.setLongitude(Double.valueOf(location.getLongitude()));
            this.f21555b.setLatitude(Double.valueOf(location.getLatitude()));
            AccountManager.this.b(this.f21555b);
        }
    }

    class b extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Location f21557c;

        b(Location location) {
            this.f21557c = location;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a("AccountManger", String.format("onComplete Update location with new lat %s and lon %s", String.valueOf(this.f21557c.getLatitude()), String.valueOf(this.f21557c.getLongitude())));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b("AccountManger", Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b("AccountManger", "onFailed create or update location lat long");
        }
    }

    class c extends AndroidResponseHandler {
        c() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.e("AccountManger", "onComplete create or update location timezone");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b("AccountManger", Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b("AccountManger", "onFailed create or update location timezone");
        }
    }

    private AccountManager() {
    }

    public static AccountManager getInstance() {
        if (f21551d == null) {
            f21551d = new AccountManager();
        }
        return f21551d;
    }

    public void a() {
        Location locationG = this.f21554c.g();
        if (locationG == null) {
            locationG = new Location();
        }
        locationG.setTimezoneId(new TimeZoneInfo(i.e()).getTimezoneId());
        this.f21553b.s().a(new a(locationG)).b();
    }

    @Deprecated
    public void b(Location location) {
        if (location == null) {
            return;
        }
        r.e("AccountManger", "saveLocationInfo() - Write location");
        this.f21554c.e(location, new b(location));
    }

    public void c(String str) {
        Location locationG = this.f21554c.g();
        if (locationG == null) {
            locationG = new Location();
        }
        locationG.setTimezoneId(str);
        this.f21554c.e(locationG, new c());
        r.a("AccountManger", "update location with new timezone: " + str);
    }

    @WorkerThread
    public IOTResponse d(String str) {
        r.e("AccountManger", "Send verification email");
        ResendRegEmailRequest resendRegEmailRequest = new ResendRegEmailRequest();
        resendRegEmailRequest.setEmail(str);
        resendRegEmailRequest.setLocale(com.tplink.common.h.f());
        resendRegEmailRequest.setAppServerUrl(zd0.a.r().u());
        return this.f21552a.invoke(IOTRequest.builder().withRequest(resendRegEmailRequest).build());
    }
}
