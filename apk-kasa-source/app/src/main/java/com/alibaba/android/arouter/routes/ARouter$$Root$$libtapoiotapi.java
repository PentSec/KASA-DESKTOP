package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.alibaba.android.arouter.facade.template.IRouteRoot;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ARouter$$Root$$libtapoiotapi implements IRouteRoot {
    @Override // com.alibaba.android.arouter.facade.template.IRouteRoot
    public void loadInto(Map<String, Class<? extends IRouteGroup>> map) {
        map.put("tapoiotbulb", ARouter$$Group$$tapoiotbulb.class);
        map.put("tapoiothome", ARouter$$Group$$tapoiothome.class);
        map.put("tapoiotsensor", ARouter$$Group$$tapoiotsensor.class);
        map.put("tapoiotsubiot", ARouter$$Group$$tapoiotsubiot.class);
        map.put("tapoiotswitch", ARouter$$Group$$tapoiotswitch.class);
    }
}
