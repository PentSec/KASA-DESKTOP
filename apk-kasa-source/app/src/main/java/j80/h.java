package j80;

import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplinkra.common.utils.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: WidgetDeviceUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class h {
    public static List<BaseALIoTDevice> a() {
        if (TextUtils.a(u10.a.j())) {
            qb0.a.d("WidgetLog", "password empty!!");
            return new ArrayList();
        }
        TPIoTClientManager tPIoTClientManager = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
        List<BaseALIoTDevice> listV1 = tPIoTClientManager.v1();
        if (listV1.isEmpty()) {
            qb0.a.d("WidgetLog", "resultList empty!!");
            tPIoTClientManager.T1(null, false);
            listV1 = tPIoTClientManager.v1();
        }
        qb0.a.d("WidgetLog", "resultList:" + listV1.size());
        ArrayList arrayList = new ArrayList();
        for (BaseALIoTDevice baseALIoTDevice : listV1) {
            if ((g80.g.b(baseALIoTDevice.getDeviceId()) || baseALIoTDevice.isTapoPowerStripParentDevice() || baseALIoTDevice.isTapoSwitchParentDevice()) ? false : true) {
                arrayList.add(baseALIoTDevice);
            }
        }
        qb0.a.d("WidgetLog", "filteredList:" + arrayList.size());
        return arrayList;
    }
}
