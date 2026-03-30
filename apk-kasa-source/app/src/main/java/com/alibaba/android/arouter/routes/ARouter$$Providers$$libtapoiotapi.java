package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import e30.a;
import e30.b;
import e30.c;
import e30.d;
import e30.e;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ARouter$$Providers$$libtapoiotapi implements IProviderGroup {
    @Override // com.alibaba.android.arouter.facade.template.IProviderGroup
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.PROVIDER;
        map.put("com.tplink.libtpnetwork.iprovider.tapo.iot.sensor.iTapoSensorProvider", RouteMeta.build(routeType, c.class, "/tapoiotsensor/deviceRequest", "tapoiotsensor", null, -1, Integer.MIN_VALUE));
        map.put("com.tplink.libtpnetwork.iprovider.tapo.iot.switches.iTapoSwitchProvider", RouteMeta.build(routeType, e.class, "/tapoiotswitch/deviceRequest", "tapoiotswitch", null, -1, Integer.MIN_VALUE));
        map.put("com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoIoTProvider", RouteMeta.build(routeType, b.class, "/tapoiothome/deviceRequest", "tapoiothome", null, -1, Integer.MIN_VALUE));
        map.put("com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoSubIoTDeviceProvider", RouteMeta.build(routeType, d.class, "/tapoiotsubiot/deviceRequest", "tapoiotsubiot", null, -1, Integer.MIN_VALUE));
        map.put("com.tplink.libtpnetwork.iprovider.tapo.iot.bulb.iTapoBulbProvider", RouteMeta.build(routeType, a.class, "/tapoiotbulb/deviceRequest", "tapoiotbulb", null, -1, Integer.MIN_VALUE));
    }
}
