package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.tplink.hellotp.features.device.camera.mediaplayer.MediaPlayerActivity;
import com.tplink.hellotp.features.device.detail.camera.CameraDetailActivity;
import com.tplink.hellotp.features.device.detail.camera.cvr.CameraCVRActivity;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ARouter$$Group$$kasacamera implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.ACTIVITY;
        map.put("/kasacamera/clip/cameraClip", RouteMeta.build(routeType, MediaPlayerActivity.class, "/kasacamera/clip/cameraclip", "kasacamera", null, -1, Integer.MIN_VALUE));
        map.put("/kasacamera/memories/playback", RouteMeta.build(routeType, CameraCVRActivity.class, "/kasacamera/memories/playback", "kasacamera", null, -1, Integer.MIN_VALUE));
        map.put("/kasacamera/play/videoPlay", RouteMeta.build(routeType, CameraDetailActivity.class, "/kasacamera/play/videoplay", "kasacamera", null, -1, Integer.MIN_VALUE));
    }
}
