package com.jcraft.jsch;

/* JADX INFO: loaded from: classes2.dex */
public interface MAC {
    void doFinal(byte[] bArr, int i11);

    int getBlockSize();

    String getName();

    void init(byte[] bArr) throws Exception;

    void update(int i11);

    void update(byte[] bArr, int i11, int i12);
}
