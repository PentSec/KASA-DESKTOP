package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import java.util.Map;
import yt.b;

/* JADX INFO: loaded from: classes.dex */
public class ARouter$$Group$$TapoFragment implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/TapoFragment/lsLightingEffect", RouteMeta.build(RouteType.PROVIDER, b.class, "/tapofragment/lslightingeffect", "tapofragment", null, -1, Integer.MIN_VALUE));
    }
}
