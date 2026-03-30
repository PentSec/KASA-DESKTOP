package com.tplink.tdp.tlv.adapter;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: ConstructorConstructor.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.tplink.tdp.tlv.adapter.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class C0427a<T> implements b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Constructor f71940a;

        C0427a(Constructor constructor) {
            this.f71940a = constructor;
        }

        @Override // com.tplink.tdp.tlv.adapter.b
        public T a() {
            try {
                int length = this.f71940a.getParameterTypes().length;
                return (T) this.f71940a.newInstance(length > 0 ? new Object[length] : null);
            } catch (IllegalAccessException e11) {
                throw new AssertionError(e11);
            } catch (InstantiationException e12) {
                throw new RuntimeException("Failed to invoke " + this.f71940a + " with no args", e12);
            } catch (InvocationTargetException e13) {
                throw new RuntimeException("Failed to invoke " + this.f71940a + " with no args", e13.getTargetException());
            }
        }
    }

    private <T> b<T> b(Class<? super T> cls) {
        Constructor<?> declaredConstructor;
        Constructor<?>[] declaredConstructors;
        try {
            declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
        } catch (NoSuchMethodException unused) {
            declaredConstructor = null;
        }
        if (declaredConstructor == null && (declaredConstructors = cls.getDeclaredConstructors()) != null && declaredConstructors.length > 0) {
            declaredConstructor = declaredConstructors[0];
        }
        if (declaredConstructor == null) {
            return null;
        }
        return new C0427a(declaredConstructor);
    }

    public <T> b<T> a(e<T> eVar) {
        b<T> bVarB = b(eVar.a());
        if (bVarB != null) {
            return bVarB;
        }
        return null;
    }
}
