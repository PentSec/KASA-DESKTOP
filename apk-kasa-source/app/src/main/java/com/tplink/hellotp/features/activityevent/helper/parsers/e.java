package com.tplink.hellotp.features.activityevent.helper.parsers;

import androidx.annotation.Nullable;
import com.tplink.hellotp.features.activityevent.list.items.CameraClipItemViewModel;
import com.tplinkra.common.media.Image;
import com.tplinkra.common.media.Video;
import com.tplinkra.iot.activities.Activity;
import com.tplinkra.iot.events.SimpleEvent;
import com.tplinkra.iot.events.data.CameraEventData;
import com.tplinkra.iot.events.data.EventData;
import com.tplinkra.iot.events.data.VideoSummaryEventData;

/* JADX INFO: compiled from: CameraClipNotificationParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class e extends c {
    private CameraClipItemViewModel f(Activity activity) {
        if (!Y(activity)) {
            return null;
        }
        SimpleEvent event = activity.getEvent();
        CameraClipItemViewModel cameraClipItemViewModel = new CameraClipItemViewModel(activity.getId(), event.getId(), event.getTimestamp().longValue());
        cameraClipItemViewModel.y(activity.getDevice().getDeviceId());
        cameraClipItemViewModel.w(activity.getDevice().getDeviceAlias());
        Image imageB = b(event.getData());
        Video videoG = g(event.getData());
        CameraEventData cameraEventData = (CameraEventData) event.getData();
        cameraClipItemViewModel.z(imageB.getStatus());
        cameraClipItemViewModel.G(videoG.getStatus());
        cameraClipItemViewModel.v(videoG.getUrl());
        cameraClipItemViewModel.C(videoG.getStreamUrl());
        cameraClipItemViewModel.B(imageB.getUrl());
        CameraClipItemViewModel.TriggerType triggerTypeT = CameraClipItemViewModel.t(activity.getEvent().getName());
        if (triggerTypeT == null) {
            triggerTypeT = CameraClipItemViewModel.TriggerType.MOTION;
        }
        cameraClipItemViewModel.D(triggerTypeT);
        if (videoG.getStatusCode() != null) {
            cameraClipItemViewModel.F(CameraClipItemViewModel.s(videoG.getStatusCode().intValue()));
        }
        cameraClipItemViewModel.E(videoG.getClassifications());
        cameraClipItemViewModel.A((cameraEventData.getCloudStorageEnabled() == null || cameraEventData.getCloudStorageEnabled().booleanValue()) ? false : true);
        cameraClipItemViewModel.x(activity.getDevice());
        cameraClipItemViewModel.u(c(activity.getChildActivities()));
        e(cameraClipItemViewModel);
        return cameraClipItemViewModel;
    }

    @Nullable
    private Video g(EventData eventData) {
        if (eventData instanceof CameraEventData) {
            return ((CameraEventData) eventData).getVideo();
        }
        if (eventData instanceof VideoSummaryEventData) {
            return ((VideoSummaryEventData) eventData).getVideo();
        }
        return null;
    }

    @Override // com.tplink.hellotp.features.activityevent.helper.parsers.b
    @Nullable
    public fa.b X(Activity activity) {
        return f(activity);
    }

    @Override // com.tplink.hellotp.features.activityevent.helper.parsers.a, com.tplink.hellotp.features.activityevent.helper.parsers.b
    public boolean Y(Activity activity) {
        if (super.Y(activity) && activity.getDevice() != null) {
            return ((!(activity.getEvent().getData() instanceof CameraEventData) && !(activity.getEvent().getData() instanceof VideoSummaryEventData)) || b(activity.getEvent().getData()) == null || g(activity.getEvent().getData()) == null) ? false : true;
        }
        return false;
    }
}
