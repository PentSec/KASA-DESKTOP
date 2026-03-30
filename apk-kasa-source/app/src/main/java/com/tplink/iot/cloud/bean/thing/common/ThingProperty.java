package com.tplink.iot.cloud.bean.thing.common;

import com.tplink.iot.cloud.enumerate.PropertyAccessMode;

/* JADX INFO: loaded from: classes4.dex */
public class ThingProperty {
    private PropertyAccessMode accessMode = PropertyAccessMode.WRITE;
    private String dataType;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f24863id;
    private boolean required;
    private ThingPropertySpec specs;

    public PropertyAccessMode getAccessMode() {
        return this.accessMode;
    }

    public String getDataType() {
        return this.dataType;
    }

    public String getId() {
        return this.f24863id;
    }

    public ThingPropertySpec getSpecs() {
        return this.specs;
    }

    public boolean isRequired() {
        return this.required;
    }

    public void setAccessMode(PropertyAccessMode propertyAccessMode) {
        this.accessMode = propertyAccessMode;
    }

    public void setDataType(String str) {
        this.dataType = str;
    }

    public void setId(String str) {
        this.f24863id = str;
    }

    public void setRequired(boolean z11) {
        this.required = z11;
    }

    public void setSpecs(ThingPropertySpec thingPropertySpec) {
        this.specs = thingPropertySpec;
    }
}
