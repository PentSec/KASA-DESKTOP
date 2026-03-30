package com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model;

/* JADX INFO: loaded from: classes6.dex */
public class PredefinedEffectTemplate {
    private Long createdOn;
    private String predefinedEffectId;
    private String template;
    private Long updatedOn;

    public static final class PredefinedEffectTemplateBuilder {
        private Long createdOn;
        private String predefinedEffectId;
        private String template;
        private Long updatedOn;

        public PredefinedEffectTemplate build() {
            PredefinedEffectTemplate predefinedEffectTemplate = new PredefinedEffectTemplate();
            predefinedEffectTemplate.setPredefinedEffectId(this.predefinedEffectId);
            predefinedEffectTemplate.setTemplate(this.template);
            predefinedEffectTemplate.setCreatedOn(this.createdOn);
            predefinedEffectTemplate.setUpdatedOn(this.updatedOn);
            return predefinedEffectTemplate;
        }

        public PredefinedEffectTemplateBuilder createdOn(Long l11) {
            this.createdOn = l11;
            return this;
        }

        public PredefinedEffectTemplateBuilder predefinedEffectId(String str) {
            this.predefinedEffectId = str;
            return this;
        }

        public PredefinedEffectTemplateBuilder template(String str) {
            this.template = str;
            return this;
        }

        public PredefinedEffectTemplateBuilder updatedOn(Long l11) {
            this.updatedOn = l11;
            return this;
        }

        private PredefinedEffectTemplateBuilder() {
        }
    }

    public static PredefinedEffectTemplateBuilder builder() {
        return new PredefinedEffectTemplateBuilder();
    }

    public Long getCreatedOn() {
        return this.createdOn;
    }

    public String getPredefinedEffectId() {
        return this.predefinedEffectId;
    }

    public String getTemplate() {
        return this.template;
    }

    public Long getUpdatedOn() {
        return this.updatedOn;
    }

    public void setCreatedOn(Long l11) {
        this.createdOn = l11;
    }

    public void setPredefinedEffectId(String str) {
        this.predefinedEffectId = str;
    }

    public void setTemplate(String str) {
        this.template = str;
    }

    public void setUpdatedOn(Long l11) {
        this.updatedOn = l11;
    }
}
