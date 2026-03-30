package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import java.util.Map;
import rd0.e;

/* JADX INFO: loaded from: classes.dex */
public class ARouter$$Group$$kasaacount implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/kasaacount/loginRequest", RouteMeta.build(RouteType.PROVIDER, e.class, "/kasaacount/loginrequest", "kasaacount", null, -1, Integer.MIN_VALUE));
    }
}
