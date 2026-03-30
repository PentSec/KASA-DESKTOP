package com.tplink.hellotp.features.device.camera.mediaplayer;

import com.tplink.hellotp.features.activityevent.helper.ActivityEventHelper;
import com.tplink.hellotp.features.device.camera.mediaplayer.CameraMediaData;
import com.tplinkra.common.media.Image;
import com.tplinkra.common.media.Media;
import com.tplinkra.common.media.Video;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.activities.Activity;
import com.tplinkra.iot.events.data.CameraEventData;

/* JADX INFO: compiled from: CameraMediaDataHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {
    public static boolean a(Activity activity) {
        return (activity.getEvent() == null || activity.getDevice() == null || !(activity.getEvent().getData() instanceof CameraEventData) || activity.getDevice() == null) ? false : true;
    }

    public static CameraMediaData b(Activity activity, String str) {
        if (!a(activity)) {
            return null;
        }
        CameraEventData cameraEventData = (CameraEventData) activity.getEvent().getData();
        boolean zO = Utils.O(cameraEventData.getCloudStorageEnabled(), false);
        Video video = cameraEventData.getVideo();
        String strA = ActivityEventHelper.a(video.getStreamUrl(), str);
        String strA2 = ActivityEventHelper.a(video.getUrl(), str);
        video.setStreamUrl(strA);
        video.setUrl(strA2);
        Image snapshot = cameraEventData.getSnapshot();
        snapshot.setUrl(ActivityEventHelper.a(snapshot.getUrl(), str));
        return CameraMediaData.a().l(activity.getDevice().getDeviceId()).k(activity.getDevice().getDeviceAlias()).m(activity.getEvent().getId()).p(activity.getEvent().getTimestamp()).q(video).o(snapshot).j(activity.getId()).n(zO ? CameraMediaData.MediaType.VIDEO : CameraMediaData.MediaType.SNAP_SHOT).i();
    }

    public static boolean c(Activity activity) {
        if (!a(activity)) {
            return false;
        }
        CameraEventData cameraEventData = (CameraEventData) activity.getEvent().getData();
        return Utils.O(cameraEventData.getCloudStorageEnabled(), false) && cameraEventData.getVideo().getStatus() == Media.Status.not_available;
    }
}
