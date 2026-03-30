package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import java.util.Map;
import yt.c;

/* JADX INFO: loaded from: classes.dex */
public class ARouter$$Group$$TapoIoTUi implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/TapoIoTUi/common", RouteMeta.build(RouteType.PROVIDER, c.class, "/tapoiotui/common", "tapoiotui", null, -1, Integer.MIN_VALUE));
    }
}
