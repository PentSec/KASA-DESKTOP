package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.tplink.iot.Utils.iot.n;
import java.util.Map;
import yt.a;
import yt.b;
import yt.c;

/* JADX INFO: loaded from: classes.dex */
public class ARouter$$Providers$$app implements IProviderGroup {
    @Override // com.alibaba.android.arouter.facade.template.IProviderGroup
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.PROVIDER;
        map.put("com.tplink.libbaseui.tapoiot.provider.ITapoIoTFragmentProvider", RouteMeta.build(routeType, b.class, "/TapoFragment/lsLightingEffect", "TapoFragment", null, -1, Integer.MIN_VALUE));
        map.put("com.tplink.libtpnetwork.iprovider.tapo.camera.ITapoCameraUtilsProvider", RouteMeta.build(routeType, a.class, "/tapocamerautils/utils", "tapocamerautils", null, -1, Integer.MIN_VALUE));
        map.put("com.tplink.libtpnetwork.iprovider.commondevice.iCommonDeviceProvider", RouteMeta.build(routeType, n.class, "/commondevicehome/deviceRequest", "commondevicehome", null, -1, Integer.MIN_VALUE));
        map.put("com.tplink.libbaseui.tapoiot.provider.ITapoIoTUiProvider", RouteMeta.build(routeType, c.class, "/TapoIoTUi/common", "TapoIoTUi", null, -1, Integer.MIN_VALUE));
    }
}
