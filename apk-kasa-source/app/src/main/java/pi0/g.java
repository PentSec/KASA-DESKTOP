package pi0;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.m;
import vi0.g0;

/* JADX INFO: loaded from: classes8.dex */
public class g implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f86636a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f86637b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f86638c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f86639d = null;

    private void b(byte[] bArr) {
        this.f86639d = bArr;
        this.f86637b = 0;
        this.f86638c = 0;
        if (this.f86636a == null) {
            this.f86636a = new byte[256];
        }
        for (int i11 = 0; i11 < 256; i11++) {
            this.f86636a[i11] = (byte) i11;
        }
        int length = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < 256; i13++) {
            int i14 = bArr[length] & 255;
            byte[] bArr2 = this.f86636a;
            byte b11 = bArr2[i13];
            i12 = (i14 + b11 + i12) & 255;
            bArr2[i13] = bArr2[i12];
            bArr2[i12] = b11;
            length = (length + 1) % bArr.length;
        }
    }

    @Override // org.bouncycastle.crypto.m
    public void a(boolean z11, org.bouncycastle.crypto.e eVar) {
        if (eVar instanceof g0) {
            byte[] bArrA = ((g0) eVar).a();
            this.f86639d = bArrA;
            b(bArrA);
        } else {
            throw new IllegalArgumentException("invalid parameter passed to RC4 init - " + eVar.getClass().getName());
        }
    }

    @Override // org.bouncycastle.crypto.m
    public int c(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) {
        if (i11 + i12 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        }
        if (i13 + i12 > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        }
        for (int i14 = 0; i14 < i12; i14++) {
            int i15 = (this.f86637b + 1) & 255;
            this.f86637b = i15;
            byte[] bArr3 = this.f86636a;
            byte b11 = bArr3[i15];
            int i16 = (this.f86638c + b11) & 255;
            this.f86638c = i16;
            bArr3[i15] = bArr3[i16];
            bArr3[i16] = b11;
            bArr2[i14 + i13] = (byte) (bArr3[(bArr3[i15] + b11) & 255] ^ bArr[i14 + i11]);
        }
        return i12;
    }
}
