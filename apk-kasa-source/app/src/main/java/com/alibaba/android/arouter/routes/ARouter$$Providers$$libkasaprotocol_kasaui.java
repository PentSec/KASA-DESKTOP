package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppType;
import java.util.Map;
import rd0.d;
import rd0.e;

/* JADX INFO: loaded from: classes.dex */
public class ARouter$$Providers$$libkasaprotocol_kasaui implements IProviderGroup {
    @Override // com.alibaba.android.arouter.facade.template.IProviderGroup
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.PROVIDER;
        map.put("com.tplink.libbaseui.kasa.account.iKasaLoginProvider", RouteMeta.build(routeType, e.class, "/kasaacount/loginRequest", "kasaacount", null, -1, Integer.MIN_VALUE));
        map.put("com.tplink.libtpnetwork.iprovider.kasa.common.iKasaCommonProvider", RouteMeta.build(routeType, d.class, "/kasa/Common", AppType.KASA, null, -1, Integer.MIN_VALUE));
    }
}
