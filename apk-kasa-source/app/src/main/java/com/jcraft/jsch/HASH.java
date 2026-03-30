package com.jcraft.jsch;

/* JADX INFO: loaded from: classes2.dex */
public interface HASH {
    byte[] digest() throws Exception;

    int getBlockSize();

    void init() throws Exception;

    void update(byte[] bArr, int i11, int i12) throws Exception;
}
