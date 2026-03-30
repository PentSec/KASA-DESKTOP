package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.tplink.iot.view.tapocare.BillingActivity;
import com.tplink.iot.view.tapocare.BillingDialogActivity;
import com.tplink.iot.view.tapocare.TrialDialogActivity;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ARouter$$Group$$tapocare implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.ACTIVITY;
        map.put("/tapocare/billing", RouteMeta.build(routeType, BillingActivity.class, "/tapocare/billing", "tapocare", null, -1, Integer.MIN_VALUE));
        map.put("/tapocare/billingdialog", RouteMeta.build(routeType, BillingDialogActivity.class, "/tapocare/billingdialog", "tapocare", null, -1, Integer.MIN_VALUE));
        map.put("/tapocare/trialdialog", RouteMeta.build(routeType, TrialDialogActivity.class, "/tapocare/trialdialog", "tapocare", null, -1, Integer.MIN_VALUE));
    }
}
