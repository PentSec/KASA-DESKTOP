package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.tplink.hellotp.activity.EnterPasswordActivity;
import com.tplink.hellotp.activity.REDetailActivity;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ARouter$$Group$$kasarangeextender implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.ACTIVITY;
        map.put("/kasarangeextender/changePassword", RouteMeta.build(routeType, EnterPasswordActivity.class, "/kasarangeextender/changepassword", "kasarangeextender", null, -1, Integer.MIN_VALUE));
        map.put("/kasarangeextender/reDetail", RouteMeta.build(routeType, REDetailActivity.class, "/kasarangeextender/redetail", "kasarangeextender", null, -1, Integer.MIN_VALUE));
    }
}
