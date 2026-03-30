package com.google.gson.internal;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* JADX INFO: compiled from: UnsafeAllocator.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i {

    /* JADX INFO: compiled from: UnsafeAllocator.java */
    class a extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Method f8306a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f8307b;

        a(Method method, Object obj) {
            this.f8306a = method;
            this.f8307b = obj;
        }

        @Override // com.google.gson.internal.i
        public <T> T c(Class<T> cls) throws Exception {
            i.a(cls);
            return (T) this.f8306a.invoke(this.f8307b, cls);
        }
    }

    /* JADX INFO: compiled from: UnsafeAllocator.java */
    class b extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Method f8308a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f8309b;

        b(Method method, int i11) {
            this.f8308a = method;
            this.f8309b = i11;
        }

        @Override // com.google.gson.internal.i
        public <T> T c(Class<T> cls) throws Exception {
            i.a(cls);
            return (T) this.f8308a.invoke(null, cls, Integer.valueOf(this.f8309b));
        }
    }

    /* JADX INFO: compiled from: UnsafeAllocator.java */
    class c extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Method f8310a;

        c(Method method) {
            this.f8310a = method;
        }

        @Override // com.google.gson.internal.i
        public <T> T c(Class<T> cls) throws Exception {
            i.a(cls);
            return (T) this.f8310a.invoke(null, cls, Object.class);
        }
    }

    /* JADX INFO: compiled from: UnsafeAllocator.java */
    class d extends i {
        d() {
        }

        @Override // com.google.gson.internal.i
        public <T> T c(Class<T> cls) {
            throw new UnsupportedOperationException("Cannot allocate " + cls);
        }
    }

    static void a(Class<?> cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            throw new UnsupportedOperationException("Interface can't be instantiated! Interface name: " + cls.getName());
        }
        if (Modifier.isAbstract(modifiers)) {
            throw new UnsupportedOperationException("Abstract class can't be instantiated! Class name: " + cls.getName());
        }
    }

    public static i b() {
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            return new a(cls.getMethod("allocateInstance", Class.class), declaredField.get(null));
        } catch (Exception unused) {
            try {
                try {
                    Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                    declaredMethod.setAccessible(true);
                    int iIntValue = ((Integer) declaredMethod.invoke(null, Object.class)).intValue();
                    Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                    declaredMethod2.setAccessible(true);
                    return new b(declaredMethod2, iIntValue);
                } catch (Exception unused2) {
                    return new d();
                }
            } catch (Exception unused3) {
                Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                declaredMethod3.setAccessible(true);
                return new c(declaredMethod3);
            }
        }
    }

    public abstract <T> T c(Class<T> cls) throws Exception;
}
