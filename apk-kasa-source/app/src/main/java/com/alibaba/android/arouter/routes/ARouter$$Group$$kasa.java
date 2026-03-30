package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppType;
import java.util.Map;
import rd0.d;

/* JADX INFO: loaded from: classes.dex */
public class ARouter$$Group$$kasa implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/kasa/Common", RouteMeta.build(RouteType.PROVIDER, d.class, "/kasa/common", AppType.KASA, null, -1, Integer.MIN_VALUE));
    }
}
