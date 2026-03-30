package com.google.gson.internal;

import com.google.gson.JsonIOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* JADX INFO: compiled from: ConstructorConstructor.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Type, com.google.gson.d<?>> f8166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b4.b f8167b = b4.b.a();

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class a<T> implements com.google.gson.internal.e<T> {
        a() {
        }

        @Override // com.google.gson.internal.e
        public T a() {
            return (T) new ConcurrentHashMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.google.gson.internal.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class C0165b<T> implements com.google.gson.internal.e<T> {
        C0165b() {
        }

        @Override // com.google.gson.internal.e
        public T a() {
            return (T) new TreeMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class c<T> implements com.google.gson.internal.e<T> {
        c() {
        }

        @Override // com.google.gson.internal.e
        public T a() {
            return (T) new LinkedHashMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class d<T> implements com.google.gson.internal.e<T> {
        d() {
        }

        @Override // com.google.gson.internal.e
        public T a() {
            return (T) new LinkedTreeMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class e<T> implements com.google.gson.internal.e<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.gson.internal.i f8172a = com.google.gson.internal.i.b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Class f8173b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Type f8174c;

        e(Class cls, Type type) {
            this.f8173b = cls;
            this.f8174c = type;
        }

        @Override // com.google.gson.internal.e
        public T a() {
            try {
                return (T) this.f8172a.c(this.f8173b);
            } catch (Exception e11) {
                throw new RuntimeException("Unable to invoke no-args constructor for " + this.f8174c + ". Registering an InstanceCreator with Gson for this type may fix this problem.", e11);
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class f<T> implements com.google.gson.internal.e<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.gson.d f8176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Type f8177b;

        f(com.google.gson.d dVar, Type type) {
            this.f8176a = dVar;
            this.f8177b = type;
        }

        @Override // com.google.gson.internal.e
        public T a() {
            return (T) this.f8176a.a(this.f8177b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class g<T> implements com.google.gson.internal.e<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.gson.d f8179a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Type f8180b;

        g(com.google.gson.d dVar, Type type) {
            this.f8179a = dVar;
            this.f8180b = type;
        }

        @Override // com.google.gson.internal.e
        public T a() {
            return (T) this.f8179a.a(this.f8180b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class h<T> implements com.google.gson.internal.e<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Constructor f8182a;

        h(Constructor constructor) {
            this.f8182a = constructor;
        }

        @Override // com.google.gson.internal.e
        public T a() {
            try {
                return (T) this.f8182a.newInstance(null);
            } catch (IllegalAccessException e11) {
                throw new AssertionError(e11);
            } catch (InstantiationException e12) {
                throw new RuntimeException("Failed to invoke " + this.f8182a + " with no args", e12);
            } catch (InvocationTargetException e13) {
                throw new RuntimeException("Failed to invoke " + this.f8182a + " with no args", e13.getTargetException());
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class i<T> implements com.google.gson.internal.e<T> {
        i() {
        }

        @Override // com.google.gson.internal.e
        public T a() {
            return (T) new TreeSet();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class j<T> implements com.google.gson.internal.e<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Type f8185a;

        j(Type type) {
            this.f8185a = type;
        }

        @Override // com.google.gson.internal.e
        public T a() {
            Type type = this.f8185a;
            if (!(type instanceof ParameterizedType)) {
                throw new JsonIOException("Invalid EnumSet type: " + this.f8185a.toString());
            }
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return (T) EnumSet.noneOf((Class) type2);
            }
            throw new JsonIOException("Invalid EnumSet type: " + this.f8185a.toString());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class k<T> implements com.google.gson.internal.e<T> {
        k() {
        }

        @Override // com.google.gson.internal.e
        public T a() {
            return (T) new LinkedHashSet();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class l<T> implements com.google.gson.internal.e<T> {
        l() {
        }

        @Override // com.google.gson.internal.e
        public T a() {
            return (T) new ArrayDeque();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class m<T> implements com.google.gson.internal.e<T> {
        m() {
        }

        @Override // com.google.gson.internal.e
        public T a() {
            return (T) new ArrayList();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class n<T> implements com.google.gson.internal.e<T> {
        n() {
        }

        @Override // com.google.gson.internal.e
        public T a() {
            return (T) new ConcurrentSkipListMap();
        }
    }

    public b(Map<Type, com.google.gson.d<?>> map) {
        this.f8166a = map;
    }

    private <T> com.google.gson.internal.e<T> b(Class<? super T> cls) {
        try {
            Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            if (!declaredConstructor.isAccessible()) {
                this.f8167b.b(declaredConstructor);
            }
            return new h(declaredConstructor);
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    private <T> com.google.gson.internal.e<T> c(Type type, Class<? super T> cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            return SortedSet.class.isAssignableFrom(cls) ? new i() : EnumSet.class.isAssignableFrom(cls) ? new j(type) : Set.class.isAssignableFrom(cls) ? new k() : Queue.class.isAssignableFrom(cls) ? new l() : new m();
        }
        if (Map.class.isAssignableFrom(cls)) {
            return ConcurrentNavigableMap.class.isAssignableFrom(cls) ? new n() : ConcurrentMap.class.isAssignableFrom(cls) ? new a() : SortedMap.class.isAssignableFrom(cls) ? new C0165b() : (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(com.google.gson.reflect.a.get(((ParameterizedType) type).getActualTypeArguments()[0]).getRawType())) ? new d() : new c();
        }
        return null;
    }

    private <T> com.google.gson.internal.e<T> d(Type type, Class<? super T> cls) {
        return new e(cls, type);
    }

    public <T> com.google.gson.internal.e<T> a(com.google.gson.reflect.a<T> aVar) {
        Type type = aVar.getType();
        Class<? super T> rawType = aVar.getRawType();
        com.google.gson.d<?> dVar = this.f8166a.get(type);
        if (dVar != null) {
            return new f(dVar, type);
        }
        com.google.gson.d<?> dVar2 = this.f8166a.get(rawType);
        if (dVar2 != null) {
            return new g(dVar2, type);
        }
        com.google.gson.internal.e<T> eVarB = b(rawType);
        if (eVarB != null) {
            return eVarB;
        }
        com.google.gson.internal.e<T> eVarC = c(type, rawType);
        return eVarC != null ? eVarC : d(type, rawType);
    }

    public String toString() {
        return this.f8166a.toString();
    }
}
