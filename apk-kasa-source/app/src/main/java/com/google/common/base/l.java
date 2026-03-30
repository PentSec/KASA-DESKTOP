package com.google.common.base;

import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: compiled from: Preconditions.java */
/* JADX INFO: loaded from: classes2.dex */
public final class l {
    public static void A(boolean expression, String errorMessageTemplate, Object p12) {
        if (!expression) {
            throw new IllegalStateException(p.c(errorMessageTemplate, p12));
        }
    }

    private static String a(int index, int size, String desc) {
        if (index < 0) {
            return p.c("%s (%s) must not be negative", desc, Integer.valueOf(index));
        }
        if (size >= 0) {
            return p.c("%s (%s) must be less than size (%s)", desc, Integer.valueOf(index), Integer.valueOf(size));
        }
        throw new IllegalArgumentException("negative size: " + size);
    }

    private static String b(int index, int size, String desc) {
        if (index < 0) {
            return p.c("%s (%s) must not be negative", desc, Integer.valueOf(index));
        }
        if (size >= 0) {
            return p.c("%s (%s) must not be greater than size (%s)", desc, Integer.valueOf(index), Integer.valueOf(size));
        }
        throw new IllegalArgumentException("negative size: " + size);
    }

    private static String c(int start, int end, int size) {
        return (start < 0 || start > size) ? b(start, size, "start index") : (end < 0 || end > size) ? b(end, size, "end index") : p.c("end index (%s) must not be less than start index (%s)", Integer.valueOf(end), Integer.valueOf(start));
    }

    public static void d(boolean expression) {
        if (!expression) {
            throw new IllegalArgumentException();
        }
    }

    public static void e(boolean expression, Object errorMessage) {
        if (!expression) {
            throw new IllegalArgumentException(String.valueOf(errorMessage));
        }
    }

    public static void f(boolean expression, String errorMessageTemplate, int p12) {
        if (!expression) {
            throw new IllegalArgumentException(p.c(errorMessageTemplate, Integer.valueOf(p12)));
        }
    }

    public static void g(boolean expression, String errorMessageTemplate, int p12, int p22) {
        if (!expression) {
            throw new IllegalArgumentException(p.c(errorMessageTemplate, Integer.valueOf(p12), Integer.valueOf(p22)));
        }
    }

    public static void h(boolean expression, String errorMessageTemplate, long p12) {
        if (!expression) {
            throw new IllegalArgumentException(p.c(errorMessageTemplate, Long.valueOf(p12)));
        }
    }

    public static void i(boolean expression, String errorMessageTemplate, long p12, long p22) {
        if (!expression) {
            throw new IllegalArgumentException(p.c(errorMessageTemplate, Long.valueOf(p12), Long.valueOf(p22)));
        }
    }

    public static void j(boolean expression, String errorMessageTemplate, long p12, Object p22) {
        if (!expression) {
            throw new IllegalArgumentException(p.c(errorMessageTemplate, Long.valueOf(p12), p22));
        }
    }

    public static void k(boolean expression, String errorMessageTemplate, Object p12) {
        if (!expression) {
            throw new IllegalArgumentException(p.c(errorMessageTemplate, p12));
        }
    }

    public static void l(boolean expression, String errorMessageTemplate, Object p12, int p22) {
        if (!expression) {
            throw new IllegalArgumentException(p.c(errorMessageTemplate, p12, Integer.valueOf(p22)));
        }
    }

    public static void m(boolean expression, String errorMessageTemplate, Object p12, Object p22) {
        if (!expression) {
            throw new IllegalArgumentException(p.c(errorMessageTemplate, p12, p22));
        }
    }

    public static void n(boolean expression, String errorMessageTemplate, Object p12, Object p22, Object p32) {
        if (!expression) {
            throw new IllegalArgumentException(p.c(errorMessageTemplate, p12, p22, p32));
        }
    }

    public static void o(boolean expression, String errorMessageTemplate, Object p12, Object p22, Object p32, Object p42) {
        if (!expression) {
            throw new IllegalArgumentException(p.c(errorMessageTemplate, p12, p22, p32, p42));
        }
    }

    public static int p(int index, int size) {
        return q(index, size, FirebaseAnalytics.Param.INDEX);
    }

    public static int q(int index, int size, String desc) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException(a(index, size, desc));
        }
        return index;
    }

    public static <T> T r(T reference) {
        reference.getClass();
        return reference;
    }

    public static <T> T s(T reference, Object errorMessage) {
        if (reference != null) {
            return reference;
        }
        throw new NullPointerException(String.valueOf(errorMessage));
    }

    public static int t(int index, int size) {
        return u(index, size, FirebaseAnalytics.Param.INDEX);
    }

    public static int u(int index, int size, String desc) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException(b(index, size, desc));
        }
        return index;
    }

    public static void v(int start, int end, int size) {
        if (start < 0 || end < start || end > size) {
            throw new IndexOutOfBoundsException(c(start, end, size));
        }
    }

    public static void w(boolean expression) {
        if (!expression) {
            throw new IllegalStateException();
        }
    }

    public static void x(boolean expression, Object errorMessage) {
        if (!expression) {
            throw new IllegalStateException(String.valueOf(errorMessage));
        }
    }

    public static void y(boolean expression, String errorMessageTemplate, int p12) {
        if (!expression) {
            throw new IllegalStateException(p.c(errorMessageTemplate, Integer.valueOf(p12)));
        }
    }

    public static void z(boolean expression, String errorMessageTemplate, long p12) {
        if (!expression) {
            throw new IllegalStateException(p.c(errorMessageTemplate, Long.valueOf(p12)));
        }
    }
}
