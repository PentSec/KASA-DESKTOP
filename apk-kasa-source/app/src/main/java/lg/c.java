package lg;

import com.tplinkra.iot.authentication.model.Location;
import java.util.Date;
import vm.f;

/* JADX INFO: compiled from: DeviceTimeLocationPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<b> implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    f f81850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    zd0.a f81851c;

    public c(f fVar, zd0.a aVar) {
        this.f81850b = fVar;
        this.f81851c = aVar;
    }

    @Override // lg.a
    public void x() {
        Location locationG = this.f81850b.g();
        Long lValueOf = null;
        if (locationG != null && locationG.getUpdatedOn() != null) {
            lValueOf = Long.valueOf(locationG.getUpdatedOn().getTime());
        }
        if (lValueOf == null || lValueOf.longValue() == 0) {
            return;
        }
        Date date = new Date(lValueOf.longValue());
        if (C8()) {
            B8().P8(date);
        }
    }
}
