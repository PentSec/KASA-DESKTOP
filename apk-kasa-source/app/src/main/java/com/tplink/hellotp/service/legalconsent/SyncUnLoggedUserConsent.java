package com.tplink.hellotp.service.legalconsent;

import android.content.Intent;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.core.app.JobIntentService;
import com.tplink.hellotp.service.b;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.c;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iotclient.ClientFactory;
import com.tplinkra.legalese.impl.LogUserConsentRequest;
import com.tplinkra.legalese.impl.LogUserConsentResponse;
import com.tplinkra.legalese.model.UserConsent;

/* JADX INFO: loaded from: classes3.dex */
public class SyncUnLoggedUserConsent extends JobIntentService {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f21913b = "SyncUnLoggedUserConsent";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f21914c = b.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private rh.b f21915a = rh.b.f(this);

    class a extends c {
        a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (iOTResponse == null || iOTResponse.getData() == null) {
                r.b(SyncUnLoggedUserConsent.f21913b, "Response data is null");
                return;
            }
            SyncUnLoggedUserConsent.this.f21915a.g(((LogUserConsentResponse) iOTResponse.getData()).getUserConsent());
            SyncUnLoggedUserConsent.this.f21915a.b();
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(SyncUnLoggedUserConsent.f21913b, Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(SyncUnLoggedUserConsent.f21913b, "log user consent failed " + iOTResponse.getMsg());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
        }
    }

    @Override // androidx.core.app.JobIntentService
    protected void onHandleWork(@Nullable Intent intent) {
        UserConsent userConsentE = this.f21915a.e();
        r.a(f21913b, "logging unlogged user consent to cloud");
        LogUserConsentRequest logUserConsentRequest = new LogUserConsentRequest();
        logUserConsentRequest.setUserConsent(userConsentE);
        UserContext userContextO = td0.c.o(zd0.a.s(this));
        ClientFactory.getLegaleseClient().invoke(IOTRequest.builder().withUserContext(userContextO).withRequest(logUserConsentRequest).build(), new a(new b.C0358b().j(userContextO).i(Boolean.FALSE).f()));
    }
}
