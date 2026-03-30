package com.google.common.reflect;

import com.google.common.base.l;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Arrays;

/* JADX INFO: compiled from: Invokable.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a<T, R> implements AnnotatedElement, Member {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f7931c = b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AccessibleObject f7932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Member f7933b;

    /* JADX INFO: renamed from: com.google.common.reflect.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Invokable.java */
    static class C0160a<T> extends a<T, T> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Constructor<?> f7934d;

        C0160a(Constructor<?> constructor) {
            super(constructor);
            this.f7934d = constructor;
        }

        private boolean d() {
            Class<?> declaringClass = this.f7934d.getDeclaringClass();
            if (declaringClass.getEnclosingConstructor() != null) {
                return true;
            }
            return declaringClass.getEnclosingMethod() != null ? !Modifier.isStatic(r1.getModifiers()) : (declaringClass.getEnclosingClass() == null || Modifier.isStatic(declaringClass.getModifiers())) ? false : true;
        }

        Type[] c() {
            Type[] genericParameterTypes = this.f7934d.getGenericParameterTypes();
            if (genericParameterTypes.length <= 0 || !d()) {
                return genericParameterTypes;
            }
            Class<?>[] parameterTypes = this.f7934d.getParameterTypes();
            return (genericParameterTypes.length == parameterTypes.length && parameterTypes[0] == getDeclaringClass().getEnclosingClass()) ? (Type[]) Arrays.copyOfRange(genericParameterTypes, 1, genericParameterTypes.length) : genericParameterTypes;
        }
    }

    /* JADX INFO: compiled from: Invokable.java */
    static class b<T> extends a<T, Object> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Method f7935d;

        b(Method method) {
            super(method);
            this.f7935d = method;
        }
    }

    <M extends AccessibleObject & Member> a(M member) {
        l.r(member);
        this.f7932a = member;
        this.f7933b = member;
    }

    private static boolean b() {
        try {
            Class.forName("java.lang.reflect.AnnotatedType");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public TypeToken<T> a() {
        return TypeToken.of((Class) getDeclaringClass());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return a().equals(aVar.a()) && this.f7933b.equals(aVar.f7933b);
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final <A extends Annotation> A getAnnotation(Class<A> cls) {
        return (A) this.f7932a.getAnnotation(cls);
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final Annotation[] getAnnotations() {
        return this.f7932a.getAnnotations();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final Annotation[] getDeclaredAnnotations() {
        return this.f7932a.getDeclaredAnnotations();
    }

    @Override // java.lang.reflect.Member
    public final Class<? super T> getDeclaringClass() {
        return (Class<? super T>) this.f7933b.getDeclaringClass();
    }

    @Override // java.lang.reflect.Member
    public final int getModifiers() {
        return this.f7933b.getModifiers();
    }

    @Override // java.lang.reflect.Member
    public final String getName() {
        return this.f7933b.getName();
    }

    public int hashCode() {
        return this.f7933b.hashCode();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final boolean isAnnotationPresent(Class<? extends Annotation> annotationClass) {
        return this.f7932a.isAnnotationPresent(annotationClass);
    }

    @Override // java.lang.reflect.Member
    public final boolean isSynthetic() {
        return this.f7933b.isSynthetic();
    }

    public String toString() {
        return this.f7933b.toString();
    }
}
