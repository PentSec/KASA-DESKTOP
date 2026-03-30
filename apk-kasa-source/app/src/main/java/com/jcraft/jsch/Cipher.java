package com.jcraft.jsch;

/* JADX INFO: loaded from: classes2.dex */
public interface Cipher {
    public static final int DECRYPT_MODE = 1;
    public static final int ENCRYPT_MODE = 0;

    int getBlockSize();

    int getIVSize();

    void init(int i11, byte[] bArr, byte[] bArr2) throws Exception;

    boolean isCBC();

    void update(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) throws Exception;
}
