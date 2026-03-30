package com.tplink.hellotp.features.devicesettings.common.alertsound.globalsiren;

import com.tplink.hellotp.data.appsetting.GlobalSiren;
import com.tplink.hellotp.ui.mvp.e;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.IOTResponse;

/* JADX INFO: compiled from: GlobalSirenComponentPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends e<com.tplink.hellotp.features.devicesettings.common.alertsound.globalsiren.b> implements com.tplink.hellotp.features.devicesettings.common.alertsound.globalsiren.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f16799e = "c";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private i8.a f16800c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private zd0.a f16801d;

    /* JADX INFO: compiled from: GlobalSirenComponentPresenter.java */
    class a extends mo.a {
        a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (c.this.C8()) {
                GlobalSiren globalSiren = (GlobalSiren) com.tplink.hellotp.data.appsetting.b.b(iOTResponse, GlobalSiren.class);
                ((com.tplink.hellotp.features.devicesettings.common.alertsound.globalsiren.b) c.this.B8()).G9(globalSiren != null && globalSiren.getEnabled());
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(c.f16799e, r.d(iOTResponse.getException()));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f16799e, "onFailed " + iOTResponse.getMsg());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            if (c.this.C8()) {
                ((com.tplink.hellotp.features.devicesettings.common.alertsound.globalsiren.b) c.this.B8()).B0(false);
            }
        }
    }

    /* JADX INFO: compiled from: GlobalSirenComponentPresenter.java */
    class b extends mo.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f16803d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.tplink.hellotp.util.b bVar, boolean z11) {
            super(bVar);
            this.f16803d = z11;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (c.this.C8()) {
                ((com.tplink.hellotp.features.devicesettings.common.alertsound.globalsiren.b) c.this.B8()).G9(this.f16803d);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(c.f16799e, r.d(iOTResponse.getException()));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f16799e, "onFailed " + iOTResponse.getMsg());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            if (c.this.C8()) {
                ((com.tplink.hellotp.features.devicesettings.common.alertsound.globalsiren.b) c.this.B8()).B0(false);
            }
        }
    }

    public c(zd0.a aVar, i8.a aVar2) {
        this.f16801d = aVar;
        this.f16800c = aVar2;
        aVar2.c(this);
    }

    @Override // com.tplink.hellotp.features.devicesettings.common.alertsound.globalsiren.a
    public void H6(boolean z11) {
        this.f16800c.P0(z11).c(new b(com.tplink.hellotp.util.b.a().i(Boolean.FALSE).j(td0.c.o(this.f16801d)).h(false).f(), z11));
    }

    @Override // com.tplink.hellotp.features.devicesettings.common.alertsound.globalsiren.a
    public void r8() {
        this.f16800c.N0().c(new a(com.tplink.hellotp.util.b.a().i(Boolean.FALSE).j(td0.c.o(this.f16801d)).h(false).f()));
    }
}
