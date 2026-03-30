package com.tplink.hellotp.features.appsettings.location;

import android.app.Activity;
import android.util.Log;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.model.AppSettingsManager;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.authentication.model.Location;
import vm.e;
import vm.f;
import vm.h;

/* JADX INFO: compiled from: SyncLocationDialogPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<b> implements com.tplink.hellotp.features.appsettings.location.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f12230f = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f12231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AppSettingsManager f12232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AppManager f12233d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f f12234e;

    /* JADX INFO: compiled from: SyncLocationDialogPresenter.java */
    class a extends e {

        /* JADX INFO: renamed from: com.tplink.hellotp.features.appsettings.location.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SyncLocationDialogPresenter.java */
        class C0239a extends AndroidResponseHandler {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Location f12236c;

            C0239a(Location location) {
                this.f12236c = location;
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void d(IOTResponse iOTResponse) {
                try {
                    c.this.f12232c.j(c.this.f12233d.getSavedDevices(), this.f12236c, null);
                } catch (UnknownDeviceException e11) {
                    r.b(c.f12230f, Log.getStackTraceString(e11));
                }
                if (c.this.C8()) {
                    c.this.B8().gg();
                    c.this.B8().b8(false);
                }
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void f(IOTResponse iOTResponse) {
                r.b(c.f12230f, Log.getStackTraceString(iOTResponse.getException()));
                if (c.this.C8()) {
                    c.this.B8().b8(false);
                    c.this.B8().h(iOTResponse);
                }
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void g(IOTResponse iOTResponse) {
                r.b(c.f12230f, "onFailed create or update location lat long");
                if (c.this.C8()) {
                    c.this.B8().b8(false);
                    c.this.B8().h(iOTResponse);
                }
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void h(IOTResponse iOTResponse) {
                if (c.this.C8()) {
                    c.this.B8().b8(false);
                }
            }
        }

        a() {
        }

        @Override // vm.e, android.location.LocationListener
        public void onLocationChanged(android.location.Location location) {
            Location location2 = new Location();
            location2.setLatitude(Double.valueOf(location.getLatitude()));
            location2.setLongitude(Double.valueOf(location.getLongitude()));
            r.e(c.f12230f, "saveLocationInfo() - Write location");
            c.this.f12234e.e(location2, new C0239a(location2));
        }
    }

    public c(h hVar, AppSettingsManager appSettingsManager, AppManager appManager, f fVar) {
        this.f12231b = hVar;
        this.f12232c = appSettingsManager;
        this.f12233d = appManager;
        this.f12234e = fVar;
    }

    private void H8() {
        if (C8()) {
            B8().b8(true);
        }
        this.f12231b.s().a(new a()).b();
    }

    @Override // com.tplink.hellotp.features.appsettings.location.a
    public void W6() {
        boolean zK = this.f12231b.k();
        boolean zL = this.f12231b.l();
        if (C8() && !zK) {
            B8().ge();
        } else if (zL || !C8()) {
            H8();
        } else {
            B8().N2();
        }
    }

    @Override // com.tplink.hellotp.features.appsettings.location.a
    public void i0(Activity activity) {
        this.f12231b.i(activity);
    }
}
