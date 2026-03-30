package ct;

import android.util.Log;
import com.tplink.hellotp.features.accountmanagement.electiveconsent.ElectiveConsentType;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iotclient.ClientFactory;
import com.tplinkra.legalese.impl.LogUserConsentRequest;
import com.tplinkra.legalese.impl.LogUserConsentResponse;
import com.tplinkra.legalese.impl.RetrieveUserConsentRequest;
import com.tplinkra.legalese.impl.RetrieveUserConsentResponse;
import com.tplinkra.legalese.model.ConsentEntry;
import com.tplinkra.legalese.model.UserConsent;

/* JADX INFO: compiled from: PrivacyPreferencePresenter.java */
/* JADX INFO: loaded from: classes4.dex */
public class d extends com.tplink.hellotp.ui.mvp.a<ct.b> implements ct.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f74034d = "d";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private rh.b f74035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private zd0.a f74036c;

    /* JADX INFO: compiled from: PrivacyPreferencePresenter.java */
    class a extends com.tplink.hellotp.util.c {
        a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (td0.c.q(iOTResponse)) {
                UserConsent userConsent = ((RetrieveUserConsentResponse) iOTResponse.getData()).getUserConsent();
                d.this.f74035b.g(userConsent);
                d.this.G8(f9.a.c(userConsent, ElectiveConsentType.ANONYMOUS_ANALYTICS), f9.a.c(userConsent, ElectiveConsentType.BUG_REPORTS));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.c(d.f74034d, "retrieve latest user consent failed", iOTResponse.getException());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a(d.f74034d, "retrieve latest user consent failed");
        }
    }

    /* JADX INFO: compiled from: PrivacyPreferencePresenter.java */
    class b extends com.tplink.hellotp.util.c {
        b(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (!td0.c.q(iOTResponse)) {
                if (d.this.C8()) {
                    d.this.B8().D1();
                }
            } else {
                d.this.f74035b.g(((LogUserConsentResponse) iOTResponse.getData()).getUserConsent());
                if (d.this.C8()) {
                    d.this.B8().G1();
                }
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(d.f74034d, Log.getStackTraceString(iOTResponse.getException()));
            if (d.this.C8()) {
                d.this.B8().D1();
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(d.f74034d, "log user consent failed " + iOTResponse.getMsg());
            if (d.this.C8()) {
                d.this.B8().D1();
            }
        }
    }

    public d(zd0.a aVar, rh.b bVar) {
        this.f74035b = bVar;
        this.f74036c = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G8(ConsentEntry consentEntry, ConsentEntry consentEntry2) {
        if (consentEntry == null || consentEntry2 == null || !C8()) {
            return;
        }
        B8().E9(f9.a.d(consentEntry), f9.a.d(consentEntry2));
    }

    @Override // ct.a
    public void O7(boolean z11, boolean z12) {
        ConsentEntry consentEntryB = f9.a.b(ElectiveConsentType.ANONYMOUS_ANALYTICS, z11, this.f74036c);
        UserConsent userConsentBuild = UserConsent.builder().consentEntry(consentEntryB).consentEntry(f9.a.b(ElectiveConsentType.BUG_REPORTS, z12, this.f74036c)).build();
        if (!this.f74036c.c0() || !this.f74036c.k0()) {
            this.f74035b.g(userConsentBuild);
            if (C8()) {
                B8().G1();
                return;
            }
            return;
        }
        LogUserConsentRequest logUserConsentRequest = new LogUserConsentRequest();
        logUserConsentRequest.setUserConsent(userConsentBuild);
        UserContext userContextO = td0.c.o(this.f74036c);
        ClientFactory.getLegaleseClient().invoke(IOTRequest.builder().withUserContext(userContextO).withRequest(logUserConsentRequest).build(), new b(new b.C0358b().j(userContextO).i(Boolean.FALSE).f()));
    }

    @Override // ct.a
    public void q4() {
        UserConsent userConsentC = this.f74035b.c();
        G8(f9.a.c(userConsentC, ElectiveConsentType.ANONYMOUS_ANALYTICS), f9.a.c(userConsentC, ElectiveConsentType.BUG_REPORTS));
        if (this.f74036c.c0() && this.f74036c.k0()) {
            RetrieveUserConsentRequest retrieveUserConsentRequest = new RetrieveUserConsentRequest();
            retrieveUserConsentRequest.setId("latest");
            UserContext userContextO = td0.c.o(this.f74036c);
            ClientFactory.getLegaleseClient().invoke(IOTRequest.builder().withUserContext(userContextO).withRequest(retrieveUserConsentRequest).build(), new a(new b.C0358b().j(userContextO).i(Boolean.FALSE).f()));
        }
    }
}
