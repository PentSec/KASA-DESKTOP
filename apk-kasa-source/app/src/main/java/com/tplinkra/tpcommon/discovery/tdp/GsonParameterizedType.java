package com.tplinkra.tpcommon.discovery.tdp;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes7.dex */
public class GsonParameterizedType implements ParameterizedType {
    private final Type[] args;
    private final Type owner;
    private final Class raw;

    public GsonParameterizedType(Class cls, Type[] typeArr, Type type) {
        this.raw = cls;
        this.args = typeArr;
        this.owner = type;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type[] getActualTypeArguments() {
        return this.args;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getOwnerType() {
        return this.owner;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getRawType() {
        return this.raw;
    }
}
