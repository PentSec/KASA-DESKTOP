package com.tplink.libtpnetwork.IoTNetwork.bean.colorbulb;

import com.google.gson.h;
import com.google.gson.reflect.a;
import com.tplink.iot.cloud.bean.thing.common.ThingRuleLightEffect;
import com.tplink.libtapocameranetwork.util.JsonUtils;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import xc0.b;

/* JADX INFO: loaded from: classes6.dex */
public class LightEffectRuleBean extends ThingRuleLightEffect {
    private transient List<LightStateBean> statusList;

    public LightEffectRuleBean() {
        this.statusList = new ArrayList();
    }

    private static h covertToJsonElement(List<LightStateBean> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (LightStateBean lightStateBean : list) {
                arrayList.add(Arrays.asList(Integer.valueOf(lightStateBean.getBrightness()), Integer.valueOf(lightStateBean.getHue()), Integer.valueOf(lightStateBean.getSaturation()), Integer.valueOf(lightStateBean.getColorTemp())));
            }
        }
        return (h) b.a(b.j(arrayList), h.class);
    }

    private static List<LightStateBean> transformFromJsonElement(h hVar) {
        List<List> list = (List) JsonUtils.b(b.g(hVar), new a<List<List<Integer>>>() { // from class: com.tplink.libtpnetwork.IoTNetwork.bean.colorbulb.LightEffectRuleBean.1
        }.getType());
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (List list2 : list) {
                if (list2 != null && list2.size() == 4) {
                    arrayList.add(new LightStateBean((List<Integer>) list2));
                }
            }
        }
        return arrayList;
    }

    public List<LightStateBean> getStatusList() {
        return this.statusList;
    }

    public void setStatusList(List<LightStateBean> list) {
        this.statusList = list;
        setColorStatusList(covertToJsonElement(list));
    }

    public LightEffectRuleBean(ThingRuleLightEffect thingRuleLightEffect) {
        this.statusList = new ArrayList();
        if (thingRuleLightEffect == null) {
            return;
        }
        setId(thingRuleLightEffect.getId());
        setSceneName(thingRuleLightEffect.getSceneName());
        setChangeMode(thingRuleLightEffect.getChangeMode());
        setChangeTime(thingRuleLightEffect.getChangeTime());
        h colorStatusList = thingRuleLightEffect.getColorStatusList();
        if (colorStatusList != null) {
            this.statusList = transformFromJsonElement(colorStatusList);
        }
    }
}
