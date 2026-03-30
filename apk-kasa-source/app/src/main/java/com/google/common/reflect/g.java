package com.google.common.reflect;

import com.google.common.collect.Sets;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Set;

/* JADX INFO: compiled from: TypeVisitor.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<Type> f7947a = Sets.d();

    g() {
    }

    public final void a(Type... types) {
        for (Type type : types) {
            if (type != null && this.f7947a.add(type)) {
                try {
                    if (type instanceof TypeVariable) {
                        e((TypeVariable) type);
                    } else if (type instanceof WildcardType) {
                        f((WildcardType) type);
                    } else if (type instanceof ParameterizedType) {
                        d((ParameterizedType) type);
                    } else if (type instanceof Class) {
                        b((Class) type);
                    } else {
                        if (!(type instanceof GenericArrayType)) {
                            throw new AssertionError("Unknown type: " + type);
                        }
                        c((GenericArrayType) type);
                    }
                } catch (Throwable th2) {
                    this.f7947a.remove(type);
                    throw th2;
                }
            }
        }
    }

    abstract void e(TypeVariable<?> t11);

    abstract void f(WildcardType t11);

    void b(Class<?> t11) {
    }

    void c(GenericArrayType t11) {
    }

    void d(ParameterizedType t11) {
    }
}
