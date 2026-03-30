package org.bouncycastle.crypto;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes8.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SecureRandom f85007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f85008b;

    public i(SecureRandom secureRandom, int i11) {
        this.f85007a = secureRandom;
        this.f85008b = i11;
    }

    public SecureRandom a() {
        return this.f85007a;
    }
}
