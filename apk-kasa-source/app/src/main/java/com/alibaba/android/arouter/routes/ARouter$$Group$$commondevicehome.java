package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.tplink.iot.Utils.iot.n;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ARouter$$Group$$commondevicehome implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/commondevicehome/deviceRequest", RouteMeta.build(RouteType.PROVIDER, n.class, "/commondevicehome/devicerequest", "commondevicehome", null, -1, Integer.MIN_VALUE));
    }
}
