package f9;

import android.util.Log;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iotclient.ClientFactory;
import com.tplinkra.legalese.impl.LogUserConsentRequest;
import com.tplinkra.legalese.impl.LogUserConsentResponse;
import com.tplinkra.legalese.model.UserConsent;

/* JADX INFO: compiled from: ElectiveConsentsPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends com.tplink.hellotp.ui.mvp.a<c> implements b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f75900d = "d";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private rh.b f75901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private zd0.a f75902c;

    /* JADX INFO: compiled from: ElectiveConsentsPresenter.java */
    class a extends com.tplink.hellotp.util.c {
        a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (td0.c.q(iOTResponse)) {
                d.this.f75901b.g(((LogUserConsentResponse) iOTResponse.getData()).getUserConsent());
                if (d.this.C8()) {
                    d.this.B8().u0();
                }
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(d.f75900d, Log.getStackTraceString(iOTResponse.getException()));
            if (d.this.C8()) {
                d.this.B8().u0();
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(d.f75900d, "log user consent failed " + iOTResponse.getMsg());
            if (d.this.C8()) {
                d.this.B8().u0();
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
        }
    }

    public d(zd0.a aVar, rh.b bVar) {
        this.f75901b = bVar;
        this.f75902c = aVar;
    }

    @Override // f9.b
    public void x5(UserConsent userConsent) {
        LogUserConsentRequest logUserConsentRequest = new LogUserConsentRequest();
        logUserConsentRequest.setUserConsent(userConsent);
        UserContext userContextO = td0.c.o(this.f75902c);
        ClientFactory.getLegaleseClient().invoke(IOTRequest.builder().withUserContext(userContextO).withRequest(logUserConsentRequest).build(), new a(new b.C0358b().j(userContextO).i(Boolean.FALSE).f()));
    }
}
