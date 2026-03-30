package com.tplinkra.common.helpers;

/* JADX INFO: loaded from: classes7.dex */
public class BooleanValue {
    private Boolean value;

    public Boolean getValue() {
        return this.value;
    }

    public void setValue(Boolean bool) {
        this.value = bool;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public BooleanValue m118clone() {
        BooleanValue booleanValue = new BooleanValue();
        booleanValue.setValue(this.value);
        return booleanValue;
    }
}
