package com.tplinkra.activitycenter.notifications;

import com.tplinkra.iot.notifications.model.DeepLink;
import com.tplinkra.iot.util.IOTUtils;

/* JADX INFO: loaded from: classes4.dex */
public class VideoSummaryNotificationContract extends DefaultActivityNotificationContract {
    @Override // com.tplinkra.activitycenter.notifications.DefaultActivityNotificationContract, com.tplinkra.iot.notifications.NotificationContract
    public DeepLink getDeepLink() {
        return DeepLink.builder().url(IOTUtils.c(String.format("videoSummary?deviceId=%s&timestamp=%s&activityId=%s", this.f72113a.extractor().getDeviceId(), this.f72113a.extractor().getTimestamp(), this.f72114b.getId()))).build();
    }
}
