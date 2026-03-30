package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.tplink.hellotp.features.device.deviceavailability.AddNewDeviceActivity;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ARouter$$Group$$kasaDeviceOB implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/kasaDeviceOB/kasaDeviceOnboarding", RouteMeta.build(RouteType.ACTIVITY, AddNewDeviceActivity.class, "/kasadeviceob/kasadeviceonboarding", "kasadeviceob", null, -1, Integer.MIN_VALUE));
    }
}
