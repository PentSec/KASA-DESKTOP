package de0;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: GsonParameterizedType.java */
/* JADX INFO: loaded from: classes6.dex */
public class a implements ParameterizedType {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f74675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Type[] f74676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Type f74677c;

    public a(Class cls, Type[] typeArr, Type type) {
        this.f74675a = cls;
        this.f74676b = typeArr;
        this.f74677c = type;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type[] getActualTypeArguments() {
        return this.f74676b;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getOwnerType() {
        return this.f74677c;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getRawType() {
        return this.f74675a;
    }
}
