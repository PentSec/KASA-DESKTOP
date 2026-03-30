package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import i20.b;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ARouter$$Group$$tapocamerasubcamera implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/tapocamerasubcamera/deviceRequest", RouteMeta.build(RouteType.PROVIDER, b.class, "/tapocamerasubcamera/devicerequest", "tapocamerasubcamera", null, -1, Integer.MIN_VALUE));
    }
}
