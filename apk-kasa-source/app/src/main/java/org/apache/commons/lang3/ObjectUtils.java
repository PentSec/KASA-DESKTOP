package org.apache.commons.lang3;

import java.io.Serializable;

/* JADX INFO: loaded from: classes8.dex */
public class ObjectUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Null f84711a = new Null();

    public static class Null implements Serializable {
        private static final long serialVersionUID = 7092611880189329093L;

        Null() {
        }

        private Object readResolve() {
            return ObjectUtils.f84711a;
        }
    }

    public static <T> T a(T t11, T t12) {
        return t11 != null ? t11 : t12;
    }

    @Deprecated
    public static boolean b(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return obj.equals(obj2);
    }

    public static String c(Object obj) {
        if (obj == null) {
            return null;
        }
        String name = obj.getClass().getName();
        String hexString = Integer.toHexString(System.identityHashCode(obj));
        StringBuilder sb2 = new StringBuilder(name.length() + 1 + hexString.length());
        sb2.append(name);
        sb2.append('@');
        sb2.append(hexString);
        return sb2.toString();
    }

    public static void d(StringBuffer stringBuffer, Object obj) {
        f.h(obj, "Cannot get the toString of a null object", new Object[0]);
        String name = obj.getClass().getName();
        String hexString = Integer.toHexString(System.identityHashCode(obj));
        stringBuffer.ensureCapacity(stringBuffer.length() + name.length() + 1 + hexString.length());
        stringBuffer.append(name);
        stringBuffer.append('@');
        stringBuffer.append(hexString);
    }

    public static boolean e(Object obj, Object obj2) {
        return !b(obj, obj2);
    }
}
