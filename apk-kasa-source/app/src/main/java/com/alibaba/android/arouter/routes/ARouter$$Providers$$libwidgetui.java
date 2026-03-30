package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import id0.a;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ARouter$$Providers$$libwidgetui implements IProviderGroup {
    @Override // com.alibaba.android.arouter.facade.template.IProviderGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.tplink.libbaseui.appwidget.iWidgetAppLifecycleProvider", RouteMeta.build(RouteType.PROVIDER, a.class, "/widgetapplifecycle/stateRequest", "widgetapplifecycle", null, -1, Integer.MIN_VALUE));
    }
}
