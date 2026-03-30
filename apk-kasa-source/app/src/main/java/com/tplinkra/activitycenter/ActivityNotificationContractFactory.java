package com.tplinkra.activitycenter;

import com.tplinkra.activitycenter.notifications.AbstractActivityNotificationContract;
import com.tplinkra.activitycenter.notifications.CameraMediaNotificationContract;
import com.tplinkra.activitycenter.notifications.DefaultActivityNotificationContract;
import com.tplinkra.activitycenter.notifications.KasaCareNotificationContract;
import com.tplinkra.activitycenter.notifications.VideoSummaryNotificationContract;
import com.tplinkra.iot.events.EventConstants;
import com.tplinkra.iot.events.EventType;
import com.tplinkra.iot.notifications.NotificationContract;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityNotificationContractFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<EventType, Constructor<NotificationContract>> f72106a = new HashMap();

    static {
        Constructor<NotificationContract> constructorA = AbstractActivityNotificationContract.a(CameraMediaNotificationContract.class);
        Iterator<String> it = EventConstants.getCameraMediaEventNames().iterator();
        while (it.hasNext()) {
            f72106a.put(EventType.get(EventConstants.Device.TYPE, it.next()), constructorA);
        }
        f72106a.put(EventType.DEVICE_VIDEO_SUMMARY, AbstractActivityNotificationContract.a(VideoSummaryNotificationContract.class));
        f72106a.put(EventType.KASA_CARE_TRIAL_ENDED, AbstractActivityNotificationContract.a(KasaCareNotificationContract.class));
        Constructor<NotificationContract> constructorA2 = AbstractActivityNotificationContract.a(DefaultActivityNotificationContract.class);
        for (EventType eventType : EventType.values()) {
            if (!f72106a.containsKey(eventType)) {
                f72106a.put(eventType, constructorA2);
            }
        }
    }
}
