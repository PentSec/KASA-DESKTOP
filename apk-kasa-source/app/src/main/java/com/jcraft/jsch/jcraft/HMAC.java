package com.jcraft.jsch.jcraft;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
class HMAC {
    private static final int B = 64;
    private byte[] k_ipad = null;
    private byte[] k_opad = null;

    /* JADX INFO: renamed from: md, reason: collision with root package name */
    private MessageDigest f9717md = null;
    private int bsize = 0;
    private final byte[] tmp = new byte[4];

    HMAC() {
    }

    public void doFinal(byte[] bArr, int i11) {
        byte[] bArrDigest = this.f9717md.digest();
        this.f9717md.update(this.k_opad, 0, 64);
        this.f9717md.update(bArrDigest, 0, this.bsize);
        try {
            this.f9717md.digest(bArr, i11, this.bsize);
        } catch (Exception unused) {
        }
        this.f9717md.update(this.k_ipad, 0, 64);
    }

    public int getBlockSize() {
        return this.bsize;
    }

    public void init(byte[] bArr) throws Exception {
        this.f9717md.reset();
        int length = bArr.length;
        int i11 = this.bsize;
        if (length > i11) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, 0, bArr2, 0, i11);
            bArr = bArr2;
        }
        if (bArr.length > 64) {
            this.f9717md.update(bArr, 0, bArr.length);
            bArr = this.f9717md.digest();
        }
        byte[] bArr3 = new byte[64];
        this.k_ipad = bArr3;
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        byte[] bArr4 = new byte[64];
        this.k_opad = bArr4;
        System.arraycopy(bArr, 0, bArr4, 0, bArr.length);
        for (int i12 = 0; i12 < 64; i12++) {
            byte[] bArr5 = this.k_ipad;
            bArr5[i12] = (byte) (bArr5[i12] ^ 54);
            byte[] bArr6 = this.k_opad;
            bArr6[i12] = (byte) (bArr6[i12] ^ 92);
        }
        this.f9717md.update(this.k_ipad, 0, 64);
    }

    protected void setH(MessageDigest messageDigest) {
        this.f9717md = messageDigest;
        this.bsize = messageDigest.getDigestLength();
    }

    public void update(int i11) {
        byte[] bArr = this.tmp;
        bArr[0] = (byte) (i11 >>> 24);
        bArr[1] = (byte) (i11 >>> 16);
        bArr[2] = (byte) (i11 >>> 8);
        bArr[3] = (byte) i11;
        update(bArr, 0, 4);
    }

    public void update(byte[] bArr, int i11, int i12) {
        this.f9717md.update(bArr, i11, i12);
    }
}
