package ed0;

import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import java.util.Comparator;

/* JADX INFO: compiled from: WidgetDeviceListComparator.java */
/* JADX INFO: loaded from: classes6.dex */
public class c implements Comparator<BaseALIoTDevice> {
    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(BaseALIoTDevice baseALIoTDevice, BaseALIoTDevice baseALIoTDevice2) {
        String deviceName = baseALIoTDevice.getDeviceName();
        String deviceName2 = baseALIoTDevice2.getDeviceName();
        if (deviceName.isEmpty() && deviceName2.isEmpty()) {
            return 0;
        }
        if (deviceName.isEmpty()) {
            return Integer.MAX_VALUE;
        }
        if (deviceName2.isEmpty()) {
            return Integer.MIN_VALUE;
        }
        return deviceName.compareToIgnoreCase(deviceName2);
    }
}
