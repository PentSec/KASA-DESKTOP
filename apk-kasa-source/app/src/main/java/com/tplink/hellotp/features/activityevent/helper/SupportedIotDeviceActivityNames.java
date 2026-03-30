package com.tplink.hellotp.features.activityevent.helper;

import com.tplinkra.iot.events.EventConstants;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class SupportedIotDeviceActivityNames {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set<String> f12101a = new HashSet<String>() { // from class: com.tplink.hellotp.features.activityevent.helper.SupportedIotDeviceActivityNames.1
        {
            add(EventConstants.Device.NAME_MOTION_TRIGGERED);
            add(EventConstants.Device.NAME_SOUND_TRIGGERED);
            add(EventConstants.Device.NAME_MANUAL_RECORDING);
            add(EventConstants.Device.NAME_PERSON_DETECTED);
            add(EventConstants.Device.NAME_BABY_CRY_DETECTED);
            add(EventConstants.Device.NAME_RING);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set<String> f12102b = new HashSet<String>() { // from class: com.tplink.hellotp.features.activityevent.helper.SupportedIotDeviceActivityNames.2
        {
            add(EventConstants.Device.OPEN.name());
            add(EventConstants.Device.CLOSE.name());
            add(EventConstants.Device.LOCK.name());
            add(EventConstants.Device.UNLOCK.name());
            add(EventConstants.Device.MOTION_TRIGGERED.name());
            add(EventConstants.Device.OFFLINE.name());
            add(EventConstants.Device.ONLINE.name());
            add(EventConstants.Device.MOTION_TRIGGERED_STOP.name());
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Set<String> f12103c = new HashSet<String>() { // from class: com.tplink.hellotp.features.activityevent.helper.SupportedIotDeviceActivityNames.3
        {
            add(EventConstants.Device.ONLINE.name());
            add(EventConstants.Device.OFFLINE.name());
            add(EventConstants.Device.TEMP_OVERHEAT.name());
            add(EventConstants.Device.TEMP_RECOVER.name());
            add(EventConstants.Device.NAME_VIDEO_SUMMARY);
            add(EventConstants.Device.BATTERY.name());
            add(EventConstants.Device.DEVICE_ABNORMAL.name());
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Set<String> f12104d = new HashSet<String>() { // from class: com.tplink.hellotp.features.activityevent.helper.SupportedIotDeviceActivityNames.4
        {
            add(EventConstants.SmartActions.RULE_TRIGGERED.name());
        }
    };
}
