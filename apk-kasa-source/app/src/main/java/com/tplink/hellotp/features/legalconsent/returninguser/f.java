package com.tplink.hellotp.features.legalconsent.returninguser;

import android.util.Log;
import com.tplink.hellotp.features.accountmanagement.electiveconsent.ElectiveConsentType;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iotclient.ClientFactory;
import com.tplinkra.iotclient.CloudClient;
import com.tplinkra.legalese.impl.LogUserConsentRequest;
import com.tplinkra.legalese.impl.LogUserConsentResponse;
import com.tplinkra.legalese.model.UserConsent;

/* JADX INFO: compiled from: TermsOfUseUpdatedPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class f extends com.tplink.hellotp.ui.mvp.a<e> implements d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f17954g = "f";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f17955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CloudClient f17956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private rh.b f17957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private e9.c f17958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private UserContext f17959f;

    /* JADX INFO: compiled from: TermsOfUseUpdatedPresenter.java */
    class a extends com.tplink.hellotp.util.c {
        a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (!td0.c.q(iOTResponse)) {
                if (f.this.C8()) {
                    f.this.B8().y7();
                }
            } else {
                f.this.f17957d.g(((LogUserConsentResponse) iOTResponse.getData()).getUserConsent());
                if (f.this.C8()) {
                    f.this.B8().W4();
                }
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(f.f17954g, Log.getStackTraceString(iOTResponse.getException()));
            if (f.this.C8()) {
                f.this.B8().y7();
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(f.f17954g, "log user consent failed " + iOTResponse.getMsg());
            if (f.this.C8()) {
                f.this.B8().y7();
            }
        }
    }

    public f(zd0.a aVar, CloudClient cloudClient, rh.b bVar, e9.c cVar) {
        this.f17955b = aVar;
        this.f17956c = cloudClient;
        this.f17957d = bVar;
        this.f17958e = cVar;
        this.f17959f = td0.c.o(aVar);
    }

    @Override // com.tplink.hellotp.features.legalconsent.returninguser.d
    public void V0(boolean z11) {
        UserConsent userConsentBuild = UserConsent.builder().consentEntry(f9.a.b(ElectiveConsentType.ANONYMOUS_ANALYTICS, z11, this.f17955b)).build();
        if (!this.f17955b.c0() || !this.f17955b.k0()) {
            this.f17957d.g(userConsentBuild);
            if (C8()) {
                B8().W4();
                return;
            }
            return;
        }
        LogUserConsentRequest logUserConsentRequest = new LogUserConsentRequest();
        logUserConsentRequest.setUserConsent(userConsentBuild);
        UserContext userContextO = td0.c.o(this.f17955b);
        ClientFactory.getLegaleseClient().invoke(IOTRequest.builder().withUserContext(userContextO).withRequest(logUserConsentRequest).build(), new a(new b.C0358b().j(userContextO).i(Boolean.FALSE).f()));
    }
}
