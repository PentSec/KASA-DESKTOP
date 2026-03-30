package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.tplink.iot.kasalogin.KasaLoginActivity;
import com.tplink.iot.kasalogin.WelcomeLandingActivity;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ARouter$$Group$$kasalogin implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.ACTIVITY;
        map.put("/kasalogin/login", RouteMeta.build(routeType, KasaLoginActivity.class, "/kasalogin/login", "kasalogin", null, -1, Integer.MIN_VALUE));
        map.put("/kasalogin/welcome", RouteMeta.build(routeType, WelcomeLandingActivity.class, "/kasalogin/welcome", "kasalogin", null, -1, Integer.MIN_VALUE));
    }
}
