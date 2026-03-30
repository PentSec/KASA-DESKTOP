package com.tplink.hellotp.features.notification;

import com.tplinkra.common.utils.Utils;
import com.tplinkra.notifications.model.NotificationSetting;
import java.util.Comparator;
import java.util.Date;

/* JADX INFO: compiled from: NotificationSettingUpdatedOnComparator.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements Comparator<NotificationSetting> {
    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(NotificationSetting notificationSetting, NotificationSetting notificationSetting2) {
        return Utils.N(notificationSetting2.getUpdatedOn(), new Date()).compareTo(Utils.N(notificationSetting.getUpdatedOn(), new Date()));
    }
}
