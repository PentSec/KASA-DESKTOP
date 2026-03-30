package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import java.util.Map;
import yt.a;

/* JADX INFO: loaded from: classes.dex */
public class ARouter$$Group$$tapocamerautils implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/tapocamerautils/utils", RouteMeta.build(RouteType.PROVIDER, a.class, "/tapocamerautils/utils", "tapocamerautils", null, -1, Integer.MIN_VALUE));
    }
}
