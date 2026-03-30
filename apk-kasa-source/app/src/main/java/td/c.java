package td;

import android.content.res.Resources;
import com.tplink.hellotp.util.q;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.DeviceCategory;

/* JADX INFO: compiled from: ZDeviceListItemViewDelegateResolver.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {
    public static a a(DeviceContext deviceContext, Resources resources, q qVar) {
        DeviceCategory deviceCategory = deviceContext.getDeviceCategory();
        if (deviceCategory == null) {
            deviceCategory = DeviceCategory.DEVICE_SENSOR;
        }
        ue.a aVar = new ue.a();
        aVar.b(deviceCategory);
        return new b(deviceContext, resources, aVar.a(), qVar);
    }
}
