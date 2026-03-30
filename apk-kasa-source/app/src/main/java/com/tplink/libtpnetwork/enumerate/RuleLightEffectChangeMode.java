package com.tplink.libtpnetwork.enumerate;

import com.tplink.iot.cloud.bean.thing.common.ThingRuleLightEffect;

/* JADX INFO: loaded from: classes6.dex */
public enum RuleLightEffectChangeMode {
    MODE_DIRECT(ThingRuleLightEffect.ChangeMode.MODE_DIRECT),
    MODE_BLN(ThingRuleLightEffect.ChangeMode.MODE_BLN);

    private String name;

    RuleLightEffectChangeMode(String str) {
        this.name = str;
    }

    public static RuleLightEffectChangeMode fromString(String str) {
        return ThingRuleLightEffect.ChangeMode.MODE_BLN.equals(str) ? MODE_BLN : MODE_DIRECT;
    }

    public String getName() {
        return this.name;
    }
}
