package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import java.util.Map;
import u80.b;

/* JADX INFO: loaded from: classes.dex */
public class ARouter$$Providers$$libtpnetwork implements IProviderGroup {
    @Override // com.alibaba.android.arouter.facade.template.IProviderGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.tplink.libtpnetwork.iprovider.tapo.robot.iTapoRobotProvider", RouteMeta.build(RouteType.PROVIDER, b.class, "/taporobothome/deviceRequest", "taporobothome", null, -1, Integer.MIN_VALUE));
    }
}
