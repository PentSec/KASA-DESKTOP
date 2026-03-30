package org.apache.commons.lang3.builder;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import org.apache.commons.lang3.f;

/* JADX INFO: compiled from: ReflectionToStringBuilder.java */
/* JADX INFO: loaded from: classes8.dex */
public class b extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f84733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f84734f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f84735g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected String[] f84736h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Class<?> f84737i;

    public <T> b(T t11, ToStringStyle toStringStyle, StringBuffer stringBuffer, Class<? super T> cls, boolean z11, boolean z12) {
        super(h(t11), toStringStyle, stringBuffer);
        this.f84733e = false;
        this.f84734f = false;
        this.f84737i = null;
        p(cls);
        o(z11);
        n(z12);
    }

    private static Object h(Object obj) {
        f.b(obj != null, "The Object passed in should not be null.", new Object[0]);
        return obj;
    }

    public static String q(Object obj, ToStringStyle toStringStyle) {
        return r(obj, toStringStyle, false, false, null);
    }

    public static <T> String r(T t11, ToStringStyle toStringStyle, boolean z11, boolean z12, Class<? super T> cls) {
        return new b(t11, toStringStyle, null, cls, z11, z12).toString();
    }

    protected boolean f(Field field) {
        if (field.getName().indexOf(36) != -1) {
            return false;
        }
        if (Modifier.isTransient(field.getModifiers()) && !l()) {
            return false;
        }
        if (Modifier.isStatic(field.getModifiers()) && !k()) {
            return false;
        }
        String[] strArr = this.f84736h;
        if (strArr == null || Arrays.binarySearch(strArr, field.getName()) < 0) {
            return !field.isAnnotationPresent(d.class);
        }
        return false;
    }

    protected void g(Class<?> cls) {
        if (cls.isArray()) {
            m(c());
            return;
        }
        Field[] declaredFields = cls.getDeclaredFields();
        AccessibleObject.setAccessible(declaredFields, true);
        for (Field field : declaredFields) {
            String name = field.getName();
            if (f(field)) {
                try {
                    Object objJ = j(field);
                    if (!this.f84735g || objJ != null) {
                        a(name, objJ, !field.isAnnotationPresent(e.class));
                    }
                } catch (IllegalAccessException e11) {
                    throw new InternalError("Unexpected IllegalAccessException: " + e11.getMessage());
                }
            }
        }
    }

    public Class<?> i() {
        return this.f84737i;
    }

    protected Object j(Field field) throws IllegalAccessException {
        return field.get(c());
    }

    public boolean k() {
        return this.f84733e;
    }

    public boolean l() {
        return this.f84734f;
    }

    public b m(Object obj) {
        e().reflectionAppendArrayDetail(d(), null, obj);
        return this;
    }

    public void n(boolean z11) {
        this.f84733e = z11;
    }

    public void o(boolean z11) {
        this.f84734f = z11;
    }

    public void p(Class<?> cls) {
        Object objC;
        if (cls != null && (objC = c()) != null && !cls.isInstance(objC)) {
            throw new IllegalArgumentException("Specified class is not a superclass of the object");
        }
        this.f84737i = cls;
    }

    @Override // org.apache.commons.lang3.builder.c
    public String toString() {
        if (c() == null) {
            return e().getNullText();
        }
        Class<?> superclass = c().getClass();
        g(superclass);
        while (superclass.getSuperclass() != null && superclass != i()) {
            superclass = superclass.getSuperclass();
            g(superclass);
        }
        return super.toString();
    }
}
