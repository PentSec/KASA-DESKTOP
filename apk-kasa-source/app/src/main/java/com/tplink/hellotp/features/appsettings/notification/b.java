package com.tplink.hellotp.features.appsettings.notification;

import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfigParams;
import com.tplinkra.notifications.model.NotificationSetting;

/* JADX INFO: compiled from: NotificationSettingUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {
    public static String a(NotificationSetting notificationSetting) {
        if (notificationSetting == null || notificationSetting.getMeta() == null || notificationSetting.getMeta().getKey() == null) {
            return null;
        }
        return notificationSetting.getMeta().getKey().trim();
    }

    public static boolean b(NotificationSetting notificationSetting) {
        if (notificationSetting == null || notificationSetting.getDevice() == null) {
            return false;
        }
        return notificationSetting.getDevice().deviceIdExists();
    }

    public static boolean c(NotificationSetting notificationSetting) {
        if (notificationSetting == null || notificationSetting.getMeta() == null) {
            return false;
        }
        if (RobotCleanConfigParams.TYPE_GLOBAL.equalsIgnoreCase(notificationSetting.getMeta().getGroupKey())) {
            return true;
        }
        String strA = a(notificationSetting);
        return "key.low-battery".equalsIgnoreCase(strA) || "key.tampered".equalsIgnoreCase(strA) || "key.device-offline".equalsIgnoreCase(strA) || "key.temp-overheat".equalsIgnoreCase(strA) || "key.firmware-updates".equalsIgnoreCase(strA) || "key.free-trial-ended".equalsIgnoreCase(strA) || "key.subscription-expired".equalsIgnoreCase(strA) || "key.payment-failed".equalsIgnoreCase(strA);
    }
}
