package org.bouncycastle.crypto;

/* JADX INFO: loaded from: classes8.dex */
public interface c {
    void a(boolean z11, e eVar) throws IllegalArgumentException;

    String b();

    int d(byte[] bArr, int i11, byte[] bArr2, int i12) throws IllegalStateException, DataLengthException;

    int getBlockSize();

    void reset();
}
