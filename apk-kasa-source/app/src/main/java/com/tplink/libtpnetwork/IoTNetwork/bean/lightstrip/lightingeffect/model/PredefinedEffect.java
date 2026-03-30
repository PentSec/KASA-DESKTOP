package com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model;

import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes.ColorHSBAttributeValue;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class PredefinedEffect extends AbstractLightingEffect {
    private Integer active = LightingEffectsConstants.INACTIVE;
    private String customId;

    public static final class PredefinedEffectBuilder {
        private Integer active;
        private String animationType;
        private List<ColorHSBAttributeValue> colorRegistry;
        private Long createdOn;
        private String customId;
        private CustomizationSettings customization;
        private ExpansionStrategy expansionStrategy;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private String f70264id;
        private LightingEffectMeta meta;
        private List<Segment> segments;
        private LightingEffectSettings settings;
        private Type type;
        private Long updatedOn;
        private Integer version;

        public PredefinedEffectBuilder active(Integer num) {
            this.active = num;
            return this;
        }

        public PredefinedEffectBuilder animationType(String str) {
            this.animationType = str;
            return this;
        }

        public PredefinedEffect build() {
            PredefinedEffect predefinedEffect = new PredefinedEffect();
            predefinedEffect.setCustomId(this.customId);
            predefinedEffect.setId(this.f70264id);
            predefinedEffect.setType(this.type);
            predefinedEffect.setExpansionStrategy(this.expansionStrategy);
            predefinedEffect.setMeta(this.meta);
            predefinedEffect.setColorRegistry(this.colorRegistry);
            predefinedEffect.setSettings(this.settings);
            predefinedEffect.setSegments(this.segments);
            predefinedEffect.setCustomization(this.customization);
            predefinedEffect.setAnimationType(this.animationType);
            Integer num = this.version;
            if (num == null) {
                predefinedEffect.setVersion(LightingEffectsConstants.DEFAULT_VERSION);
            } else {
                predefinedEffect.setVersion(num);
            }
            Integer num2 = this.active;
            if (num2 == null) {
                predefinedEffect.setActive(LightingEffectsConstants.INACTIVE);
            } else {
                predefinedEffect.setActive(num2);
            }
            predefinedEffect.setCreatedOn(this.createdOn);
            predefinedEffect.setUpdatedOn(this.updatedOn);
            return predefinedEffect;
        }

        public PredefinedEffectBuilder colorRegistry(List<ColorHSBAttributeValue> list) {
            this.colorRegistry = list;
            return this;
        }

        public PredefinedEffectBuilder createdOn(Long l11) {
            this.createdOn = l11;
            return this;
        }

        public PredefinedEffectBuilder customId(String str) {
            this.customId = str;
            return this;
        }

        public PredefinedEffectBuilder customization(CustomizationSettings customizationSettings) {
            this.customization = customizationSettings;
            return this;
        }

        public PredefinedEffectBuilder expansionStrategy(ExpansionStrategy expansionStrategy) {
            this.expansionStrategy = expansionStrategy;
            return this;
        }

        public PredefinedEffectBuilder id(String str) {
            this.f70264id = str;
            return this;
        }

        public PredefinedEffectBuilder meta(LightingEffectMeta lightingEffectMeta) {
            this.meta = lightingEffectMeta;
            return this;
        }

        public PredefinedEffectBuilder segments(List<Segment> list) {
            this.segments = list;
            return this;
        }

        public PredefinedEffectBuilder settings(LightingEffectSettings lightingEffectSettings) {
            this.settings = lightingEffectSettings;
            return this;
        }

        public PredefinedEffectBuilder type(Type type) {
            this.type = type;
            return this;
        }

        public PredefinedEffectBuilder updatedOn(Long l11) {
            this.updatedOn = l11;
            return this;
        }

        public PredefinedEffectBuilder version(Integer num) {
            this.version = num;
            return this;
        }

        private PredefinedEffectBuilder() {
        }
    }

    public static PredefinedEffectBuilder builder() {
        return new PredefinedEffectBuilder();
    }

    public Integer getActive() {
        return this.active;
    }

    public String getCustomId() {
        return this.customId;
    }

    public void setActive(Integer num) {
        this.active = num;
    }

    public void setCustomId(String str) {
        this.customId = str;
    }
}
