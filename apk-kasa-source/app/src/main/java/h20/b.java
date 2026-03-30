package h20;

import com.tplink.libtapocameranetwork.model.camerahub.ChildComponentBean;
import com.tplink.libtapocameranetwork.model.camerahub.ChildDeviceComponent;
import com.tplink.libtapoiotnetwork.bean.common.result.ComponentBean;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CameraHubModel2.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\u0014\u0010\u0007\u001a\f\u0012\b\u0012\u00060\u0005j\u0002`\u00060\u0004*\u00020\u0003*\n\u0010\b\"\u00020\u00052\u00020\u0005¨\u0006\t"}, d2 = {"Lcom/google/gson/j;", "Lcom/tplink/libtapoiotnetwork/bean/sub/IoTSubDevice;", "b", "Lcom/tplink/libtapocameranetwork/model/camerahub/ChildDeviceComponent;", "", "Lcom/tplink/libtapoiotnetwork/bean/common/result/ComponentBean;", "Lcom/tplink/libtapocameraapi/model/camerahub/IoTComponentBean;", "a", "IoTComponentBean", "libtapocameraapi_kasaPlaystoreDistRelease"}, k = 5, mv = {1, 7, 1}, xs = "com/tplink/libtapocameraapi/model/camerahub/CameraHubModel2")
final /* synthetic */ class b {
    public static final List<ComponentBean> a(ChildDeviceComponent childDeviceComponent) {
        j.h(childDeviceComponent, "<this>");
        List<ChildComponentBean> componentList = childDeviceComponent.getComponentList();
        ArrayList arrayList = new ArrayList(s.s(componentList, 10));
        for (ChildComponentBean childComponentBean : componentList) {
            ComponentBean componentBean = new ComponentBean();
            componentBean.setId(EnumIoTComponent.fromComponentName(childComponentBean.getName()));
            componentBean.setVersion(childComponentBean.getVersion());
            arrayList.add(componentBean);
        }
        return arrayList;
    }

    public static final IoTSubDevice b(com.google.gson.j jVar) {
        j.h(jVar, "<this>");
        Object objA = xc0.b.a(jVar, IoTSubDevice.class);
        j.g(objA, "fromJson(this, IoTSubDevice::class.java)");
        return (IoTSubDevice) objA;
    }
}
