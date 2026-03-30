package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import java.util.Map;
import y10.a;

/* JADX INFO: loaded from: classes.dex */
public class ARouter$$Group$$kasahome implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/kasahome/deviceRequest", RouteMeta.build(RouteType.PROVIDER, a.class, "/kasahome/devicerequest", "kasahome", null, -1, Integer.MIN_VALUE));
    }
}
