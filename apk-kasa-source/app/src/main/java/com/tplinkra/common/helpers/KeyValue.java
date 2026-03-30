package com.tplinkra.common.helpers;

/* JADX INFO: loaded from: classes7.dex */
public class KeyValue<T> {
    private String key;
    private T value;

    public KeyValue() {
    }

    public String getKey() {
        return this.key;
    }

    public T getValue() {
        return this.value;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setValue(T t11) {
        this.value = t11;
    }

    public KeyValue(String str, T t11) {
        this.key = str;
        this.value = t11;
    }
}
