package io.reactivex.internal.util;

/* JADX INFO: compiled from: Pow2.java */
/* JADX INFO: loaded from: classes4.dex */
public final class h {
    public static int a(int i11) {
        return 1 << (32 - Integer.numberOfLeadingZeros(i11 - 1));
    }
}
