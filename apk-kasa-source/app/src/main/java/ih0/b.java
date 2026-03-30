package ih0;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import org.apache.commons.lang3.ClassUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.f;

/* JADX INFO: compiled from: TypeUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final WildcardType f78288a = J().b(Object.class).a();

    /* JADX INFO: compiled from: TypeUtils.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Type[] f78289a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Type[] f78290b;

        /* synthetic */ a(ih0.a aVar) {
            this();
        }

        public WildcardType a() {
            return new C0530b(this.f78289a, this.f78290b, null);
        }

        public a b(Type... typeArr) {
            this.f78289a = typeArr;
            return this;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: ih0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TypeUtils.java */
    private static final class C0530b implements WildcardType {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Type[] f78291c = new Type[0];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Type[] f78292a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Type[] f78293b;

        /* synthetic */ C0530b(Type[] typeArr, Type[] typeArr2, ih0.a aVar) {
            this(typeArr, typeArr2);
        }

        public boolean equals(Object obj) {
            return obj == this || ((obj instanceof WildcardType) && b.i(this, (WildcardType) obj));
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            return (Type[]) this.f78293b.clone();
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return (Type[]) this.f78292a.clone();
        }

        public int hashCode() {
            return ((Arrays.hashCode(this.f78292a) | 18688) << 8) | Arrays.hashCode(this.f78293b);
        }

        public String toString() {
            return b.G(this);
        }

        private C0530b(Type[] typeArr, Type[] typeArr2) {
            Type[] typeArr3 = f78291c;
            this.f78292a = (Type[]) ObjectUtils.a(typeArr, typeArr3);
            this.f78293b = (Type[]) ObjectUtils.a(typeArr2, typeArr3);
        }
    }

    private static boolean A(Type type, TypeVariable<?> typeVariable, Map<TypeVariable<?>, Type> map) {
        if (type == null) {
            return true;
        }
        if (typeVariable == null) {
            return false;
        }
        if (typeVariable.equals(type)) {
            return true;
        }
        if (type instanceof TypeVariable) {
            for (Type type2 : n((TypeVariable) type)) {
                if (A(type2, typeVariable, map)) {
                    return true;
                }
            }
        }
        if ((type instanceof Class) || (type instanceof ParameterizedType) || (type instanceof GenericArrayType) || (type instanceof WildcardType)) {
            return false;
        }
        throw new IllegalStateException("found an unhandled type: " + type);
    }

    private static boolean B(Type type, WildcardType wildcardType, Map<TypeVariable<?>, Type> map) {
        if (type == null) {
            return true;
        }
        if (wildcardType == null) {
            return false;
        }
        if (wildcardType.equals(type)) {
            return true;
        }
        Type[] typeArrP = p(wildcardType);
        Type[] typeArrO = o(wildcardType);
        if (!(type instanceof WildcardType)) {
            for (Type type2 : typeArrP) {
                if (!z(type, E(type2, map), map)) {
                    return false;
                }
            }
            for (Type type3 : typeArrO) {
                if (!z(E(type3, map), type, map)) {
                    return false;
                }
            }
            return true;
        }
        WildcardType wildcardType2 = (WildcardType) type;
        Type[] typeArrP2 = p(wildcardType2);
        Type[] typeArrO2 = o(wildcardType2);
        for (Type type4 : typeArrP) {
            Type typeE = E(type4, map);
            for (Type type5 : typeArrP2) {
                if (!z(type5, typeE, map)) {
                    return false;
                }
            }
        }
        for (Type type6 : typeArrO) {
            Type typeE2 = E(type6, map);
            for (Type type7 : typeArrO2) {
                if (!z(typeE2, type7, map)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static Type[] C(Type[] typeArr) {
        boolean z11;
        f.h(typeArr, "null value specified for bounds array", new Object[0]);
        if (typeArr.length < 2) {
            return typeArr;
        }
        HashSet hashSet = new HashSet(typeArr.length);
        for (Type type : typeArr) {
            int length = typeArr.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    z11 = false;
                    break;
                }
                Type type2 = typeArr[i11];
                if (type != type2 && z(type2, type, null)) {
                    z11 = true;
                    break;
                }
                i11++;
            }
            if (!z11) {
                hashSet.add(type);
            }
        }
        return (Type[]) hashSet.toArray(new Type[hashSet.size()]);
    }

    private static String D(ParameterizedType parameterizedType) {
        StringBuilder sb2 = new StringBuilder();
        Type ownerType = parameterizedType.getOwnerType();
        Class cls = (Class) parameterizedType.getRawType();
        if (ownerType == null) {
            sb2.append(cls.getName());
        } else {
            if (ownerType instanceof Class) {
                sb2.append(((Class) ownerType).getName());
            } else {
                sb2.append(ownerType.toString());
            }
            sb2.append('.');
            sb2.append(cls.getSimpleName());
        }
        int[] iArrK = k(parameterizedType);
        if (iArrK.length > 0) {
            c(sb2, iArrK, parameterizedType.getActualTypeArguments());
        } else {
            sb2.append('<');
            b(sb2, ", ", parameterizedType.getActualTypeArguments()).append('>');
        }
        return sb2.toString();
    }

    private static Type E(Type type, Map<TypeVariable<?>, Type> map) {
        if (!(type instanceof TypeVariable) || map == null) {
            return type;
        }
        Type type2 = map.get(type);
        if (type2 != null) {
            return type2;
        }
        throw new IllegalArgumentException("missing assignment type for type variable " + type);
    }

    private static <T> String F(T t11) {
        return t11 instanceof Type ? G((Type) t11) : t11.toString();
    }

    public static String G(Type type) {
        f.g(type);
        if (type instanceof Class) {
            return d((Class) type);
        }
        if (type instanceof ParameterizedType) {
            return D((ParameterizedType) type);
        }
        if (type instanceof WildcardType) {
            return K((WildcardType) type);
        }
        if (type instanceof TypeVariable) {
            return H((TypeVariable) type);
        }
        if (type instanceof GenericArrayType) {
            return l((GenericArrayType) type);
        }
        throw new IllegalArgumentException(ObjectUtils.c(type));
    }

    private static String H(TypeVariable<?> typeVariable) {
        StringBuilder sb2 = new StringBuilder(typeVariable.getName());
        Type[] bounds = typeVariable.getBounds();
        if (bounds.length > 0 && (bounds.length != 1 || !Object.class.equals(bounds[0]))) {
            sb2.append(" extends ");
            b(sb2, " & ", typeVariable.getBounds());
        }
        return sb2.toString();
    }

    private static Type I(TypeVariable<?> typeVariable, Map<TypeVariable<?>, Type> map) {
        Type type;
        while (true) {
            type = map.get(typeVariable);
            if (!(type instanceof TypeVariable) || type.equals(typeVariable)) {
                break;
            }
            typeVariable = (TypeVariable) type;
        }
        return type;
    }

    public static a J() {
        return new a(null);
    }

    private static String K(WildcardType wildcardType) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('?');
        Type[] lowerBounds = wildcardType.getLowerBounds();
        Type[] upperBounds = wildcardType.getUpperBounds();
        if (lowerBounds.length > 1 || (lowerBounds.length == 1 && lowerBounds[0] != null)) {
            sb2.append(" super ");
            b(sb2, " & ", lowerBounds);
        } else if (upperBounds.length > 1 || (upperBounds.length == 1 && !Object.class.equals(upperBounds[0]))) {
            sb2.append(" extends ");
            b(sb2, " & ", upperBounds);
        }
        return sb2.toString();
    }

    private static <T> StringBuilder b(StringBuilder sb2, String str, T... tArr) {
        f.e(f.c(tArr));
        if (tArr.length > 0) {
            sb2.append(F(tArr[0]));
            for (int i11 = 1; i11 < tArr.length; i11++) {
                sb2.append(str);
                sb2.append(F(tArr[i11]));
            }
        }
        return sb2;
    }

    private static void c(StringBuilder sb2, int[] iArr, Type[] typeArr) {
        for (int i11 = 0; i11 < iArr.length; i11++) {
            sb2.append('<');
            b(sb2, ", ", typeArr[i11].toString()).append('>');
        }
        Type[] typeArr2 = (Type[]) org.apache.commons.lang3.a.n(typeArr, iArr);
        if (typeArr2.length > 0) {
            sb2.append('<');
            b(sb2, ", ", typeArr2).append('>');
        }
    }

    private static String d(Class<?> cls) {
        if (cls.isArray()) {
            return G(cls.getComponentType()) + "[]";
        }
        StringBuilder sb2 = new StringBuilder();
        if (cls.getEnclosingClass() != null) {
            sb2.append(d(cls.getEnclosingClass()));
            sb2.append('.');
            sb2.append(cls.getSimpleName());
        } else {
            sb2.append(cls.getName());
        }
        if (cls.getTypeParameters().length > 0) {
            sb2.append('<');
            b(sb2, ", ", cls.getTypeParameters());
            sb2.append('>');
        }
        return sb2.toString();
    }

    private static boolean e(TypeVariable<?> typeVariable, ParameterizedType parameterizedType) {
        return org.apache.commons.lang3.a.e(typeVariable.getBounds(), parameterizedType);
    }

    private static boolean f(GenericArrayType genericArrayType, Type type) {
        return (type instanceof GenericArrayType) && h(genericArrayType.getGenericComponentType(), ((GenericArrayType) type).getGenericComponentType());
    }

    private static boolean g(ParameterizedType parameterizedType, Type type) {
        if (!(type instanceof ParameterizedType)) {
            return false;
        }
        ParameterizedType parameterizedType2 = (ParameterizedType) type;
        if (h(parameterizedType.getRawType(), parameterizedType2.getRawType()) && h(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType())) {
            return j(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        return false;
    }

    public static boolean h(Type type, Type type2) {
        if (Objects.equals(type, type2)) {
            return true;
        }
        if (type instanceof ParameterizedType) {
            return g((ParameterizedType) type, type2);
        }
        if (type instanceof GenericArrayType) {
            return f((GenericArrayType) type, type2);
        }
        if (type instanceof WildcardType) {
            return i((WildcardType) type, type2);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean i(WildcardType wildcardType, Type type) {
        if (!(type instanceof WildcardType)) {
            return false;
        }
        WildcardType wildcardType2 = (WildcardType) type;
        return j(o(wildcardType), o(wildcardType2)) && j(p(wildcardType), p(wildcardType2));
    }

    private static boolean j(Type[] typeArr, Type[] typeArr2) {
        if (typeArr.length != typeArr2.length) {
            return false;
        }
        for (int i11 = 0; i11 < typeArr.length; i11++) {
            if (!h(typeArr[i11], typeArr2[i11])) {
                return false;
            }
        }
        return true;
    }

    private static int[] k(ParameterizedType parameterizedType) {
        Type[] typeArr = (Type[]) Arrays.copyOf(parameterizedType.getActualTypeArguments(), parameterizedType.getActualTypeArguments().length);
        int[] iArrA = new int[0];
        for (int i11 = 0; i11 < typeArr.length; i11++) {
            Type type = typeArr[i11];
            if ((type instanceof TypeVariable) && e((TypeVariable) type, parameterizedType)) {
                iArrA = org.apache.commons.lang3.a.a(iArrA, i11);
            }
        }
        return iArrA;
    }

    private static String l(GenericArrayType genericArrayType) {
        return String.format("%s[]", G(genericArrayType.getGenericComponentType()));
    }

    private static Type m(Class<?> cls, Class<?> cls2) {
        Class<?> clsQ;
        if (cls2.isInterface()) {
            Type type = null;
            for (Type type2 : cls.getGenericInterfaces()) {
                if (type2 instanceof ParameterizedType) {
                    clsQ = q((ParameterizedType) type2);
                } else {
                    if (!(type2 instanceof Class)) {
                        throw new IllegalStateException("Unexpected generic interface type found: " + type2);
                    }
                    clsQ = (Class) type2;
                }
                if (v(clsQ, cls2) && y(type, clsQ)) {
                    type = type2;
                }
            }
            if (type != null) {
                return type;
            }
        }
        return cls.getGenericSuperclass();
    }

    public static Type[] n(TypeVariable<?> typeVariable) {
        f.h(typeVariable, "typeVariable is null", new Object[0]);
        Type[] bounds = typeVariable.getBounds();
        return bounds.length == 0 ? new Type[]{Object.class} : C(bounds);
    }

    public static Type[] o(WildcardType wildcardType) {
        f.h(wildcardType, "wildcardType is null", new Object[0]);
        Type[] lowerBounds = wildcardType.getLowerBounds();
        return lowerBounds.length == 0 ? new Type[]{null} : lowerBounds;
    }

    public static Type[] p(WildcardType wildcardType) {
        f.h(wildcardType, "wildcardType is null", new Object[0]);
        Type[] upperBounds = wildcardType.getUpperBounds();
        return upperBounds.length == 0 ? new Type[]{Object.class} : C(upperBounds);
    }

    private static Class<?> q(ParameterizedType parameterizedType) {
        Type rawType = parameterizedType.getRawType();
        if (rawType instanceof Class) {
            return (Class) rawType;
        }
        throw new IllegalStateException("Wait... What!? Type of rawType: " + rawType);
    }

    private static Map<TypeVariable<?>, Type> r(Class<?> cls, Class<?> cls2, Map<TypeVariable<?>, Type> map) {
        if (!v(cls, cls2)) {
            return null;
        }
        if (cls.isPrimitive()) {
            if (cls2.isPrimitive()) {
                return new HashMap();
            }
            cls = ClassUtils.f(cls);
        }
        HashMap map2 = map == null ? new HashMap() : new HashMap(map);
        return cls2.equals(cls) ? map2 : u(m(cls, cls2), cls2, map2);
    }

    private static Map<TypeVariable<?>, Type> s(ParameterizedType parameterizedType, Class<?> cls, Map<TypeVariable<?>, Type> map) {
        Map<TypeVariable<?>, Type> map2;
        Class<?> clsQ = q(parameterizedType);
        if (!v(clsQ, cls)) {
            return null;
        }
        Type ownerType = parameterizedType.getOwnerType();
        if (ownerType instanceof ParameterizedType) {
            ParameterizedType parameterizedType2 = (ParameterizedType) ownerType;
            map2 = s(parameterizedType2, q(parameterizedType2), map);
        } else {
            map2 = map == null ? new HashMap<>() : new HashMap(map);
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        TypeVariable<Class<?>>[] typeParameters = clsQ.getTypeParameters();
        for (int i11 = 0; i11 < typeParameters.length; i11++) {
            Type type = actualTypeArguments[i11];
            TypeVariable<Class<?>> typeVariable = typeParameters[i11];
            if (map2.containsKey(type)) {
                type = map2.get(type);
            }
            map2.put(typeVariable, type);
        }
        return cls.equals(clsQ) ? map2 : u(m(clsQ, cls), cls, map2);
    }

    public static Map<TypeVariable<?>, Type> t(Type type, Class<?> cls) {
        return u(type, cls, null);
    }

    private static Map<TypeVariable<?>, Type> u(Type type, Class<?> cls, Map<TypeVariable<?>, Type> map) {
        if (type instanceof Class) {
            return r((Class) type, cls, map);
        }
        if (type instanceof ParameterizedType) {
            return s((ParameterizedType) type, cls, map);
        }
        if (type instanceof GenericArrayType) {
            Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
            if (cls.isArray()) {
                cls = cls.getComponentType();
            }
            return u(genericComponentType, cls, map);
        }
        int i11 = 0;
        if (type instanceof WildcardType) {
            Type[] typeArrP = p((WildcardType) type);
            int length = typeArrP.length;
            while (i11 < length) {
                Type type2 = typeArrP[i11];
                if (v(type2, cls)) {
                    return u(type2, cls, map);
                }
                i11++;
            }
            return null;
        }
        if (!(type instanceof TypeVariable)) {
            throw new IllegalStateException("found an unhandled type: " + type);
        }
        Type[] typeArrN = n((TypeVariable) type);
        int length2 = typeArrN.length;
        while (i11 < length2) {
            Type type3 = typeArrN[i11];
            if (v(type3, cls)) {
                return u(type3, cls, map);
            }
            i11++;
        }
        return null;
    }

    private static boolean v(Type type, Class<?> cls) {
        if (type == null) {
            return cls == null || !cls.isPrimitive();
        }
        if (cls == null) {
            return false;
        }
        if (cls.equals(type)) {
            return true;
        }
        if (type instanceof Class) {
            return ClassUtils.c((Class) type, cls);
        }
        if (type instanceof ParameterizedType) {
            return v(q((ParameterizedType) type), cls);
        }
        if (type instanceof TypeVariable) {
            for (Type type2 : ((TypeVariable) type).getBounds()) {
                if (v(type2, cls)) {
                    return true;
                }
            }
            return false;
        }
        if (type instanceof GenericArrayType) {
            if (cls.equals(Object.class)) {
                return true;
            }
            return cls.isArray() && v(((GenericArrayType) type).getGenericComponentType(), cls.getComponentType());
        }
        if (type instanceof WildcardType) {
            return false;
        }
        throw new IllegalStateException("found an unhandled type: " + type);
    }

    private static boolean w(Type type, GenericArrayType genericArrayType, Map<TypeVariable<?>, Type> map) {
        if (type == null) {
            return true;
        }
        if (genericArrayType == null) {
            return false;
        }
        if (genericArrayType.equals(type)) {
            return true;
        }
        Type genericComponentType = genericArrayType.getGenericComponentType();
        if (type instanceof Class) {
            Class cls = (Class) type;
            return cls.isArray() && z(cls.getComponentType(), genericComponentType, map);
        }
        if (type instanceof GenericArrayType) {
            return z(((GenericArrayType) type).getGenericComponentType(), genericComponentType, map);
        }
        if (type instanceof WildcardType) {
            for (Type type2 : p((WildcardType) type)) {
                if (y(type2, genericArrayType)) {
                    return true;
                }
            }
            return false;
        }
        if (!(type instanceof TypeVariable)) {
            if (type instanceof ParameterizedType) {
                return false;
            }
            throw new IllegalStateException("found an unhandled type: " + type);
        }
        for (Type type3 : n((TypeVariable) type)) {
            if (y(type3, genericArrayType)) {
                return true;
            }
        }
        return false;
    }

    private static boolean x(Type type, ParameterizedType parameterizedType, Map<TypeVariable<?>, Type> map) {
        if (type == null) {
            return true;
        }
        if (parameterizedType == null) {
            return false;
        }
        if (parameterizedType.equals(type)) {
            return true;
        }
        Class<?> clsQ = q(parameterizedType);
        Map<TypeVariable<?>, Type> mapU = u(type, clsQ, null);
        if (mapU == null) {
            return false;
        }
        if (mapU.isEmpty()) {
            return true;
        }
        Map<TypeVariable<?>, Type> mapS = s(parameterizedType, clsQ, map);
        for (TypeVariable<?> typeVariable : mapS.keySet()) {
            Type typeI = I(typeVariable, mapS);
            Type typeI2 = I(typeVariable, mapU);
            if (typeI != null || !(typeI2 instanceof Class)) {
                if (typeI2 != null && !typeI.equals(typeI2) && (!(typeI instanceof WildcardType) || !z(typeI2, typeI, map))) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean y(Type type, Type type2) {
        return z(type, type2, null);
    }

    private static boolean z(Type type, Type type2, Map<TypeVariable<?>, Type> map) {
        if (type2 == null || (type2 instanceof Class)) {
            return v(type, (Class) type2);
        }
        if (type2 instanceof ParameterizedType) {
            return x(type, (ParameterizedType) type2, map);
        }
        if (type2 instanceof GenericArrayType) {
            return w(type, (GenericArrayType) type2, map);
        }
        if (type2 instanceof WildcardType) {
            return B(type, (WildcardType) type2, map);
        }
        if (type2 instanceof TypeVariable) {
            return A(type, (TypeVariable) type2, map);
        }
        throw new IllegalStateException("found an unhandled type: " + type2);
    }
}
