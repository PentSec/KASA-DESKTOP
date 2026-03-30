package com.tplinkra.lightingeffects.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.lightingeffects.model.CustomizedEffect;

/* JADX INFO: loaded from: classes7.dex */
public class UpdateCustomizedEffectVersionResponse extends Response {
    private CustomizedEffect effect;

    public CustomizedEffect getEffect() {
        return this.effect;
    }

    public void setEffect(CustomizedEffect customizedEffect) {
        this.effect = customizedEffect;
    }
}
