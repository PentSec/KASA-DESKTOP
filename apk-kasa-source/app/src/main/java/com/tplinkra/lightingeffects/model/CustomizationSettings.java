package com.tplinkra.lightingeffects.model;

import com.google.gson.j;
import com.tplinkra.common.attributes.IntegerAttributeValue;

/* JADX INFO: loaded from: classes7.dex */
public class CustomizationSettings {
    private IntegerAttributeValue colors;
    private j initialValues;

    public static final class Builder {
        private IntegerAttributeValue colors;
        private j initialValues;

        public CustomizationSettings build() {
            CustomizationSettings customizationSettings = new CustomizationSettings();
            customizationSettings.setColors(this.colors);
            customizationSettings.setInitialValues(this.initialValues);
            return customizationSettings;
        }

        public Builder colors(IntegerAttributeValue integerAttributeValue) {
            this.colors = integerAttributeValue;
            return this;
        }

        public Builder initialValues(j jVar) {
            this.initialValues = jVar;
            return this;
        }

        private Builder() {
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public IntegerAttributeValue getColors() {
        return this.colors;
    }

    public j getInitialValues() {
        return this.initialValues;
    }

    public boolean isValid() {
        IntegerAttributeValue integerAttributeValue = this.colors;
        return integerAttributeValue == null || integerAttributeValue.isValid();
    }

    public void setColors(IntegerAttributeValue integerAttributeValue) {
        this.colors = integerAttributeValue;
    }

    public void setInitialValues(j jVar) {
        this.initialValues = jVar;
    }
}
