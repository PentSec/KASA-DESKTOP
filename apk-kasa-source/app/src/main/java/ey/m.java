package ey;

import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libutility.enumerate.EnumDeviceType;
import kotlin.Metadata;

/* JADX INFO: compiled from: TriggerDeviceValidators.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Ley/m;", "Ley/i;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class m implements i {
    @Override // ey.i
    public boolean a(BaseALIoTDevice device) {
        kotlin.jvm.internal.j.h(device, "device");
        EnumDeviceType enumDeviceType = device.getEnumDeviceType();
        boolean z11 = enumDeviceType != null && com.tplink.iot.view.smart.utils.b.DeviceTriggerDeviceTypeList.contains(enumDeviceType);
        String category = device.getCategory();
        return z11 && (!(category == null || category.length() == 0) && com.tplink.iot.view.smart.utils.b.DeviceTriggerCategoryList.contains(category));
    }
}
