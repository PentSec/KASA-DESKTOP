package com.cronutils.model.field.value;

/* JADX INFO: loaded from: classes.dex */
public class IntegerFieldValue extends FieldValue<Integer> {
    private int value;

    public IntegerFieldValue(int i11) {
        this.value = i11;
    }

    @Override // com.cronutils.model.field.value.FieldValue
    public Integer getValue() {
        return Integer.valueOf(this.value);
    }
}
