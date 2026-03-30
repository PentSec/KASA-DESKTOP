package dd;

import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: compiled from: SmartBulbDetailPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class m extends com.tplink.hellotp.ui.mvp.a<l> implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m8.c f74645b;

    public m(m8.c cVar) {
        this.f74645b = cVar;
    }

    @Override // dd.k
    public void s7(String str) {
        DeviceContext deviceContextF;
        Device deviceA = this.f74645b.a(str);
        com.tplink.hellotp.features.device.b bVar = new com.tplink.hellotp.features.device.b();
        bVar.c();
        if (!C8() || deviceA == null || (deviceContextF = this.f74645b.f(deviceA)) == null) {
            return;
        }
        B8().N3(bVar.a(deviceContextF));
    }
}
