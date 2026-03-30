package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.alibaba.android.arouter.facade.template.IRouteRoot;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppType;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ARouter$$Root$$app implements IRouteRoot {
    @Override // com.alibaba.android.arouter.facade.template.IRouteRoot
    public void loadInto(Map<String, Class<? extends IRouteGroup>> map) {
        map.put("TapoFragment", ARouter$$Group$$TapoFragment.class);
        map.put("TapoIoTUi", ARouter$$Group$$TapoIoTUi.class);
        map.put("account", ARouter$$Group$$account.class);
        map.put("commondevicehome", ARouter$$Group$$commondevicehome.class);
        map.put("discovery", ARouter$$Group$$discovery.class);
        map.put("feedback", ARouter$$Group$$feedback.class);
        map.put(MigrationParams.Trait.GROUP, ARouter$$Group$$group.class);
        map.put("home", ARouter$$Group$$home.class);
        map.put("kasalogin", ARouter$$Group$$kasalogin.class);
        map.put("lightStrip", ARouter$$Group$$lightStrip.class);
        map.put("main", ARouter$$Group$$main.class);
        map.put("ob", ARouter$$Group$$ob.class);
        map.put(ResetParams.ON_BOARDING, ARouter$$Group$$onboarding.class);
        map.put(AppType.TAPO, ARouter$$Group$$tapo.class);
        map.put("tapoGroup", ARouter$$Group$$tapoGroup.class);
        map.put("tapocamera", ARouter$$Group$$tapocamera.class);
        map.put("tapocamerautils", ARouter$$Group$$tapocamerautils.class);
        map.put("tapocare", ARouter$$Group$$tapocare.class);
        map.put("welcome", ARouter$$Group$$welcome.class);
    }
}
