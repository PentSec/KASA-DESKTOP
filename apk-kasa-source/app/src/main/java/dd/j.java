package dd;

import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: compiled from: DimmableDetailPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class j extends a<i> implements h {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final DeviceImageResolver f74644q;

    public j(String str, g gVar, DeviceImageResolver deviceImageResolver) {
        super(str, gVar);
        this.f74644q = deviceImageResolver;
    }

    @Override // dd.a, dd.b
    public void F4(String str) {
        DeviceContext deviceContext;
        super.F4(str);
        if (!C8() || (deviceContext = this.f74615d) == null) {
            return;
        }
        ((i) B8()).U3(this.f74644q.a(deviceContext));
    }
}
