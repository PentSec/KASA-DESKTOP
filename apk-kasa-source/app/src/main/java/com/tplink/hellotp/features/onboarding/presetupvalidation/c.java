package com.tplink.hellotp.features.onboarding.presetupvalidation;

import android.content.Context;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.g;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.IOTResponse;
import x7.l;

/* JADX INFO: compiled from: NoInternetPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<b> implements com.tplink.hellotp.features.onboarding.presetupvalidation.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f19332b = "c";

    /* JADX INFO: compiled from: NoInternetPresenter.java */
    class a extends com.tplink.hellotp.util.c {
        a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            r.e(c.f19332b, "cloud is reachable");
            if (c.this.C8()) {
                c.this.B8().M3(true);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.e(c.f19332b, "cloud is not reachable");
            if (c.this.C8()) {
                c.this.B8().M3(false);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.e(c.f19332b, "cloud is not reachable");
            if (c.this.C8()) {
                c.this.B8().M3(false);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            if (c.this.C8()) {
                c.this.B8().h0();
            }
        }
    }

    @Override // com.tplink.hellotp.features.onboarding.presetupvalidation.a
    public void w3(Context context) {
        if (l.x().H(context, "WIFI")) {
            g.a(new a(new b.C0358b().i(Boolean.FALSE).f()));
        } else if (C8()) {
            B8().M3(false);
        }
    }
}
