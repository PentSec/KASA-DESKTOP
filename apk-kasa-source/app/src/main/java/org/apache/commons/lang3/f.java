package org.apache.commons.lang3;

/* JADX INFO: compiled from: Validate.java */
/* JADX INFO: loaded from: classes8.dex */
public class f {
    public static void a(boolean z11) {
        if (!z11) {
            throw new IllegalArgumentException("The validated expression is false");
        }
    }

    public static void b(boolean z11, String str, Object... objArr) {
        if (!z11) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }

    public static <T> T[] c(T[] tArr) {
        return (T[]) d(tArr, "The validated array contains null element at index: %d", new Object[0]);
    }

    public static <T> T[] d(T[] tArr, String str, Object... objArr) {
        g(tArr);
        for (int i11 = 0; i11 < tArr.length; i11++) {
            if (tArr[i11] == null) {
                throw new IllegalArgumentException(String.format(str, a.b(objArr, Integer.valueOf(i11))));
            }
        }
        return tArr;
    }

    public static <T> T[] e(T[] tArr) {
        return (T[]) f(tArr, "The validated array is empty", new Object[0]);
    }

    public static <T> T[] f(T[] tArr, String str, Object... objArr) {
        if (tArr == null) {
            throw new NullPointerException(String.format(str, objArr));
        }
        if (tArr.length != 0) {
            return tArr;
        }
        throw new IllegalArgumentException(String.format(str, objArr));
    }

    public static <T> T g(T t11) {
        return (T) h(t11, "The validated object is null", new Object[0]);
    }

    public static <T> T h(T t11, String str, Object... objArr) {
        if (t11 != null) {
            return t11;
        }
        throw new NullPointerException(String.format(str, objArr));
    }
}
