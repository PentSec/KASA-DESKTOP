package com.jcraft.jsch.jce;

import com.jcraft.jsch.HASH;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public class SHA384 implements HASH {

    /* JADX INFO: renamed from: md, reason: collision with root package name */
    MessageDigest f9715md;

    @Override // com.jcraft.jsch.HASH
    public byte[] digest() throws Exception {
        return this.f9715md.digest();
    }

    @Override // com.jcraft.jsch.HASH
    public int getBlockSize() {
        return 48;
    }

    @Override // com.jcraft.jsch.HASH
    public void init() throws Exception {
        try {
            this.f9715md = MessageDigest.getInstance("SHA-384");
        } catch (Exception e11) {
            System.err.println(e11);
        }
    }

    @Override // com.jcraft.jsch.HASH
    public void update(byte[] bArr, int i11, int i12) throws Exception {
        this.f9715md.update(bArr, i11, i12);
    }
}
