package h20;

import com.google.gson.j;
import com.tplink.libtapocameranetwork.model.camerahub.ChildDeviceComponent;
import com.tplink.libtapoiotnetwork.bean.common.result.ComponentBean;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraHubModel2.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"h20/b"}, d2 = {}, k = 4, mv = {1, 7, 1})
public final class a {
    public static final List<ComponentBean> a(ChildDeviceComponent childDeviceComponent) {
        return b.a(childDeviceComponent);
    }

    public static final IoTSubDevice b(j jVar) {
        return b.b(jVar);
    }
}
