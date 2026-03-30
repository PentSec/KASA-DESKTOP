package sx;

import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplink.libtpnetwork.enumerate.EnumIoTCategory;
import kotlin.Metadata;

/* JADX INFO: compiled from: SubDeviceModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¨\u0006\u0003"}, d2 = {"Lcom/tplink/iot/view/quicksetup/sub/common/SubDeviceModel;", "", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class e {
    public static final boolean a(SubDeviceModel subDeviceModel) {
        kotlin.jvm.internal.j.h(subDeviceModel, "<this>");
        return subDeviceModel.isCamera() && (vv.c.I(DeviceModel.fromValue(subDeviceModel.value())) || subDeviceModel.getEnumIoTCategory() == EnumIoTCategory.TAPODOORBELL);
    }
}
