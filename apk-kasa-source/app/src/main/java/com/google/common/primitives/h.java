package com.google.common.primitives;

import com.google.common.base.l;

/* JADX INFO: compiled from: UnsignedBytes.java */
/* JADX INFO: loaded from: classes2.dex */
public final class h {
    public static byte a(long value) {
        l.h((value >> 8) == 0, "out of range: %s", value);
        return (byte) value;
    }

    public static int b(byte value) {
        return value & 255;
    }
}
