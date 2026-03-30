package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.tplink.iot.kasahome.DeviceOfflineTroubleshootingRealKasaStyleActivity;
import com.tplink.iot.kasahome.KasaDeviceOfflineTroubleshootingActivity;
import com.tplink.iot.view.home.DeviceOfflineTroubleshootingActivity;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ARouter$$Group$$home implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.ACTIVITY;
        map.put("/home/DeviceOfflineTroubleshootingActivity", RouteMeta.build(routeType, DeviceOfflineTroubleshootingActivity.class, "/home/deviceofflinetroubleshootingactivity", "home", null, -1, Integer.MIN_VALUE));
        map.put("/home/DeviceOfflineTroubleshootingKasaStyleActivity", RouteMeta.build(routeType, KasaDeviceOfflineTroubleshootingActivity.class, "/home/deviceofflinetroubleshootingkasastyleactivity", "home", null, -1, Integer.MIN_VALUE));
        map.put("/home/DeviceOfflineTroubleshootingRealKasaStyleActivity", RouteMeta.build(routeType, DeviceOfflineTroubleshootingRealKasaStyleActivity.class, "/home/deviceofflinetroubleshootingrealkasastyleactivity", "home", null, -1, Integer.MIN_VALUE));
    }
}
