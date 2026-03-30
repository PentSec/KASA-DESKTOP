package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import e30.b;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ARouter$$Group$$tapoiothome implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/tapoiothome/deviceRequest", RouteMeta.build(RouteType.PROVIDER, b.class, "/tapoiothome/devicerequest", "tapoiothome", null, -1, Integer.MIN_VALUE));
    }
}
