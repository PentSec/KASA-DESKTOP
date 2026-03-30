package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.tplink.hellotp.features.device.detail.smartiotrouter.SRDetailActivity;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ARouter$$Group$$kasarouter implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/kasarouter/plugDetail", RouteMeta.build(RouteType.ACTIVITY, SRDetailActivity.class, "/kasarouter/plugdetail", "kasarouter", null, -1, Integer.MIN_VALUE));
    }
}
