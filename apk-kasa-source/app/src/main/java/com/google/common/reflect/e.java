package com.google.common.reflect;

import com.google.common.base.i;
import com.google.common.base.l;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.google.common.reflect.Types;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: TypeResolver.java */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f7936a;

    /* JADX INFO: compiled from: TypeResolver.java */
    class a extends g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Map f7937b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Type f7938c;

        a(final Map val$mappings, final Type val$to) {
            this.f7937b = val$mappings;
            this.f7938c = val$to;
        }

        @Override // com.google.common.reflect.g
        void b(Class<?> fromClass) {
            if (this.f7938c instanceof WildcardType) {
                return;
            }
            throw new IllegalArgumentException("No type mapping from " + fromClass + " to " + this.f7938c);
        }

        @Override // com.google.common.reflect.g
        void c(GenericArrayType fromArrayType) {
            Type type = this.f7938c;
            if (type instanceof WildcardType) {
                return;
            }
            Type typeI = Types.i(type);
            l.k(typeI != null, "%s is not an array type.", this.f7938c);
            e.g(this.f7937b, fromArrayType.getGenericComponentType(), typeI);
        }

        @Override // com.google.common.reflect.g
        void d(ParameterizedType fromParameterizedType) {
            Type type = this.f7938c;
            if (type instanceof WildcardType) {
                return;
            }
            ParameterizedType parameterizedType = (ParameterizedType) e.e(ParameterizedType.class, type);
            if (fromParameterizedType.getOwnerType() != null && parameterizedType.getOwnerType() != null) {
                e.g(this.f7937b, fromParameterizedType.getOwnerType(), parameterizedType.getOwnerType());
            }
            l.m(fromParameterizedType.getRawType().equals(parameterizedType.getRawType()), "Inconsistent raw type: %s vs. %s", fromParameterizedType, this.f7938c);
            Type[] actualTypeArguments = fromParameterizedType.getActualTypeArguments();
            Type[] actualTypeArguments2 = parameterizedType.getActualTypeArguments();
            l.m(actualTypeArguments.length == actualTypeArguments2.length, "%s not compatible with %s", fromParameterizedType, parameterizedType);
            for (int i11 = 0; i11 < actualTypeArguments.length; i11++) {
                e.g(this.f7937b, actualTypeArguments[i11], actualTypeArguments2[i11]);
            }
        }

        @Override // com.google.common.reflect.g
        void e(TypeVariable<?> typeVariable) {
            this.f7937b.put(new d(typeVariable), this.f7938c);
        }

        @Override // com.google.common.reflect.g
        void f(WildcardType fromWildcardType) {
            Type type = this.f7938c;
            if (type instanceof WildcardType) {
                WildcardType wildcardType = (WildcardType) type;
                Type[] upperBounds = fromWildcardType.getUpperBounds();
                Type[] upperBounds2 = wildcardType.getUpperBounds();
                Type[] lowerBounds = fromWildcardType.getLowerBounds();
                Type[] lowerBounds2 = wildcardType.getLowerBounds();
                l.m(upperBounds.length == upperBounds2.length && lowerBounds.length == lowerBounds2.length, "Incompatible type: %s vs. %s", fromWildcardType, this.f7938c);
                for (int i11 = 0; i11 < upperBounds.length; i11++) {
                    e.g(this.f7937b, upperBounds[i11], upperBounds2[i11]);
                }
                for (int i12 = 0; i12 < lowerBounds.length; i12++) {
                    e.g(this.f7937b, lowerBounds[i12], lowerBounds2[i12]);
                }
            }
        }
    }

    /* JADX INFO: compiled from: TypeResolver.java */
    private static final class b extends g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<d, Type> f7939b = Maps.p();

        private b() {
        }

        static ImmutableMap<d, Type> g(Type contextType) {
            l.r(contextType);
            b bVar = new b();
            bVar.a(contextType);
            return ImmutableMap.copyOf((Map) bVar.f7939b);
        }

        private void h(d var, Type arg) {
            if (this.f7939b.containsKey(var)) {
                return;
            }
            Type type = arg;
            while (type != null) {
                if (var.a(type)) {
                    while (arg != null) {
                        arg = this.f7939b.remove(d.c(arg));
                    }
                    return;
                }
                type = this.f7939b.get(d.c(type));
            }
            this.f7939b.put(var, arg);
        }

        @Override // com.google.common.reflect.g
        void b(Class<?> clazz) {
            a(clazz.getGenericSuperclass());
            a(clazz.getGenericInterfaces());
        }

        @Override // com.google.common.reflect.g
        void d(ParameterizedType parameterizedType) {
            Class cls = (Class) parameterizedType.getRawType();
            TypeVariable[] typeParameters = cls.getTypeParameters();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            l.w(typeParameters.length == actualTypeArguments.length);
            for (int i11 = 0; i11 < typeParameters.length; i11++) {
                h(new d(typeParameters[i11]), actualTypeArguments[i11]);
            }
            a(cls);
            a(parameterizedType.getOwnerType());
        }

        @Override // com.google.common.reflect.g
        void e(TypeVariable<?> t11) {
            a(t11.getBounds());
        }

        @Override // com.google.common.reflect.g
        void f(WildcardType t11) {
            a(t11.getUpperBounds());
        }
    }

    /* JADX INFO: compiled from: TypeResolver.java */
    static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TypeVariable<?> f7943a;

        d(TypeVariable<?> var) {
            this.f7943a = (TypeVariable) l.r(var);
        }

        private boolean b(TypeVariable<?> that) {
            return this.f7943a.getGenericDeclaration().equals(that.getGenericDeclaration()) && this.f7943a.getName().equals(that.getName());
        }

        static d c(Type t11) {
            if (t11 instanceof TypeVariable) {
                return new d((TypeVariable) t11);
            }
            return null;
        }

        boolean a(Type type) {
            if (type instanceof TypeVariable) {
                return b((TypeVariable) type);
            }
            return false;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return b(((d) obj).f7943a);
            }
            return false;
        }

        public int hashCode() {
            return i.b(this.f7943a.getGenericDeclaration(), this.f7943a.getName());
        }

        public String toString() {
            return this.f7943a.toString();
        }
    }

    /* JADX INFO: renamed from: com.google.common.reflect.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TypeResolver.java */
    private static class C0161e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final C0161e f7944b = new C0161e();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f7945a;

        /* JADX INFO: renamed from: com.google.common.reflect.e$e$a */
        /* JADX INFO: compiled from: TypeResolver.java */
        class a extends C0161e {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ TypeVariable f7946c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(final C0161e this$0, AtomicInteger id2, final TypeVariable val$typeParam) {
                super(id2, null);
                this.f7946c = val$typeParam;
            }

            @Override // com.google.common.reflect.e.C0161e
            TypeVariable<?> b(Type[] upperBounds) {
                LinkedHashSet linkedHashSet = new LinkedHashSet(Arrays.asList(upperBounds));
                linkedHashSet.addAll(Arrays.asList(this.f7946c.getBounds()));
                if (linkedHashSet.size() > 1) {
                    linkedHashSet.remove(Object.class);
                }
                return super.b((Type[]) linkedHashSet.toArray(new Type[0]));
            }
        }

        /* synthetic */ C0161e(AtomicInteger atomicInteger, a aVar) {
            this(atomicInteger);
        }

        private Type c(Type type) {
            if (type == null) {
                return null;
            }
            return a(type);
        }

        private C0161e d(TypeVariable<?> typeParam) {
            return new a(this, this.f7945a, typeParam);
        }

        private C0161e e() {
            return new C0161e(this.f7945a);
        }

        final Type a(Type type) {
            l.r(type);
            if ((type instanceof Class) || (type instanceof TypeVariable)) {
                return type;
            }
            if (type instanceof GenericArrayType) {
                return Types.j(e().a(((GenericArrayType) type).getGenericComponentType()));
            }
            if (!(type instanceof ParameterizedType)) {
                if (!(type instanceof WildcardType)) {
                    throw new AssertionError("must have been one of the known types");
                }
                WildcardType wildcardType = (WildcardType) type;
                return wildcardType.getLowerBounds().length == 0 ? b(wildcardType.getUpperBounds()) : type;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Class cls = (Class) parameterizedType.getRawType();
            TypeVariable<?>[] typeParameters = cls.getTypeParameters();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            for (int i11 = 0; i11 < actualTypeArguments.length; i11++) {
                actualTypeArguments[i11] = d(typeParameters[i11]).a(actualTypeArguments[i11]);
            }
            return Types.m(e().c(parameterizedType.getOwnerType()), cls, actualTypeArguments);
        }

        TypeVariable<?> b(Type[] upperBounds) {
            return Types.k(C0161e.class, "capture#" + this.f7945a.incrementAndGet() + "-of ? extends " + com.google.common.base.f.f('&').e(upperBounds), upperBounds);
        }

        private C0161e() {
            this(new AtomicInteger());
        }

        private C0161e(AtomicInteger id2) {
            this.f7945a = id2;
        }
    }

    /* synthetic */ e(c cVar, a aVar) {
        this(cVar);
    }

    static e d(Type contextType) {
        return new e().o(b.g(contextType));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> T e(Class<T> type, Object arg) {
        try {
            return type.cast(arg);
        } catch (ClassCastException unused) {
            throw new IllegalArgumentException(arg + " is not a " + type.getSimpleName());
        }
    }

    static e f(Type contextType) {
        return new e().o(b.g(C0161e.f7944b.a(contextType)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void g(Map<d, Type> mappings, Type from, Type to2) {
        if (from.equals(to2)) {
            return;
        }
        new a(mappings, to2).a(from);
    }

    private Type h(GenericArrayType type) {
        return Types.j(j(type.getGenericComponentType()));
    }

    private ParameterizedType i(ParameterizedType type) {
        Type ownerType = type.getOwnerType();
        return Types.m(ownerType == null ? null : j(ownerType), (Class) j(type.getRawType()), k(type.getActualTypeArguments()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Type[] k(Type[] types) {
        Type[] typeArr = new Type[types.length];
        for (int i11 = 0; i11 < types.length; i11++) {
            typeArr[i11] = j(types[i11]);
        }
        return typeArr;
    }

    private WildcardType m(WildcardType type) {
        return new Types.WildcardTypeImpl(k(type.getLowerBounds()), k(type.getUpperBounds()));
    }

    public Type j(Type type) {
        l.r(type);
        return type instanceof TypeVariable ? this.f7936a.a((TypeVariable) type) : type instanceof ParameterizedType ? i((ParameterizedType) type) : type instanceof GenericArrayType ? h((GenericArrayType) type) : type instanceof WildcardType ? m((WildcardType) type) : type;
    }

    Type[] l(Type[] types) {
        for (int i11 = 0; i11 < types.length; i11++) {
            types[i11] = j(types[i11]);
        }
        return types;
    }

    public e n(Type formal, Type actual) {
        HashMap mapP = Maps.p();
        g(mapP, (Type) l.r(formal), (Type) l.r(actual));
        return o(mapP);
    }

    e o(Map<d, ? extends Type> mappings) {
        return new e(this.f7936a.c(mappings));
    }

    /* JADX INFO: compiled from: TypeResolver.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ImmutableMap<d, Type> f7940a;

        /* JADX INFO: compiled from: TypeResolver.java */
        class a extends c {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ TypeVariable f7941b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ c f7942c;

            a(final c this$0, final TypeVariable val$var, final c val$unguarded) {
                this.f7941b = val$var;
                this.f7942c = val$unguarded;
            }

            @Override // com.google.common.reflect.e.c
            public Type b(TypeVariable<?> intermediateVar, c forDependent) {
                return intermediateVar.getGenericDeclaration().equals(this.f7941b.getGenericDeclaration()) ? intermediateVar : this.f7942c.b(intermediateVar, forDependent);
            }
        }

        c() {
            this.f7940a = ImmutableMap.of();
        }

        final Type a(TypeVariable<?> var) {
            return b(var, new a(this, var, this));
        }

        Type b(TypeVariable<?> var, c forDependants) {
            Type type = this.f7940a.get(new d(var));
            a aVar = null;
            if (type != null) {
                return new e(forDependants, aVar).j(type);
            }
            Type[] bounds = var.getBounds();
            if (bounds.length == 0) {
                return var;
            }
            Type[] typeArrK = new e(forDependants, aVar).k(bounds);
            return (Types.b.f7925a && Arrays.equals(bounds, typeArrK)) ? var : Types.k(var.getGenericDeclaration(), var.getName(), typeArrK);
        }

        final c c(Map<d, ? extends Type> mappings) {
            ImmutableMap.b bVarBuilder = ImmutableMap.builder();
            bVarBuilder.j(this.f7940a);
            for (Map.Entry<d, ? extends Type> entry : mappings.entrySet()) {
                d key = entry.getKey();
                Type value = entry.getValue();
                l.k(!key.a(value), "Type variable %s bound to itself", key);
                bVarBuilder.g(key, value);
            }
            return new c(bVarBuilder.d());
        }

        private c(ImmutableMap<d, Type> map) {
            this.f7940a = map;
        }
    }

    public e() {
        this.f7936a = new c();
    }

    private e(c typeTable) {
        this.f7936a = typeTable;
    }
}
