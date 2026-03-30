package com.google.common.reflect;

import com.google.common.base.l;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: TypeCapture.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class c<T> {
    c() {
    }

    final Type capture() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        l.k(genericSuperclass instanceof ParameterizedType, "%s isn't parameterized", genericSuperclass);
        return ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
    }
}
