package com.google.common.primitives;

import com.google.common.base.l;

/* JADX INFO: compiled from: SignedBytes.java */
/* JADX INFO: loaded from: classes2.dex */
public final class g {
    public static byte a(long value) {
        byte b11 = (byte) value;
        l.h(((long) b11) == value, "Out of range: %s", value);
        return b11;
    }
}
