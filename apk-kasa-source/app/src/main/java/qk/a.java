package qk;

import android.content.res.Resources;
import android.text.TextUtils;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import u7.p;

/* JADX INFO: compiled from: MultiOutletSettingHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {
    public static List<DeviceContext> a(List<DeviceContext> list, Resources resources) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            DeviceContext deviceContext = list.get(i11);
            if (!b(deviceContext)) {
                String str = resources.getString(p.text_plug) + SSLClient.WHITE_SPACE + String.valueOf(i11 + 1);
                DeviceContext deviceContextM129clone = deviceContext.m129clone();
                ((DeviceContextImpl) deviceContextM129clone).setDeviceAlias(str);
                arrayList.add(deviceContextM129clone);
            }
        }
        return arrayList;
    }

    public static boolean b(DeviceContext deviceContext) {
        return (deviceContext == null || TextUtils.isEmpty(deviceContext.getDeviceAlias()) || deviceContext.getDeviceAlias().toLowerCase().startsWith("Kasa_Smart Plug_".toLowerCase())) ? false : true;
    }

    public static boolean c(List<DeviceContext> list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        Iterator<DeviceContext> it = list.iterator();
        while (it.hasNext()) {
            if (!b(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static boolean d(List<DeviceContext> list) {
        if (list != null && !list.isEmpty()) {
            Iterator<DeviceContext> it = list.iterator();
            while (it.hasNext()) {
                if (b(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }
}
