package tb;

import androidx.annotation.Nullable;
import com.tplink.hellotp.features.activityevent.list.items.CameraClipItemViewModel;
import com.tplinkra.common.media.Image;
import com.tplinkra.common.media.Video;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.activities.Activity;
import com.tplinkra.iot.events.SimpleEvent;
import com.tplinkra.iot.events.data.CameraEventData;
import com.tplinkra.iot.events.data.EventData;
import com.tplinkra.iot.events.data.VideoSummaryEventData;

/* JADX INFO: compiled from: CameraDetailActivityParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.features.activityevent.helper.parsers.c {
    private ub.c f(Activity activity) {
        if (!Y(activity)) {
            return null;
        }
        SimpleEvent event = activity.getEvent();
        ub.c cVar = new ub.c(activity.getId(), event.getId(), event.getTimestamp().longValue());
        cVar.y(activity.getDevice().getDeviceId());
        cVar.w(activity.getDevice().getDeviceAlias());
        Image imageB = b(event.getData());
        Video videoG = g(event.getData());
        CameraEventData cameraEventData = (CameraEventData) event.getData();
        cVar.z(imageB.getStatus());
        cVar.G(videoG.getStatus());
        cVar.v(videoG.getUrl());
        cVar.K(videoG.getDuration());
        cVar.C(videoG.getStreamUrl());
        cVar.B(imageB.getUrl());
        cVar.J(!Utils.O(cameraEventData.getCloudStorageEnabled(), false));
        CameraClipItemViewModel.TriggerType triggerTypeT = CameraClipItemViewModel.t(activity.getEvent().getName());
        if (triggerTypeT == null) {
            triggerTypeT = CameraClipItemViewModel.TriggerType.MOTION;
        }
        cVar.D(triggerTypeT);
        if (videoG.getStatusCode() != null) {
            cVar.F(CameraClipItemViewModel.s(videoG.getStatusCode().intValue()));
        }
        cVar.u(c(activity.getChildActivities()));
        e(cVar);
        return cVar;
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
        return (!super.Y(activity) || activity.getDevice() == null || !(activity.getEvent().getData() instanceof CameraEventData) || b(activity.getEvent().getData()) == null || g(activity.getEvent().getData()) == null) ? false : true;
    }
}
