package ha;

import android.util.Log;
import com.tplink.hellotp.util.r;
import com.tplink.libbaseui.base.utils.w;
import com.tplink.smarthome.model.TpTime;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.authentication.impl.RetrieveLocationResponse;
import com.tplinkra.iot.authentication.model.Location;
import java.util.Date;

/* JADX INFO: compiled from: LocationTimeMenuPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class f extends com.tplink.hellotp.ui.mvp.a<e> implements d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f77116c = "f";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private x7.i f77117b;

    /* JADX INFO: compiled from: LocationTimeMenuPresenter.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ vm.f f77118c;

        a(vm.f fVar) {
            this.f77118c = fVar;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a(f.f77116c, "onComplete retrieve location from cloud");
            f.this.F8(((RetrieveLocationResponse) iOTResponse.getData()).getLocation());
            f.this.E();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(f.f77116c, Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(f.f77116c, "onFailed to retrieve location from cloud");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            if (td0.c.q(iOTResponse)) {
                return;
            }
            f.this.F8(this.f77118c.g());
        }
    }

    public f(x7.i iVar) {
        this.f77117b = iVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F8(Location location) {
        if (!vm.i.c(location) && C8()) {
            B8().d0("");
            return;
        }
        Long lValueOf = null;
        if (location != null && location.getUpdatedOn() != null) {
            lValueOf = Long.valueOf(location.getUpdatedOn().getTime());
        }
        if (lValueOf == null || lValueOf.longValue() == 0) {
            return;
        }
        Date date = new Date(lValueOf.longValue());
        TpTime.f(date, x7.i.e());
        if (C8()) {
            B8().d5(TpTime.f(date, x7.i.e()));
        }
    }

    @Override // ha.d
    public void E() {
        String timezoneId = this.f77117b.d().getTimezoneId();
        if (timezoneId == null) {
            timezoneId = "";
        }
        if (C8()) {
            B8().d0(w.a(timezoneId));
        }
    }

    @Override // ha.d
    public void i4() {
        vm.f fVarA = this.f77117b.i().a();
        F8(fVarA.g());
        fVarA.h(new a(fVarA));
    }
}
