package org.apache.commons.lang;

/* JADX INFO: compiled from: BooleanUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public class b {
    public static boolean a(Boolean bool) {
        if (bool == null) {
            return false;
        }
        return !bool.booleanValue();
    }

    public static boolean b(Boolean bool) {
        return !a(bool);
    }

    public static boolean c(Boolean bool) {
        return !d(bool);
    }

    public static boolean d(Boolean bool) {
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public static boolean e(int i11, int i12, int i13) {
        if (i11 == i12) {
            return true;
        }
        if (i11 == i13) {
            return false;
        }
        throw new IllegalArgumentException("The Integer did not match either specified value");
    }

    public static Boolean f(boolean z11) {
        return z11 ? Boolean.TRUE : Boolean.FALSE;
    }
}
