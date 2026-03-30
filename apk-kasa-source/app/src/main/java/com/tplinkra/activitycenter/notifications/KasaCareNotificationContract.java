package com.tplinkra.activitycenter.notifications;

import com.tplinkra.iot.notifications.model.DeepLink;
import com.tplinkra.iot.notifications.model.NotificationContext;
import com.tplinkra.iot.util.IOTUtils;

/* JADX INFO: loaded from: classes4.dex */
public class KasaCareNotificationContract extends DefaultActivityNotificationContract {
    @Override // com.tplinkra.activitycenter.notifications.DefaultActivityNotificationContract, com.tplinkra.iot.notifications.NotificationContract
    public DeepLink getDeepLink() {
        return DeepLink.builder().url(IOTUtils.c(String.format("%s", "kasaCare"))).build();
    }

    @Override // com.tplinkra.activitycenter.notifications.DefaultActivityNotificationContract, com.tplinkra.iot.notifications.NotificationContract
    public String getDescription() {
        return this.f72115c.getDescription(this.f72113a);
    }

    @Override // com.tplinkra.activitycenter.notifications.DefaultActivityNotificationContract, com.tplinkra.iot.notifications.NotificationContract
    public NotificationContext getNotificationContext() {
        return null;
    }

    @Override // com.tplinkra.activitycenter.notifications.DefaultActivityNotificationContract, com.tplinkra.iot.notifications.NotificationContract
    public String getTitle() {
        return this.f72115c.getTitle(this.f72113a);
    }
}
