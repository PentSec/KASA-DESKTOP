package com.jcraft.jsch.jce;

import com.jcraft.jsch.MAC;
import javax.crypto.Mac;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes2.dex */
abstract class HMAC implements MAC {
    protected String algorithm;
    protected int bsize;
    private Mac mac;
    protected String name;
    private final byte[] tmp = new byte[4];

    HMAC() {
    }

    @Override // com.jcraft.jsch.MAC
    public void doFinal(byte[] bArr, int i11) {
        try {
            this.mac.doFinal(bArr, i11);
        } catch (ShortBufferException e11) {
            System.err.println(e11);
        }
    }

    @Override // com.jcraft.jsch.MAC
    public int getBlockSize() {
        return this.bsize;
    }

    @Override // com.jcraft.jsch.MAC
    public String getName() {
        return this.name;
    }

    @Override // com.jcraft.jsch.MAC
    public void init(byte[] bArr) throws Exception {
        int length = bArr.length;
        int i11 = this.bsize;
        if (length > i11) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, 0, bArr2, 0, i11);
            bArr = bArr2;
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, this.algorithm);
        Mac mac = Mac.getInstance(this.algorithm);
        this.mac = mac;
        mac.init(secretKeySpec);
    }

    @Override // com.jcraft.jsch.MAC
    public void update(int i11) {
        byte[] bArr = this.tmp;
        bArr[0] = (byte) (i11 >>> 24);
        bArr[1] = (byte) (i11 >>> 16);
        bArr[2] = (byte) (i11 >>> 8);
        bArr[3] = (byte) i11;
        update(bArr, 0, 4);
    }

    @Override // com.jcraft.jsch.MAC
    public void update(byte[] bArr, int i11, int i12) {
        this.mac.update(bArr, i11, i12);
    }
}
