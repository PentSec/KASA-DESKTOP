package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.tplink.iot.view.cloudvideo.CloudVideoListActivity;
import com.tplink.iot.view.ipcamera.memories.MemoriesActivity;
import com.tplink.iot.view.ipcamera.play.KasaPlaybackAndMemoryActivity;
import com.tplink.iot.view.ipcamera.play.PlaybackAndMemoriesActivity;
import com.tplink.iot.view.ipcamera.play.VideoPlayActivity;
import com.tplink.iot.view.ipcamera.play.functionintroduce.CameraFirstShowFunctionGuideDialog;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ARouter$$Group$$tapocamera implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.ACTIVITY;
        map.put("/tapocamera/cloudVideo/cameraCloudVideo", RouteMeta.build(routeType, CloudVideoListActivity.class, "/tapocamera/cloudvideo/cameracloudvideo", "tapocamera", null, -1, Integer.MIN_VALUE));
        map.put("/tapocamera/play/KasaPlaybackAndMemoryActivity", RouteMeta.build(routeType, KasaPlaybackAndMemoryActivity.class, "/tapocamera/play/kasaplaybackandmemoryactivity", "tapocamera", null, -1, Integer.MIN_VALUE));
        map.put("/tapocamera/play/MemoriesActivity", RouteMeta.build(routeType, MemoriesActivity.class, "/tapocamera/play/memoriesactivity", "tapocamera", null, -1, Integer.MIN_VALUE));
        map.put("/tapocamera/play/PlaybackAndMemoriesActivity", RouteMeta.build(routeType, PlaybackAndMemoriesActivity.class, "/tapocamera/play/playbackandmemoriesactivity", "tapocamera", null, -1, Integer.MIN_VALUE));
        map.put("/tapocamera/play/cameraIntroduce", RouteMeta.build(RouteType.FRAGMENT, CameraFirstShowFunctionGuideDialog.class, "/tapocamera/play/cameraintroduce", "tapocamera", null, -1, Integer.MIN_VALUE));
        map.put("/tapocamera/play/videoPlay", RouteMeta.build(routeType, VideoPlayActivity.class, "/tapocamera/play/videoplay", "tapocamera", null, -1, Integer.MIN_VALUE));
    }
}
