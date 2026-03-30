package com.cronutils.model.field.value;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class FieldValue<T extends Serializable> implements Serializable {
    public abstract T getValue();

    public final String toString() {
        return String.format("%s", getValue());
    }
}
