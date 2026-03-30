package com.tplink.hellotp.features.appsettings.notification;

import android.content.Context;
import android.util.SparseArray;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.ui.adapter.SimpleSectionedRecyclerViewAdapter;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.events.EventConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public enum NotificationSettingListSection {
    UNIVERSAL("UNIVERSAL"),
    CAMERA("CAMERA"),
    SENSORS_AND_DOOR_LOCKS("SENSORS_AND_DOOR_LOCKS"),
    UNKNOWN(EventConstants.Device.NAME_UNKNOWN);

    private static final Map<String, Integer> SECTION_ORDER;
    private static final Map<String, Integer> UNIVERSAL_NOTIFICATION_ORDER;
    private static SparseArray<String> order2SectionTypeMap;
    private String value;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12243a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f12244b;

        static {
            int[] iArr = new int[DeviceType.values().length];
            f12244b = iArr;
            try {
                iArr[DeviceType.IP_CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12244b[DeviceType.CONTACT_SENSOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12244b[DeviceType.MOTION_SENSOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12244b[DeviceType.DOOR_LOCK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[NotificationSettingListSection.values().length];
            f12243a = iArr2;
            try {
                iArr2[NotificationSettingListSection.UNIVERSAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12243a[NotificationSettingListSection.CAMERA.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f12243a[NotificationSettingListSection.SENSORS_AND_DOOR_LOCKS.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    static {
        HashMap<String, Integer> map = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.appsettings.notification.NotificationSettingListSection.1
            {
                put(NotificationSettingListSection.UNIVERSAL.getValue(), 0);
                put(NotificationSettingListSection.CAMERA.getValue(), 1);
                put(NotificationSettingListSection.SENSORS_AND_DOOR_LOCKS.getValue(), 2);
            }
        };
        SECTION_ORDER = map;
        UNIVERSAL_NOTIFICATION_ORDER = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.appsettings.notification.NotificationSettingListSection.2
            {
                put("key.device-offline", 0);
                put("key.low-battery", 1);
            }
        };
        order2SectionTypeMap = new SparseArray<>();
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            order2SectionTypeMap.put(entry.getValue().intValue(), entry.getKey());
        }
    }

    NotificationSettingListSection(String str) {
        this.value = str;
    }

    public static List<SimpleSectionedRecyclerViewAdapter.c> buildSections(Context context, List<com.tplink.hellotp.features.appsettings.notification.a> list) {
        ConcurrentMap<Integer, AtomicInteger> frequencyMap = getFrequencyMap(list);
        ArrayList arrayList = new ArrayList(frequencyMap.keySet());
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        int i11 = 0;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            int iIntValue = ((Integer) arrayList.get(i12)).intValue();
            arrayList2.add(new SimpleSectionedRecyclerViewAdapter.c(i11, valueOf(getSectionFrom(iIntValue)).getDisplayString(context).toUpperCase()));
            i11 += frequencyMap.get(Integer.valueOf(iIntValue)).get();
        }
        return arrayList2;
    }

    private String getDisplayString(Context context) {
        int i11 = a.f12243a[ordinal()];
        if (i11 == 1) {
            return context.getString(p.notification_setting_universal_notifications);
        }
        if (i11 == 2) {
            return context.getString(p.ip_cameras_uppercase);
        }
        if (i11 != 3) {
            return null;
        }
        return context.getString(p.app_wide_notification_settings_sensors_and_door_locks_uppercase);
    }

    private static ConcurrentMap<Integer, AtomicInteger> getFrequencyMap(List<com.tplink.hellotp.features.appsettings.notification.a> list) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (int i11 = 0; i11 < list.size(); i11++) {
            Integer notificationSettingSectionIndex = getNotificationSettingSectionIndex(list.get(i11));
            if (notificationSettingSectionIndex != null && notificationSettingSectionIndex.intValue() >= 0) {
                concurrentHashMap.putIfAbsent(notificationSettingSectionIndex, new AtomicInteger(0));
                ((AtomicInteger) concurrentHashMap.get(notificationSettingSectionIndex)).incrementAndGet();
            }
        }
        return concurrentHashMap;
    }

    public static NotificationSettingListSection getNotificationSettingSectionFrom(com.tplink.hellotp.features.appsettings.notification.a aVar) {
        return aVar == null ? UNKNOWN : (aVar.e() == null || !b.c(aVar.e())) ? aVar.a() == null ? UNKNOWN : getSectionFrom(aVar.a()) : UNIVERSAL;
    }

    public static Integer getNotificationSettingSectionIndex(com.tplink.hellotp.features.appsettings.notification.a aVar) {
        return SECTION_ORDER.get(getNotificationSettingSectionFrom(aVar).getValue());
    }

    private static NotificationSettingListSection getSectionFrom(DeviceContext deviceContext) {
        int i11 = a.f12244b[DeviceType.getDeviceTypeFrom(deviceContext).ordinal()];
        return i11 != 1 ? (i11 == 2 || i11 == 3 || i11 == 4) ? SENSORS_AND_DOOR_LOCKS : UNKNOWN : CAMERA;
    }

    public static Integer getUniversalNotificationSettingIndex(com.tplink.hellotp.features.appsettings.notification.a aVar) {
        if (aVar == null || aVar.e() == null) {
            return null;
        }
        return UNIVERSAL_NOTIFICATION_ORDER.get(b.a(aVar.e()));
    }

    public String getValue() {
        return this.value;
    }

    private static String getSectionFrom(int i11) {
        return order2SectionTypeMap.get(i11);
    }
}
