package com.jcraft.jsch.jce;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes2.dex */
public class Random implements com.jcraft.jsch.Random {
    private SecureRandom random;
    private byte[] tmp = new byte[16];

    public Random() {
        this.random = null;
        this.random = new SecureRandom();
    }

    @Override // com.jcraft.jsch.Random
    public void fill(byte[] bArr, int i11, int i12) {
        if (i12 > this.tmp.length) {
            this.tmp = new byte[i12];
        }
        this.random.nextBytes(this.tmp);
        System.arraycopy(this.tmp, 0, bArr, i11, i12);
    }
}
