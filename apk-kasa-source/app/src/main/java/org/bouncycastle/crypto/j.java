package org.bouncycastle.crypto;

/* JADX INFO: loaded from: classes8.dex */
public interface j {
    int a();

    String b();

    void c(byte b11) throws IllegalStateException;

    void d(e eVar) throws IllegalArgumentException;

    int doFinal(byte[] bArr, int i11) throws IllegalStateException, DataLengthException;

    void reset();

    void update(byte[] bArr, int i11, int i12) throws IllegalStateException, DataLengthException;
}
