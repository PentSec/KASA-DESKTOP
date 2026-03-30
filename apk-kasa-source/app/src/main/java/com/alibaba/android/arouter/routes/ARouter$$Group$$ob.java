package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.tplink.iot.view.quicksetup.bulb.kasa.ConnectingToDeviceMixFragment;
import com.tplink.iot.view.quicksetup.common.FurtherSelectDeviceModelActivity;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ARouter$$Group$$ob implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/ob/connecting_ap", RouteMeta.build(RouteType.FRAGMENT, ConnectingToDeviceMixFragment.class, "/ob/connecting_ap", "ob", null, -1, Integer.MIN_VALUE));
        map.put("/ob/furtherselectmodel", RouteMeta.build(RouteType.ACTIVITY, FurtherSelectDeviceModelActivity.class, "/ob/furtherselectmodel", "ob", null, -1, Integer.MIN_VALUE));
    }
}
