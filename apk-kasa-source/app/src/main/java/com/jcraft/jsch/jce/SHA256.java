package com.jcraft.jsch.jce;

import com.jcraft.jsch.HASH;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public class SHA256 implements HASH {

    /* JADX INFO: renamed from: md, reason: collision with root package name */
    MessageDigest f9714md;

    @Override // com.jcraft.jsch.HASH
    public byte[] digest() throws Exception {
        return this.f9714md.digest();
    }

    @Override // com.jcraft.jsch.HASH
    public int getBlockSize() {
        return 32;
    }

    @Override // com.jcraft.jsch.HASH
    public void init() throws Exception {
        try {
            this.f9714md = MessageDigest.getInstance("SHA-256");
        } catch (Exception e11) {
            System.err.println(e11);
        }
    }

    @Override // com.jcraft.jsch.HASH
    public void update(byte[] bArr, int i11, int i12) throws Exception {
        this.f9714md.update(bArr, i11, i12);
    }
}
