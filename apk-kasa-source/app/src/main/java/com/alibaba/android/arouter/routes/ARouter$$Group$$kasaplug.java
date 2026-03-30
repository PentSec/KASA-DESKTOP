package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.tplink.hellotp.features.device.detail.base.DeviceDetailActivity;
import com.tplink.hellotp.features.device.detail.base.classa.ClassADeviceDetailActivity;
import com.tplink.hellotp.features.device.detail.smartre.SmartREDetailActivity;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ARouter$$Group$$kasaplug implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.ACTIVITY;
        map.put("/kasaplug/REPlugDetail", RouteMeta.build(routeType, SmartREDetailActivity.class, "/kasaplug/replugdetail", "kasaplug", null, -1, Integer.MIN_VALUE));
        map.put("/kasaplug/plugClassADetail", RouteMeta.build(routeType, ClassADeviceDetailActivity.class, "/kasaplug/plugclassadetail", "kasaplug", null, -1, Integer.MIN_VALUE));
        map.put("/kasaplug/plugDetail", RouteMeta.build(routeType, DeviceDetailActivity.class, "/kasaplug/plugdetail", "kasaplug", null, -1, Integer.MIN_VALUE));
    }
}
