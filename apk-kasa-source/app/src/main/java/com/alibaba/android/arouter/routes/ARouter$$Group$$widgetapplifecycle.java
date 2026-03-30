package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import id0.a;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ARouter$$Group$$widgetapplifecycle implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/widgetapplifecycle/stateRequest", RouteMeta.build(RouteType.PROVIDER, a.class, "/widgetapplifecycle/staterequest", "widgetapplifecycle", null, -1, Integer.MIN_VALUE));
    }
}
