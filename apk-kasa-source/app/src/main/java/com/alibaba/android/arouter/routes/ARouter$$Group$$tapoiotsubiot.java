package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import e30.d;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ARouter$$Group$$tapoiotsubiot implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/tapoiotsubiot/deviceRequest", RouteMeta.build(RouteType.PROVIDER, d.class, "/tapoiotsubiot/devicerequest", "tapoiotsubiot", null, -1, Integer.MIN_VALUE));
    }
}
