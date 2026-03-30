package com.samskivert.mustache;

import com.samskivert.mustache.d;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: DefaultCollector.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends com.samskivert.mustache.a {

    /* JADX INFO: compiled from: DefaultCollector.java */
    class a implements d.v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Method f10283a;

        a(Method method) {
            this.f10283a = method;
        }

        @Override // com.samskivert.mustache.d.v
        public Object a(Object obj, String str) throws Exception {
            return this.f10283a.invoke(obj, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: com.samskivert.mustache.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultCollector.java */
    class C0188b implements d.v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Field f10285a;

        C0188b(Field field) {
            this.f10285a = field;
        }

        @Override // com.samskivert.mustache.d.v
        public Object a(Object obj, String str) throws Exception {
            return this.f10285a.get(obj);
        }
    }

    /* JADX INFO: compiled from: DefaultCollector.java */
    class c implements d.v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Method f10287a;

        c(Method method) {
            this.f10287a = method;
        }

        @Override // com.samskivert.mustache.d.v
        public Object a(Object obj, String str) throws Exception {
            return this.f10287a.invoke(obj, new Object[0]);
        }
    }

    private void e(Set<Class<?>> set, Class<?> cls, boolean z11) {
        if (z11) {
            set.add(cls);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            e(set, cls2, true);
        }
    }

    private Method j(Method method) {
        if (!method.isAccessible()) {
            method.setAccessible(true);
        }
        return method;
    }

    @Override // com.samskivert.mustache.d.e
    public <K, V> Map<K, V> b() {
        return new ConcurrentHashMap();
    }

    @Override // com.samskivert.mustache.a, com.samskivert.mustache.d.e
    public d.v c(Object obj, String str) {
        d.v vVarC = super.c(obj, str);
        if (vVarC != null) {
            return vVarC;
        }
        Class<?> cls = obj.getClass();
        Method methodH = h(cls, str);
        if (methodH != null) {
            return new a(methodH);
        }
        Field fieldF = f(cls, str);
        if (fieldF != null) {
            return new C0188b(fieldF);
        }
        Method methodG = g(cls, str);
        if (methodG != null) {
            return new c(methodG);
        }
        return null;
    }

    protected Field f(Class<?> cls, String str) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            if (!declaredField.isAccessible()) {
                declaredField.setAccessible(true);
            }
            return declaredField;
        } catch (Exception unused) {
            Class<? super Object> superclass = cls.getSuperclass();
            if (superclass == Object.class || superclass == null) {
                return null;
            }
            return f(cls.getSuperclass(), str);
        }
    }

    protected Method g(Class<?> cls, String str) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (cls != null && cls != Object.class) {
            e(linkedHashSet, cls, false);
            cls = cls.getSuperclass();
        }
        Iterator<Class<?>> it = linkedHashSet.iterator();
        while (it.hasNext()) {
            Method methodI = i(it.next(), str);
            if (methodI != null) {
                return methodI;
            }
        }
        return null;
    }

    protected Method h(Class<?> cls, String str) {
        while (cls != null && cls != Object.class) {
            Method methodI = i(cls, str);
            if (methodI != null) {
                return methodI;
            }
            cls = cls.getSuperclass();
        }
        return null;
    }

    protected Method i(Class<?> cls, String str) {
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, new Class[0]);
            if (!declaredMethod.getReturnType().equals(Void.TYPE)) {
                return j(declaredMethod);
            }
        } catch (Exception unused) {
        }
        String str2 = Character.toUpperCase(str.charAt(0)) + str.substring(1);
        try {
            Method declaredMethod2 = cls.getDeclaredMethod("get" + str2, new Class[0]);
            if (!declaredMethod2.getReturnType().equals(Void.TYPE)) {
                return j(declaredMethod2);
            }
        } catch (Exception unused2) {
        }
        try {
            Method declaredMethod3 = cls.getDeclaredMethod("is" + str2, new Class[0]);
            if (declaredMethod3.getReturnType().equals(Boolean.TYPE) || declaredMethod3.getReturnType().equals(Boolean.class)) {
                return j(declaredMethod3);
            }
            return null;
        } catch (Exception unused3) {
            return null;
        }
    }
}
