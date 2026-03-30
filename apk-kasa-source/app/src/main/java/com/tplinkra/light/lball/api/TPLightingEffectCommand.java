package com.tplinkra.light.lball.api;

import com.tplinkra.tpcommon.model.smartlife.iot.Module;
import com.tplinkra.tpcommon.model.smartlife.iot.TPDeviceCommand;
import com.tplinkra.tpcommon.model.smartlife.iot.smartbulb.lightingservice.methods.LightingEffect;
import z3.c;

/* JADX INFO: loaded from: classes7.dex */
public class TPLightingEffectCommand extends TPDeviceCommand {

    @c("smartlife.iot.lighting_effect")
    public LightingEffect lightingEffect;

    public static class LightingEffect extends com.tplinkra.tpcommon.model.smartlife.iot.smartbulb.lightingservice.methods.LightingEffect {
        public LightingEffect(LightingEffect.SetLightingEffect setLightingEffect) {
            super(setLightingEffect);
        }

        public LightingEffect(LightingEffect.GetLightingEffect getLightingEffect) {
            super(getLightingEffect);
        }

        public LightingEffect(LightingEffect.SyncLightingEffect syncLightingEffect) {
            super(syncLightingEffect);
        }

        public LightingEffect(LightingEffect.GetLightingEffectUsage getLightingEffectUsage) {
            super(getLightingEffectUsage);
        }
    }

    public TPLightingEffectCommand(Module module) {
        super(module);
        if (module instanceof LightingEffect) {
            this.lightingEffect = (LightingEffect) module;
        }
    }
}
