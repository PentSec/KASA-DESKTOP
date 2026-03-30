package com.google.common.base;

import java.util.Arrays;

/* JADX INFO: compiled from: Objects.java */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends d {
    public static boolean a(Object a11, Object b11) {
        return a11 == b11 || (a11 != null && a11.equals(b11));
    }

    public static int b(Object... objects) {
        return Arrays.hashCode(objects);
    }
}
