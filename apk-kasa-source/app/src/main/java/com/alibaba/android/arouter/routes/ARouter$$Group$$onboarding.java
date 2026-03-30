package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.tplink.iot.kasadevices.onboarding.subg.view.KasaSubGOnBoardingActivity;
import com.tplink.iot.view.quicksetup.softap.common.SoftApCommonGuideActivity;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ARouter$$Group$$onboarding implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.ACTIVITY;
        map.put("/onboarding/SoftApCommonGuide", RouteMeta.build(routeType, SoftApCommonGuideActivity.class, "/onboarding/softapcommonguide", ResetParams.ON_BOARDING, null, -1, Integer.MIN_VALUE));
        map.put("/onboarding/SubGOnboarding", RouteMeta.build(routeType, KasaSubGOnBoardingActivity.class, "/onboarding/subgonboarding", ResetParams.ON_BOARDING, null, -1, Integer.MIN_VALUE));
    }
}
