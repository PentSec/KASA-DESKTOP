package qo;

import com.tplinkra.iot.devices.DeviceContext;
import df0.g;
import java.util.Collections;
import x7.i;
import ze0.q;

/* JADX INFO: compiled from: SnapshotUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class f {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(DeviceContext deviceContext, li.d dVar, Integer num) throws Exception {
        i.u().p().a().p(Collections.singletonList(deviceContext), td0.c.o(zd0.a.r()), dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(Throwable th2) throws Exception {
        qb0.a.d("SnapshotUtils err", th2.getMessage());
    }

    public static void e(final DeviceContext deviceContext, final li.d dVar) {
        q.h0(1).G(new g() { // from class: qo.d
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                f.c(deviceContext, dVar, (Integer) obj);
            }
        }).E(new g() { // from class: qo.e
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                f.d((Throwable) obj);
            }
        }).R0(jf0.a.c()).L0();
    }
}
