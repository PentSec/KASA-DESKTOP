package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import java.util.Map;
import u80.b;

/* JADX INFO: loaded from: classes.dex */
public class ARouter$$Group$$taporobothome implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/taporobothome/deviceRequest", RouteMeta.build(RouteType.PROVIDER, b.class, "/taporobothome/devicerequest", "taporobothome", null, -1, Integer.MIN_VALUE));
    }
}
