package com.tplink.hellotp.features.devicesettings.common.deletedevice;

import android.os.Handler;
import cn.f;
import com.tplink.hellotp.features.device.devicedeleter.d;
import com.tplink.hellotp.model.AppManager;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: compiled from: DeleteDeviceComponentPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
class a extends com.tplink.hellotp.ui.mvp.a<hg.b> implements hg.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AppManager f16828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f16829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Handler f16830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d.a f16831e = new C0291a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Runnable f16832f = new b();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.common.deletedevice.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DeleteDeviceComponentPresenter.java */
    class C0291a implements d.a {
        C0291a() {
        }

        @Override // com.tplink.hellotp.features.device.devicedeleter.d.a
        public void N9() {
            a.this.F8(f.f2107r.intValue() + f.f2106q.intValue());
        }

        @Override // com.tplink.hellotp.features.device.devicedeleter.d.a
        public void jc(IOTResponse iOTResponse, Object obj) {
            if (a.this.C8()) {
                a.this.B8().M0(false);
                a.this.B8().l(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.features.device.devicedeleter.d.a
        public void v1() {
            a.this.f16828b.getDiscoveryManager().A();
            if (a.this.C8()) {
                a.this.B8().M0(false);
                a.this.B8().K8();
            }
        }
    }

    /* JADX INFO: compiled from: DeleteDeviceComponentPresenter.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f16828b.getDiscoveryManager().B(Boolean.FALSE);
        }
    }

    a(AppManager appManager, d dVar) {
        this.f16828b = appManager;
        this.f16829c = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F8(long j11) {
        if (this.f16830d == null) {
            this.f16830d = new Handler();
        }
        this.f16830d.removeCallbacks(this.f16832f);
        this.f16828b.getDiscoveryManager().B(Boolean.TRUE);
        this.f16830d.postDelayed(this.f16832f, j11);
    }

    @Override // hg.a
    public void n6(DeviceContext deviceContext) {
        if (C8()) {
            B8().M0(true);
        }
        this.f16829c.a(deviceContext).a(deviceContext, this.f16831e);
    }
}
