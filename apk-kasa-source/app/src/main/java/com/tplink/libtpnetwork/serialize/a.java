package com.tplink.libtpnetwork.serialize;

import androidx.annotation.NonNull;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: compiled from: KasaListParameterizedType.java */
/* JADX INFO: loaded from: classes6.dex */
public class a implements ParameterizedType {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Type[] f71098a;

    a(Type[] typeArr) {
        this.f71098a = typeArr;
    }

    @Override // java.lang.reflect.ParameterizedType
    @NonNull
    public Type[] getActualTypeArguments() {
        return this.f71098a;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getOwnerType() {
        return null;
    }

    @Override // java.lang.reflect.ParameterizedType
    @NonNull
    public Type getRawType() {
        return List.class;
    }
}
