package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.tplink.iot.base.LocationPrepareActivity;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppType;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ARouter$$Group$$tapo implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/tapo/permissionmanage/location", RouteMeta.build(RouteType.ACTIVITY, LocationPrepareActivity.class, "/tapo/permissionmanage/location", AppType.TAPO, null, -1, Integer.MIN_VALUE));
    }
}
