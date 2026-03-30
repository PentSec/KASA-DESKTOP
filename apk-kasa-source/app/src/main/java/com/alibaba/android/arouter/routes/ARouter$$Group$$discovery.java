package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.tplink.iot.view.quicksetup.discovery.DiscoveryDeviceListActivity;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ARouter$$Group$$discovery implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/discovery/deviceList", RouteMeta.build(RouteType.ACTIVITY, DiscoveryDeviceListActivity.class, "/discovery/devicelist", "discovery", null, -1, Integer.MIN_VALUE));
    }
}
