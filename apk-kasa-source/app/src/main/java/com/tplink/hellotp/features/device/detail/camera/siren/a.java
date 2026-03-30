package com.tplink.hellotp.features.device.detail.camera.siren;

import com.tplink.hellotp.ui.mvp.e;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import gc.b;

/* JADX INFO: compiled from: SirenPrimedComponentPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends e<b> implements gc.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.tplink.hellotp.domain.device.alertsound.a f13318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i8.a f13319d;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.camera.siren.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SirenPrimedComponentPresenter.java */
    class C0250a extends mo.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f13320d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0250a(com.tplink.hellotp.util.b bVar, boolean z11) {
            super(bVar);
            this.f13320d = z11;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (a.this.C8()) {
                ((b) a.this.B8()).ic(this.f13320d);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (a.this.C8()) {
                ((b) a.this.B8()).ic(!this.f13320d);
                ((b) a.this.B8()).t7(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            if (a.this.C8()) {
                ((b) a.this.B8()).w9(false);
            }
        }
    }

    a(com.tplink.hellotp.domain.device.alertsound.a aVar, i8.a aVar2) {
        this.f13318c = aVar;
        aVar.c(this);
        this.f13319d = aVar2;
        aVar2.c(this);
    }

    @Override // gc.a
    public void Q0(DeviceContext deviceContext, boolean z11) {
        this.f13318c.u0(deviceContext, z11).c(new C0250a(com.tplink.hellotp.util.b.a().g(deviceContext).f(), z11));
    }

    @Override // gc.a
    public void W1() {
        this.f13319d.N0();
    }
}
