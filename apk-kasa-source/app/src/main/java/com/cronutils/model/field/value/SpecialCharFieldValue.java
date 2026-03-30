package com.cronutils.model.field.value;

import k1.a;

/* JADX INFO: loaded from: classes.dex */
public class SpecialCharFieldValue extends FieldValue<SpecialChar> {
    private SpecialChar specialChar;

    public SpecialCharFieldValue(SpecialChar specialChar) {
        this.specialChar = SpecialChar.NONE;
        a.b(specialChar, "special char must not be null");
        this.specialChar = specialChar;
    }

    @Override // com.cronutils.model.field.value.FieldValue
    public SpecialChar getValue() {
        return this.specialChar;
    }
}
