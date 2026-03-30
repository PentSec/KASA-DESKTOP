package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.tplink.iot.view.group.device.DeviceShowGroupListActivity;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ARouter$$Group$$tapoGroup implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/tapoGroup/tapoGroupList", RouteMeta.build(RouteType.ACTIVITY, DeviceShowGroupListActivity.class, "/tapogroup/tapogrouplist", "tapogroup", null, -1, Integer.MIN_VALUE));
    }
}
