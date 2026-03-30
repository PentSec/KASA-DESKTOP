package com.tplink.iot.cloud.bean.kasadatamigration;

/* JADX INFO: loaded from: classes4.dex */
public class MigrationParams {
    private String trait;

    public @interface Trait {
        public static final String GROUP = "group";
        public static final String LIGHTING_EFFECT = "lightingEffect";
        public static final String SMART_ACTION = "smartAction";
    }

    public String getTrait() {
        return this.trait;
    }

    public void setTrait(String str) {
        this.trait = str;
    }
}
