package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import i20.a;
import i20.b;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ARouter$$Providers$$libtapocameraapi implements IProviderGroup {
    @Override // com.alibaba.android.arouter.facade.template.IProviderGroup
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.PROVIDER;
        map.put("com.tplink.libtpnetwork.iprovider.tapo.camera.iTapoCameraProvider", RouteMeta.build(routeType, a.class, "/tapocamerahome/deviceRequest", "tapocamerahome", null, -1, Integer.MIN_VALUE));
        map.put("com.tplink.libtpnetwork.iprovider.tapo.camera.iTapoSubCameraDeviceProvider", RouteMeta.build(routeType, b.class, "/tapocamerasubcamera/deviceRequest", "tapocamerasubcamera", null, -1, Integer.MIN_VALUE));
    }
}
