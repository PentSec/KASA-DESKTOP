package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.tplink.iot.devices.lightstrip.view.LightStripEffectsActivity;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ARouter$$Group$$lightStrip implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/lightStrip/effects", RouteMeta.build(RouteType.ACTIVITY, LightStripEffectsActivity.class, "/lightstrip/effects", "lightstrip", null, -1, Integer.MIN_VALUE));
    }
}
