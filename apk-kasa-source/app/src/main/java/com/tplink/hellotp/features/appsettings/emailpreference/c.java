package com.tplink.hellotp.features.appsettings.emailpreference;

import android.util.Log;
import com.tplink.hellotp.features.accountmanagement.electiveconsent.ElectiveConsentType;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.authentication.impl.RetrieveAccountSettingRequest;
import com.tplinkra.iot.authentication.impl.RetrieveAccountSettingResponse;
import com.tplinkra.iot.authentication.model.AccountSetting;
import com.tplinkra.iotclient.ClientFactory;
import com.tplinkra.legalese.impl.LogUserConsentRequest;
import com.tplinkra.legalese.impl.LogUserConsentResponse;
import com.tplinkra.legalese.impl.RetrieveUserConsentRequest;
import com.tplinkra.legalese.impl.RetrieveUserConsentResponse;
import com.tplinkra.legalese.model.ConsentEntry;
import com.tplinkra.legalese.model.UserConsent;

/* JADX INFO: compiled from: EmailPreferencePresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<com.tplink.hellotp.features.appsettings.emailpreference.b> implements com.tplink.hellotp.features.appsettings.emailpreference.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f12179d = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private rh.b f12180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private zd0.a f12181c;

    /* JADX INFO: compiled from: EmailPreferencePresenter.java */
    class a extends com.tplink.hellotp.util.c {
        a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (td0.c.q(iOTResponse)) {
                UserConsent userConsent = ((RetrieveUserConsentResponse) iOTResponse.getData()).getUserConsent();
                c.this.f12180b.g(userConsent);
                c.this.G8(f9.a.c(userConsent, ElectiveConsentType.MARKETING_COMMUNICATIONS));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.c(c.f12179d, "retrieve latest user consent failed", iOTResponse.getException());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a(c.f12179d, "retrieve latest user consent failed");
        }
    }

    /* JADX INFO: compiled from: EmailPreferencePresenter.java */
    class b extends com.tplink.hellotp.util.c {
        b(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (!td0.c.q(iOTResponse)) {
                if (c.this.C8()) {
                    c.this.B8().D1();
                }
            } else {
                c.this.f12180b.g(((LogUserConsentResponse) iOTResponse.getData()).getUserConsent());
                if (c.this.C8()) {
                    c.this.B8().G1();
                }
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(c.f12179d, Log.getStackTraceString(iOTResponse.getException()));
            if (c.this.C8()) {
                c.this.B8().D1();
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f12179d, "log user consent failed " + iOTResponse.getMsg());
            if (c.this.C8()) {
                c.this.B8().D1();
            }
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.appsettings.emailpreference.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EmailPreferencePresenter.java */
    class C0238c extends com.tplink.hellotp.util.c {
        C0238c(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (td0.c.c(iOTResponse, RetrieveAccountSettingResponse.class)) {
                AccountSetting accountSetting = ((RetrieveAccountSettingResponse) iOTResponse.getData()).getAccountSetting();
                if (!c.this.C8() || accountSetting == null) {
                    return;
                }
                c.this.B8().R2(accountSetting.getLocale());
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.c(c.f12179d, "Failed to retrieve account setting", iOTResponse.getException());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f12179d, "Failed to retrieve account setting " + iOTResponse.getMsg());
        }
    }

    public c(zd0.a aVar, rh.b bVar) {
        this.f12180b = bVar;
        this.f12181c = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G8(ConsentEntry consentEntry) {
        if (consentEntry == null || !C8()) {
            return;
        }
        B8().r2(f9.a.d(consentEntry));
    }

    @Override // com.tplink.hellotp.features.appsettings.emailpreference.a
    public void U2() {
        G8(f9.a.c(this.f12180b.c(), ElectiveConsentType.MARKETING_COMMUNICATIONS));
        RetrieveUserConsentRequest retrieveUserConsentRequest = new RetrieveUserConsentRequest();
        retrieveUserConsentRequest.setId("latest");
        UserContext userContextO = td0.c.o(this.f12181c);
        ClientFactory.getLegaleseClient().invoke(IOTRequest.builder().withUserContext(userContextO).withRequest(retrieveUserConsentRequest).build(), new a(new b.C0358b().j(userContextO).i(Boolean.FALSE).f()));
    }

    @Override // com.tplink.hellotp.features.appsettings.emailpreference.a
    public void e0() {
        RetrieveAccountSettingRequest retrieveAccountSettingRequest = new RetrieveAccountSettingRequest();
        UserContext userContextO = td0.c.o(this.f12181c);
        ClientFactory.getAuthenticationClient().invoke(IOTRequest.builder().withRequest(retrieveAccountSettingRequest).withUserContext(userContextO).build(), new C0238c(new b.C0358b().j(userContextO).f()));
    }

    @Override // com.tplink.hellotp.features.appsettings.emailpreference.a
    public void v7(boolean z11) {
        UserConsent userConsentBuild = UserConsent.builder().consentEntry(f9.a.b(ElectiveConsentType.MARKETING_COMMUNICATIONS, z11, this.f12181c)).build();
        LogUserConsentRequest logUserConsentRequest = new LogUserConsentRequest();
        logUserConsentRequest.setUserConsent(userConsentBuild);
        UserContext userContextO = td0.c.o(this.f12181c);
        ClientFactory.getLegaleseClient().invoke(IOTRequest.builder().withUserContext(userContextO).withRequest(logUserConsentRequest).build(), new b(new b.C0358b().j(userContextO).i(Boolean.FALSE).f()));
    }
}
