package com.google.gson;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: FieldAttributes.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Field f8095a;

    public b(Field field) {
        com.google.gson.internal.a.b(field);
        this.f8095a = field;
    }

    public <T extends Annotation> T a(Class<T> cls) {
        return (T) this.f8095a.getAnnotation(cls);
    }

    public Type b() {
        return this.f8095a.getGenericType();
    }

    public String c() {
        return this.f8095a.getName();
    }
}
