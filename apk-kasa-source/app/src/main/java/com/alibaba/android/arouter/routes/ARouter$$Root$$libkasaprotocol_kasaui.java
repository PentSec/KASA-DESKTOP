package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.alibaba.android.arouter.facade.template.IRouteRoot;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppType;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ARouter$$Root$$libkasaprotocol_kasaui implements IRouteRoot {
    @Override // com.alibaba.android.arouter.facade.template.IRouteRoot
    public void loadInto(Map<String, Class<? extends IRouteGroup>> map) {
        map.put(AppType.KASA, ARouter$$Group$$kasa.class);
        map.put("kasaDeviceOB", ARouter$$Group$$kasaDeviceOB.class);
        map.put("kasaacount", ARouter$$Group$$kasaacount.class);
        map.put("kasacamera", ARouter$$Group$$kasacamera.class);
        map.put("kasaplug", ARouter$$Group$$kasaplug.class);
        map.put("kasarangeextender", ARouter$$Group$$kasarangeextender.class);
        map.put("kasarouter", ARouter$$Group$$kasarouter.class);
    }
}
