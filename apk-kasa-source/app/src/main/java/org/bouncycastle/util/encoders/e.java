package org.bouncycastle.util.encoders;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes8.dex */
public class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final byte[] f85487a = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final byte[] f85488b = new byte[128];

    public e() {
        d();
    }

    private static boolean c(char c11) {
        return c11 == '\n' || c11 == '\r' || c11 == '\t' || c11 == ' ';
    }

    @Override // org.bouncycastle.util.encoders.c
    public int a(byte[] bArr, int i11, int i12, OutputStream outputStream) throws IOException {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            int i14 = bArr[i13] & 255;
            outputStream.write(this.f85487a[i14 >>> 4]);
            outputStream.write(this.f85487a[i14 & 15]);
        }
        return i12 * 2;
    }

    @Override // org.bouncycastle.util.encoders.c
    public int b(String str, OutputStream outputStream) throws IOException {
        int length = str.length();
        while (length > 0 && c(str.charAt(length - 1))) {
            length--;
        }
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            while (i11 < length && c(str.charAt(i11))) {
                i11++;
            }
            int i13 = i11 + 1;
            byte b11 = this.f85488b[str.charAt(i11)];
            while (i13 < length && c(str.charAt(i13))) {
                i13++;
            }
            int i14 = i13 + 1;
            byte b12 = this.f85488b[str.charAt(i13)];
            if ((b11 | b12) < 0) {
                throw new IOException("invalid characters encountered in Hex string");
            }
            outputStream.write((b11 << 4) | b12);
            i12++;
            i11 = i14;
        }
        return i12;
    }

    protected void d() {
        int i11 = 0;
        int i12 = 0;
        while (true) {
            byte[] bArr = this.f85488b;
            if (i12 >= bArr.length) {
                break;
            }
            bArr[i12] = -1;
            i12++;
        }
        while (true) {
            byte[] bArr2 = this.f85487a;
            if (i11 >= bArr2.length) {
                byte[] bArr3 = this.f85488b;
                bArr3[65] = bArr3[97];
                bArr3[66] = bArr3[98];
                bArr3[67] = bArr3[99];
                bArr3[68] = bArr3[100];
                bArr3[69] = bArr3[101];
                bArr3[70] = bArr3[102];
                return;
            }
            this.f85488b[bArr2[i11]] = (byte) i11;
            i11++;
        }
    }
}
