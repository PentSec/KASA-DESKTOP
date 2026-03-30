package org.bouncycastle.crypto;

/* JADX INFO: loaded from: classes8.dex */
public abstract class l implements c, m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f85009a;

    protected l(c cVar) {
        this.f85009a = cVar;
    }

    @Override // org.bouncycastle.crypto.m
    public int c(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) throws DataLengthException {
        int i14 = i11 + i12;
        if (i14 > bArr.length) {
            throw new DataLengthException("input buffer too small");
        }
        if (i13 + i12 > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        }
        while (i11 < i14) {
            bArr2[i13] = e(bArr[i11]);
            i13++;
            i11++;
        }
        return i12;
    }

    protected abstract byte e(byte b11);
}
