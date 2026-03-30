package so;

import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ComponentUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0004\u001a\u00020\u0003*\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u0003*\u0004\u0018\u00010\u00052\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtapoiotnetwork/bean/common/LocalIoTBaseDevice;", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumIoTComponent;", "component", "", "b", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class b {
    public static final boolean a(BaseALIoTDevice baseALIoTDevice, EnumIoTComponent component) {
        j.h(component, "component");
        ALIoTDevice aLIoTDevice = baseALIoTDevice instanceof ALIoTDevice ? (ALIoTDevice) baseALIoTDevice : null;
        if (aLIoTDevice != null) {
            return aLIoTDevice.isSupportIoTComponent(component);
        }
        return false;
    }

    public static final boolean b(LocalIoTBaseDevice localIoTBaseDevice, EnumIoTComponent component) {
        j.h(component, "component");
        if (localIoTBaseDevice != null) {
            return localIoTBaseDevice.isSupportComponent(component);
        }
        return false;
    }
}
