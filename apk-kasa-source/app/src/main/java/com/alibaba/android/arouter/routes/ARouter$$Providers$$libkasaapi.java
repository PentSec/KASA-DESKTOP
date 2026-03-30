package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import java.util.Map;
import y10.a;

/* JADX INFO: loaded from: classes.dex */
public class ARouter$$Providers$$libkasaapi implements IProviderGroup {
    @Override // com.alibaba.android.arouter.facade.template.IProviderGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.tplink.libtpnetwork.iprovider.kasa.iKasaProvider", RouteMeta.build(RouteType.PROVIDER, a.class, "/kasahome/deviceRequest", "kasahome", null, -1, Integer.MIN_VALUE));
    }
}
