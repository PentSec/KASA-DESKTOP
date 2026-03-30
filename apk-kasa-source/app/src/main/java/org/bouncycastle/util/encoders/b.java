package org.bouncycastle.util.encoders;

import io.netty.handler.codec.http.HttpConstants;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes8.dex */
public class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final byte[] f85483a = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected byte f85484b = HttpConstants.EQUALS;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final byte[] f85485c = new byte[128];

    public b() {
        e();
    }

    private int c(OutputStream outputStream, char c11, char c12, char c13, char c14) throws IOException {
        char c15 = this.f85484b;
        if (c13 == c15) {
            if (c14 != c15) {
                throw new IOException("invalid characters encountered at end of base64 data");
            }
            byte[] bArr = this.f85485c;
            byte b11 = bArr[c11];
            byte b12 = bArr[c12];
            if ((b11 | b12) < 0) {
                throw new IOException("invalid characters encountered at end of base64 data");
            }
            outputStream.write((b11 << 2) | (b12 >> 4));
            return 1;
        }
        if (c14 == c15) {
            byte[] bArr2 = this.f85485c;
            byte b13 = bArr2[c11];
            byte b14 = bArr2[c12];
            byte b15 = bArr2[c13];
            if ((b13 | b14 | b15) < 0) {
                throw new IOException("invalid characters encountered at end of base64 data");
            }
            outputStream.write((b13 << 2) | (b14 >> 4));
            outputStream.write((b14 << 4) | (b15 >> 2));
            return 2;
        }
        byte[] bArr3 = this.f85485c;
        byte b16 = bArr3[c11];
        byte b17 = bArr3[c12];
        byte b18 = bArr3[c13];
        byte b19 = bArr3[c14];
        if ((b16 | b17 | b18 | b19) < 0) {
            throw new IOException("invalid characters encountered at end of base64 data");
        }
        outputStream.write((b16 << 2) | (b17 >> 4));
        outputStream.write((b17 << 4) | (b18 >> 2));
        outputStream.write((b18 << 6) | b19);
        return 3;
    }

    private boolean d(char c11) {
        return c11 == '\n' || c11 == '\r' || c11 == '\t' || c11 == ' ';
    }

    private int f(String str, int i11, int i12) {
        while (i11 < i12 && d(str.charAt(i11))) {
            i11++;
        }
        return i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00a3  */
    @Override // org.bouncycastle.util.encoders.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int a(byte[] r10, int r11, int r12, java.io.OutputStream r13) throws java.io.IOException {
        /*
            r9 = this;
            int r0 = r12 % 3
            int r12 = r12 - r0
            r1 = r11
        L4:
            int r2 = r11 + r12
            r3 = 4
            r4 = 2
            if (r1 >= r2) goto L4c
            r2 = r10[r1]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r5 = r1 + 1
            r5 = r10[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r6 = r1 + 2
            r6 = r10[r6]
            r6 = r6 & 255(0xff, float:3.57E-43)
            byte[] r7 = r9.f85483a
            int r8 = r2 >>> 2
            r8 = r8 & 63
            r7 = r7[r8]
            r13.write(r7)
            byte[] r7 = r9.f85483a
            int r2 = r2 << r3
            int r3 = r5 >>> 4
            r2 = r2 | r3
            r2 = r2 & 63
            r2 = r7[r2]
            r13.write(r2)
            byte[] r2 = r9.f85483a
            int r3 = r5 << 2
            int r4 = r6 >>> 6
            r3 = r3 | r4
            r3 = r3 & 63
            r2 = r2[r3]
            r13.write(r2)
            byte[] r2 = r9.f85483a
            r3 = r6 & 63
            r2 = r2[r3]
            r13.write(r2)
            int r1 = r1 + 3
            goto L4
        L4c:
            r11 = 1
            if (r0 == r11) goto L7b
            if (r0 == r4) goto L52
            goto L9e
        L52:
            r1 = r10[r2]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r2 = r2 + r11
            r10 = r10[r2]
            r10 = r10 & 255(0xff, float:3.57E-43)
            int r11 = r1 >>> 2
            r11 = r11 & 63
            int r1 = r1 << r3
            int r2 = r10 >>> 4
            r1 = r1 | r2
            r1 = r1 & 63
            int r10 = r10 << r4
            r10 = r10 & 63
            byte[] r2 = r9.f85483a
            r11 = r2[r11]
            r13.write(r11)
            byte[] r11 = r9.f85483a
            r11 = r11[r1]
            r13.write(r11)
            byte[] r11 = r9.f85483a
            r10 = r11[r10]
            goto L96
        L7b:
            r10 = r10[r2]
            r10 = r10 & 255(0xff, float:3.57E-43)
            int r11 = r10 >>> 2
            r11 = r11 & 63
            int r10 = r10 << r3
            r10 = r10 & 63
            byte[] r1 = r9.f85483a
            r11 = r1[r11]
            r13.write(r11)
            byte[] r11 = r9.f85483a
            r10 = r11[r10]
            r13.write(r10)
            byte r10 = r9.f85484b
        L96:
            r13.write(r10)
            byte r10 = r9.f85484b
            r13.write(r10)
        L9e:
            int r12 = r12 / 3
            int r12 = r12 * r3
            if (r0 != 0) goto La4
            r3 = 0
        La4:
            int r12 = r12 + r3
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.util.encoders.b.a(byte[], int, int, java.io.OutputStream):int");
    }

    @Override // org.bouncycastle.util.encoders.c
    public int b(String str, OutputStream outputStream) throws IOException {
        int length = str.length();
        while (length > 0 && d(str.charAt(length - 1))) {
            length--;
        }
        int i11 = 0;
        if (length == 0) {
            return 0;
        }
        int i12 = length;
        int i13 = 0;
        while (i12 > 0 && i13 != 4) {
            if (!d(str.charAt(i12 - 1))) {
                i13++;
            }
            i12--;
        }
        int iF = f(str, 0, i12);
        while (iF < i12) {
            int i14 = iF + 1;
            byte b11 = this.f85485c[str.charAt(iF)];
            int iF2 = f(str, i14, i12);
            int i15 = iF2 + 1;
            byte b12 = this.f85485c[str.charAt(iF2)];
            int iF3 = f(str, i15, i12);
            int i16 = iF3 + 1;
            byte b13 = this.f85485c[str.charAt(iF3)];
            int iF4 = f(str, i16, i12);
            int i17 = iF4 + 1;
            byte b14 = this.f85485c[str.charAt(iF4)];
            if ((b11 | b12 | b13 | b14) < 0) {
                throw new IOException("invalid characters encountered in base64 data");
            }
            outputStream.write((b11 << 2) | (b12 >> 4));
            outputStream.write((b12 << 4) | (b13 >> 2));
            outputStream.write((b13 << 6) | b14);
            i11 += 3;
            iF = f(str, i17, i12);
        }
        int iF5 = f(str, iF, length);
        int iF6 = f(str, iF5 + 1, length);
        int iF7 = f(str, iF6 + 1, length);
        return i11 + c(outputStream, str.charAt(iF5), str.charAt(iF6), str.charAt(iF7), str.charAt(f(str, iF7 + 1, length)));
    }

    protected void e() {
        int i11 = 0;
        int i12 = 0;
        while (true) {
            byte[] bArr = this.f85485c;
            if (i12 >= bArr.length) {
                break;
            }
            bArr[i12] = -1;
            i12++;
        }
        while (true) {
            byte[] bArr2 = this.f85483a;
            if (i11 >= bArr2.length) {
                return;
            }
            this.f85485c[bArr2[i11]] = (byte) i11;
            i11++;
        }
    }
}
