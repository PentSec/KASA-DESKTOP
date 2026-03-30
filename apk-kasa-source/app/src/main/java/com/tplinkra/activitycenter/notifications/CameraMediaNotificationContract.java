package com.tplinkra.activitycenter.notifications;

import com.tplinkra.common.media.Image;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.events.SimpleEvent;
import com.tplinkra.iot.events.data.CameraEventData;
import com.tplinkra.iot.events.data.EventData;
import com.tplinkra.iot.events.data.VideoSummaryEventData;
import com.tplinkra.iot.notifications.model.DeepLink;
import com.tplinkra.iot.notifications.model.NotificationCategories;
import com.tplinkra.iot.util.IOTUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class CameraMediaNotificationContract extends DefaultActivityNotificationContract {
    private DeepLink b() {
        return DeepLink.builder().url(IOTUtils.c(String.format("device/camera/cvr?deviceId=%s&timestamp=%s", this.f72113a.extractor().getDeviceId(), this.f72113a.extractor().getTimestamp()))).build();
    }

    private boolean c() {
        CameraEventData cameraEventData = this.f72113a.extractor().getCameraEventData();
        if (cameraEventData == null) {
            return false;
        }
        return Utils.O(cameraEventData.getLocalStorageOnly(), false);
    }

    @Override // com.tplinkra.activitycenter.notifications.DefaultActivityNotificationContract, com.tplinkra.iot.notifications.NotificationContract
    public String getCategory() {
        return !this.f72113a.extractor().willContainSnapshot() ? super.getCategory() : NotificationCategories.ACTIVITY_SNAPSHOT;
    }

    @Override // com.tplinkra.activitycenter.notifications.DefaultActivityNotificationContract, com.tplinkra.iot.notifications.NotificationContract
    public DeepLink getDeepLink() {
        return c() ? b() : super.getDeepLink();
    }

    @Override // com.tplinkra.activitycenter.notifications.DefaultActivityNotificationContract, com.tplinkra.iot.notifications.NotificationContract
    public String getDescription() {
        return this.f72115c.getDescription(this.f72113a);
    }

    @Override // com.tplinkra.activitycenter.notifications.DefaultActivityNotificationContract, com.tplinkra.iot.notifications.NotificationContract
    public List<Image> getImages() {
        SimpleEvent event;
        EventData data;
        if (!this.f72113a.extractor().willContainSnapshot() || (event = this.f72113a.extractor().getEvent()) == null || (data = event.getData()) == null) {
            return null;
        }
        Image snapshot = data instanceof CameraEventData ? ((CameraEventData) data).getSnapshot() : data instanceof VideoSummaryEventData ? ((VideoSummaryEventData) data).getSnapshot() : null;
        if (snapshot == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(snapshot.m122clone());
        return arrayList;
    }

    @Override // com.tplinkra.activitycenter.notifications.DefaultActivityNotificationContract, com.tplinkra.iot.notifications.NotificationContract
    public String getTitle() {
        return this.f72115c.getTitle(this.f72113a);
    }
}
