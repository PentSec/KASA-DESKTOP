package ha;

import android.text.TextUtils;
import android.util.Log;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTResponse;

/* JADX INFO: compiled from: SetTimeZonePresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class i extends com.tplink.hellotp.ui.mvp.a<h> implements g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f77120c = "i";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private x7.i f77121b;

    /* JADX INFO: compiled from: SetTimeZonePresenter.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f77122c;

        a(String str) {
            this.f77122c = str;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (i.this.C8()) {
                i.this.B8().v(false);
                i.this.B8().d0(this.f77122c);
                l00.c.b();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(i.f77120c, Log.getStackTraceString(iOTResponse.getException()));
            if (i.this.C8()) {
                i.this.B8().v(false);
                i.this.B8().h(iOTResponse);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(i.f77120c, "onFailed to set Timezone");
            if (i.this.C8()) {
                i.this.B8().v(false);
                i.this.B8().h(iOTResponse);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            if (i.this.C8()) {
                i.this.B8().v(false);
            }
        }
    }

    public i(x7.i iVar) {
        this.f77121b = iVar;
    }

    @Override // ha.g
    public void E() {
        String timezoneId = this.f77121b.d().getTimezoneId();
        if (TextUtils.isEmpty(timezoneId)) {
            r.g(f77120c, "timezone is not available.");
        } else if (C8()) {
            B8().d0(timezoneId);
        }
    }

    @Override // ha.g
    public void r2(String str) {
        try {
            if (C8()) {
                B8().v(true);
            }
            this.f77121b.d().l(this.f77121b.c().getSavedDevices(), str, new a(str));
        } catch (UnknownDeviceException e11) {
            r.b(f77120c, Log.getStackTraceString(e11));
        }
    }
}
