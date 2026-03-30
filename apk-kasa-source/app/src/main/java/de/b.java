package de;

import androidx.annotation.NonNull;
import com.tplink.hellotp.features.device.notification.DeviceNotificationSettingType;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.notifications.model.NotificationSetting;
import ge.c;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: CameraNotificationSettingPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class b<V> extends c<V> implements a<V> {
    public b(zd0.a aVar, com.tplink.hellotp.features.notification.a aVar2) {
        super(aVar, aVar2);
    }

    @Override // ge.c
    @NonNull
    protected Map<String, NotificationSetting> I8(List<NotificationSetting> list, DeviceContext deviceContext) {
        Collections.sort(list, new com.tplink.hellotp.features.notification.b());
        HashMap map = new HashMap();
        boolean z11 = false;
        boolean z12 = false;
        for (NotificationSetting notificationSetting : list) {
            if (be.b.r(notificationSetting) && !z11) {
                map.put(DeviceNotificationSettingType.VIDEO_SUMMARY.getValue(), notificationSetting);
                z11 = true;
            } else if (be.b.o(notificationSetting) && !z12) {
                map.put(DeviceNotificationSettingType.MAIN.getValue(), notificationSetting);
                z12 = true;
            }
        }
        return map;
    }
}
