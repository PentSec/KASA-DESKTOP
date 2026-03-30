package org.apache.commons.lang3;

import java.util.Random;

/* JADX INFO: compiled from: RandomUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Random f84742a = new Random();

    public static byte[] a(int i11) {
        f.b(i11 >= 0, "Count cannot be negative.", new Object[0]);
        byte[] bArr = new byte[i11];
        f84742a.nextBytes(bArr);
        return bArr;
    }
}
