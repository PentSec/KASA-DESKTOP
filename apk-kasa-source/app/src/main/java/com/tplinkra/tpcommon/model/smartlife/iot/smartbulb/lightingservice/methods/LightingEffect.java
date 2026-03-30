package com.tplinkra.tpcommon.model.smartlife.iot.smartbulb.lightingservice.methods;

import com.tplinkra.tpcommon.model.smartlife.iot.Method;
import com.tplinkra.tpcommon.model.smartlife.iot.Module;

/* JADX INFO: loaded from: classes7.dex */
public class LightingEffect extends Module {
    public GetLightingEffect get_lighting_effect;
    public GetLightingEffectUsage get_lighting_effect_usage;
    public SetLightingEffect set_lighting_effect;
    public SyncLightingEffect sync_lighting_effect;

    public static class GetLightingEffect extends LightingEffectData {
    }

    public static class GetLightingEffectUsage extends Method {

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        public String f73661id;
        public Integer usage_flag;
        public Integer used;
    }

    public static class SetLightingEffect extends LightingEffectData {
    }

    public static class SyncLightingEffect extends LightingEffectData {
        public String old_id;
    }

    public LightingEffect(SetLightingEffect setLightingEffect) {
        this.set_lighting_effect = setLightingEffect;
    }

    public LightingEffect(GetLightingEffect getLightingEffect) {
        this.get_lighting_effect = getLightingEffect;
    }

    public LightingEffect(SyncLightingEffect syncLightingEffect) {
        this.sync_lighting_effect = syncLightingEffect;
    }

    public LightingEffect(GetLightingEffectUsage getLightingEffectUsage) {
        this.get_lighting_effect_usage = getLightingEffectUsage;
    }
}
