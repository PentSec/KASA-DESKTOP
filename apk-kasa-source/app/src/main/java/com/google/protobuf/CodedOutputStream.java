package com.google.protobuf;

import androidx.databinding.library.baseAdapters.BR;
import com.google.protobuf.Utf8;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class CodedOutputStream extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f8429b = Logger.getLogger(CodedOutputStream.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f8430c = d1.o();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f8431a;

    public static class OutOfSpaceException extends IOException {
        private static final String MESSAGE = "CodedOutputStream was writing to a flat byte array and ran out of space.";
        private static final long serialVersionUID = -6947486886997889499L;

        OutOfSpaceException() {
            super(MESSAGE);
        }

        OutOfSpaceException(String str) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str);
        }

        OutOfSpaceException(Throwable th2) {
            super(MESSAGE, th2);
        }

        OutOfSpaceException(String str, Throwable th2) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str, th2);
        }
    }

    private static abstract class b extends CodedOutputStream {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final byte[] f8432d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f8433e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f8434f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f8435g;

        b(int i11) {
            super();
            if (i11 < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i11, 20)];
            this.f8432d = bArr;
            this.f8433e = bArr.length;
        }

        final void Q0(byte b11) {
            byte[] bArr = this.f8432d;
            int i11 = this.f8434f;
            this.f8434f = i11 + 1;
            bArr[i11] = b11;
            this.f8435g++;
        }

        final void R0(int i11) {
            byte[] bArr = this.f8432d;
            int i12 = this.f8434f;
            int i13 = i12 + 1;
            bArr[i12] = (byte) (i11 & 255);
            int i14 = i13 + 1;
            bArr[i13] = (byte) ((i11 >> 8) & 255);
            int i15 = i14 + 1;
            bArr[i14] = (byte) ((i11 >> 16) & 255);
            this.f8434f = i15 + 1;
            bArr[i15] = (byte) ((i11 >> 24) & 255);
            this.f8435g += 4;
        }

        final void S0(long j11) {
            byte[] bArr = this.f8432d;
            int i11 = this.f8434f;
            int i12 = i11 + 1;
            bArr[i11] = (byte) (j11 & 255);
            int i13 = i12 + 1;
            bArr[i12] = (byte) ((j11 >> 8) & 255);
            int i14 = i13 + 1;
            bArr[i13] = (byte) ((j11 >> 16) & 255);
            int i15 = i14 + 1;
            bArr[i14] = (byte) (255 & (j11 >> 24));
            int i16 = i15 + 1;
            bArr[i15] = (byte) (((int) (j11 >> 32)) & 255);
            int i17 = i16 + 1;
            bArr[i16] = (byte) (((int) (j11 >> 40)) & 255);
            int i18 = i17 + 1;
            bArr[i17] = (byte) (((int) (j11 >> 48)) & 255);
            this.f8434f = i18 + 1;
            bArr[i18] = (byte) (((int) (j11 >> 56)) & 255);
            this.f8435g += 8;
        }

        final void T0(int i11) {
            if (i11 >= 0) {
                V0(i11);
            } else {
                W0(i11);
            }
        }

        final void U0(int i11, int i12) {
            V0(WireFormat.c(i11, i12));
        }

        final void V0(int i11) {
            if (!CodedOutputStream.f8430c) {
                while ((i11 & (-128)) != 0) {
                    byte[] bArr = this.f8432d;
                    int i12 = this.f8434f;
                    this.f8434f = i12 + 1;
                    bArr[i12] = (byte) ((i11 & BR.liveTagVisible) | 128);
                    this.f8435g++;
                    i11 >>>= 7;
                }
                byte[] bArr2 = this.f8432d;
                int i13 = this.f8434f;
                this.f8434f = i13 + 1;
                bArr2[i13] = (byte) i11;
                this.f8435g++;
                return;
            }
            long j11 = this.f8434f;
            while ((i11 & (-128)) != 0) {
                byte[] bArr3 = this.f8432d;
                int i14 = this.f8434f;
                this.f8434f = i14 + 1;
                d1.r(bArr3, i14, (byte) ((i11 & BR.liveTagVisible) | 128));
                i11 >>>= 7;
            }
            byte[] bArr4 = this.f8432d;
            int i15 = this.f8434f;
            this.f8434f = i15 + 1;
            d1.r(bArr4, i15, (byte) i11);
            this.f8435g += (int) (((long) this.f8434f) - j11);
        }

        final void W0(long j11) {
            if (!CodedOutputStream.f8430c) {
                while ((j11 & (-128)) != 0) {
                    byte[] bArr = this.f8432d;
                    int i11 = this.f8434f;
                    this.f8434f = i11 + 1;
                    bArr[i11] = (byte) ((((int) j11) & BR.liveTagVisible) | 128);
                    this.f8435g++;
                    j11 >>>= 7;
                }
                byte[] bArr2 = this.f8432d;
                int i12 = this.f8434f;
                this.f8434f = i12 + 1;
                bArr2[i12] = (byte) j11;
                this.f8435g++;
                return;
            }
            long j12 = this.f8434f;
            while ((j11 & (-128)) != 0) {
                byte[] bArr3 = this.f8432d;
                int i13 = this.f8434f;
                this.f8434f = i13 + 1;
                d1.r(bArr3, i13, (byte) ((((int) j11) & BR.liveTagVisible) | 128));
                j11 >>>= 7;
            }
            byte[] bArr4 = this.f8432d;
            int i14 = this.f8434f;
            this.f8434f = i14 + 1;
            d1.r(bArr4, i14, (byte) j11);
            this.f8435g += (int) (((long) this.f8434f) - j12);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final int c0() {
            throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
        }
    }

    private static final class d extends b {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final OutputStream f8440h;

        d(OutputStream outputStream, int i11) {
            super(i11);
            if (outputStream == null) {
                throw new NullPointerException("out");
            }
            this.f8440h = outputStream;
        }

        private void X0() throws IOException {
            this.f8440h.write(this.f8432d, 0, this.f8434f);
            this.f8434f = 0;
        }

        private void Y0(int i11) throws IOException {
            if (this.f8433e - this.f8434f < i11) {
                X0();
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void A0(int i11, f0 f0Var) throws IOException {
            L0(i11, 2);
            B0(f0Var);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void B0(f0 f0Var) throws IOException {
            N0(f0Var.getSerializedSize());
            f0Var.writeTo(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void C0(int i11, f0 f0Var) throws IOException {
            L0(1, 3);
            M0(2, i11);
            A0(3, f0Var);
            L0(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void D0(int i11, ByteString byteString) throws IOException {
            L0(1, 3);
            M0(2, i11);
            i0(3, byteString);
            L0(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void J0(int i11, String str) throws IOException {
            L0(i11, 2);
            K0(str);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void K0(String str) throws IOException {
            int iH;
            try {
                int length = str.length() * 3;
                int iR = CodedOutputStream.R(length);
                int i11 = iR + length;
                int i12 = this.f8433e;
                if (i11 > i12) {
                    byte[] bArr = new byte[length];
                    int iG = Utf8.g(str, bArr, 0, length);
                    N0(iG);
                    b(bArr, 0, iG);
                    return;
                }
                if (i11 > i12 - this.f8434f) {
                    X0();
                }
                int iR2 = CodedOutputStream.R(str.length());
                int i13 = this.f8434f;
                try {
                    if (iR2 == iR) {
                        int i14 = i13 + iR2;
                        this.f8434f = i14;
                        int iG2 = Utf8.g(str, this.f8432d, i14, this.f8433e - i14);
                        this.f8434f = i13;
                        iH = (iG2 - i13) - iR2;
                        V0(iH);
                        this.f8434f = iG2;
                    } else {
                        iH = Utf8.h(str);
                        V0(iH);
                        this.f8434f = Utf8.g(str, this.f8432d, this.f8434f, iH);
                    }
                    this.f8435g += iH;
                } catch (Utf8.UnpairedSurrogateException e11) {
                    this.f8435g -= this.f8434f - i13;
                    this.f8434f = i13;
                    throw e11;
                } catch (ArrayIndexOutOfBoundsException e12) {
                    throw new OutOfSpaceException(e12);
                }
            } catch (Utf8.UnpairedSurrogateException e13) {
                X(str, e13);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void L0(int i11, int i12) throws IOException {
            N0(WireFormat.c(i11, i12));
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void M0(int i11, int i12) throws IOException {
            Y0(20);
            U0(i11, 0);
            V0(i12);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void N0(int i11) throws IOException {
            Y0(10);
            V0(i11);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void O0(int i11, long j11) throws IOException {
            Y0(20);
            U0(i11, 0);
            W0(j11);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void P0(long j11) throws IOException {
            Y0(10);
            W0(j11);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void W() throws IOException {
            if (this.f8434f > 0) {
                X0();
            }
        }

        public void Z0(ByteBuffer byteBuffer) throws IOException {
            int iRemaining = byteBuffer.remaining();
            int i11 = this.f8433e;
            int i12 = this.f8434f;
            if (i11 - i12 >= iRemaining) {
                byteBuffer.get(this.f8432d, i12, iRemaining);
                this.f8434f += iRemaining;
                this.f8435g += iRemaining;
                return;
            }
            int i13 = i11 - i12;
            byteBuffer.get(this.f8432d, i12, i13);
            int i14 = iRemaining - i13;
            this.f8434f = this.f8433e;
            this.f8435g += i13;
            X0();
            while (true) {
                int i15 = this.f8433e;
                if (i14 <= i15) {
                    byteBuffer.get(this.f8432d, 0, i14);
                    this.f8434f = i14;
                    this.f8435g += i14;
                    return;
                } else {
                    byteBuffer.get(this.f8432d, 0, i15);
                    this.f8440h.write(this.f8432d, 0, this.f8433e);
                    int i16 = this.f8433e;
                    i14 -= i16;
                    this.f8435g += i16;
                }
            }
        }

        @Override // com.google.protobuf.j
        public void a(ByteBuffer byteBuffer) throws IOException {
            Z0(byteBuffer);
        }

        public void a1(byte[] bArr, int i11, int i12) throws IOException {
            int i13 = this.f8433e;
            int i14 = this.f8434f;
            if (i13 - i14 >= i12) {
                System.arraycopy(bArr, i11, this.f8432d, i14, i12);
                this.f8434f += i12;
                this.f8435g += i12;
                return;
            }
            int i15 = i13 - i14;
            System.arraycopy(bArr, i11, this.f8432d, i14, i15);
            int i16 = i11 + i15;
            int i17 = i12 - i15;
            this.f8434f = this.f8433e;
            this.f8435g += i15;
            X0();
            if (i17 <= this.f8433e) {
                System.arraycopy(bArr, i16, this.f8432d, 0, i17);
                this.f8434f = i17;
            } else {
                this.f8440h.write(bArr, i16, i17);
            }
            this.f8435g += i17;
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.j
        public void b(byte[] bArr, int i11, int i12) throws IOException {
            a1(bArr, i11, i12);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void d0(byte b11) throws IOException {
            if (this.f8434f == this.f8433e) {
                X0();
            }
            Q0(b11);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void e0(int i11, boolean z11) throws IOException {
            Y0(11);
            U0(i11, 0);
            Q0(z11 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void h0(byte[] bArr, int i11, int i12) throws IOException {
            N0(i12);
            a1(bArr, i11, i12);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void i0(int i11, ByteString byteString) throws IOException {
            L0(i11, 2);
            j0(byteString);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void j0(ByteString byteString) throws IOException {
            N0(byteString.size());
            byteString.writeTo(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void o0(int i11, int i12) throws IOException {
            Y0(14);
            U0(i11, 5);
            R0(i12);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void p0(int i11) throws IOException {
            Y0(4);
            R0(i11);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void q0(int i11, long j11) throws IOException {
            Y0(18);
            U0(i11, 1);
            S0(j11);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void r0(long j11) throws IOException {
            Y0(8);
            S0(j11);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void w0(int i11, int i12) throws IOException {
            Y0(20);
            U0(i11, 0);
            T0(i12);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void x0(int i11) throws IOException {
            if (i11 >= 0) {
                N0(i11);
            } else {
                P0(i11);
            }
        }
    }

    public static int A(int i11, y yVar) {
        return P(i11) + B(yVar);
    }

    public static int B(y yVar) {
        return C(yVar.c());
    }

    static int C(int i11) {
        return R(i11) + i11;
    }

    public static int D(int i11, f0 f0Var) {
        return (P(1) * 2) + Q(2, i11) + E(3, f0Var);
    }

    public static int E(int i11, f0 f0Var) {
        return P(i11) + F(f0Var);
    }

    public static int F(f0 f0Var) {
        return C(f0Var.getSerializedSize());
    }

    static int G(int i11) {
        if (i11 > 4096) {
            return 4096;
        }
        return i11;
    }

    public static int H(int i11, ByteString byteString) {
        return (P(1) * 2) + Q(2, i11) + h(3, byteString);
    }

    @Deprecated
    public static int I(int i11) {
        return R(i11);
    }

    public static int J(int i11) {
        return 4;
    }

    public static int K(long j11) {
        return 8;
    }

    public static int L(int i11) {
        return R(U(i11));
    }

    public static int M(long j11) {
        return T(V(j11));
    }

    public static int N(int i11, String str) {
        return P(i11) + O(str);
    }

    public static int O(String str) {
        int length;
        try {
            length = Utf8.h(str);
        } catch (Utf8.UnpairedSurrogateException unused) {
            length = str.getBytes(w.f9168a).length;
        }
        return C(length);
    }

    public static int P(int i11) {
        return R(WireFormat.c(i11, 0));
    }

    public static int Q(int i11, int i12) {
        return P(i11) + R(i12);
    }

    public static int R(int i11) {
        if ((i11 & (-128)) == 0) {
            return 1;
        }
        if ((i11 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i11) == 0) {
            return 3;
        }
        return (i11 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int S(int i11, long j11) {
        return P(i11) + T(j11);
    }

    public static int T(long j11) {
        int i11;
        if (((-128) & j11) == 0) {
            return 1;
        }
        if (j11 < 0) {
            return 10;
        }
        if (((-34359738368L) & j11) != 0) {
            j11 >>>= 28;
            i11 = 6;
        } else {
            i11 = 2;
        }
        if (((-2097152) & j11) != 0) {
            i11 += 2;
            j11 >>>= 14;
        }
        return (j11 & (-16384)) != 0 ? i11 + 1 : i11;
    }

    public static int U(int i11) {
        return (i11 >> 31) ^ (i11 << 1);
    }

    public static long V(long j11) {
        return (j11 >> 63) ^ (j11 << 1);
    }

    public static CodedOutputStream Z(OutputStream outputStream, int i11) {
        return new d(outputStream, i11);
    }

    public static CodedOutputStream a0(byte[] bArr) {
        return b0(bArr, 0, bArr.length);
    }

    public static CodedOutputStream b0(byte[] bArr, int i11, int i12) {
        return new c(bArr, i11, i12);
    }

    public static int e(int i11, boolean z11) {
        return P(i11) + f(z11);
    }

    public static int f(boolean z11) {
        return 1;
    }

    public static int g(byte[] bArr) {
        return C(bArr.length);
    }

    public static int h(int i11, ByteString byteString) {
        return P(i11) + i(byteString);
    }

    public static int i(ByteString byteString) {
        return C(byteString.size());
    }

    public static int j(int i11, double d11) {
        return P(i11) + k(d11);
    }

    public static int k(double d11) {
        return 8;
    }

    public static int l(int i11, int i12) {
        return P(i11) + m(i12);
    }

    public static int m(int i11) {
        return w(i11);
    }

    public static int n(int i11, int i12) {
        return P(i11) + o(i12);
    }

    public static int o(int i11) {
        return 4;
    }

    public static int p(int i11, long j11) {
        return P(i11) + q(j11);
    }

    public static int q(long j11) {
        return 8;
    }

    public static int r(int i11, float f11) {
        return P(i11) + s(f11);
    }

    public static int s(float f11) {
        return 4;
    }

    @Deprecated
    public static int t(int i11, f0 f0Var) {
        return (P(i11) * 2) + u(f0Var);
    }

    @Deprecated
    public static int u(f0 f0Var) {
        return f0Var.getSerializedSize();
    }

    public static int v(int i11, int i12) {
        return P(i11) + w(i12);
    }

    public static int w(int i11) {
        if (i11 >= 0) {
            return R(i11);
        }
        return 10;
    }

    public static int x(int i11, long j11) {
        return P(i11) + y(j11);
    }

    public static int y(long j11) {
        return T(j11);
    }

    public static int z(int i11, y yVar) {
        return (P(1) * 2) + Q(2, i11) + A(3, yVar);
    }

    public abstract void A0(int i11, f0 f0Var) throws IOException;

    public abstract void B0(f0 f0Var) throws IOException;

    public abstract void C0(int i11, f0 f0Var) throws IOException;

    public abstract void D0(int i11, ByteString byteString) throws IOException;

    @Deprecated
    public final void E0(int i11) throws IOException {
        N0(i11);
    }

    public final void F0(int i11) throws IOException {
        p0(i11);
    }

    public final void G0(long j11) throws IOException {
        r0(j11);
    }

    public final void H0(int i11) throws IOException {
        N0(U(i11));
    }

    public final void I0(long j11) throws IOException {
        P0(V(j11));
    }

    public abstract void J0(int i11, String str) throws IOException;

    public abstract void K0(String str) throws IOException;

    public abstract void L0(int i11, int i12) throws IOException;

    public abstract void M0(int i11, int i12) throws IOException;

    public abstract void N0(int i11) throws IOException;

    public abstract void O0(int i11, long j11) throws IOException;

    public abstract void P0(long j11) throws IOException;

    public abstract void W() throws IOException;

    final void X(String str, Utf8.UnpairedSurrogateException unpairedSurrogateException) throws IOException {
        f8429b.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) unpairedSurrogateException);
        byte[] bytes = str.getBytes(w.f9168a);
        try {
            N0(bytes.length);
            b(bytes, 0, bytes.length);
        } catch (OutOfSpaceException e11) {
            throw e11;
        } catch (IndexOutOfBoundsException e12) {
            throw new OutOfSpaceException(e12);
        }
    }

    boolean Y() {
        return this.f8431a;
    }

    @Override // com.google.protobuf.j
    public abstract void b(byte[] bArr, int i11, int i12) throws IOException;

    public abstract int c0();

    public final void d() {
        if (c0() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public abstract void d0(byte b11) throws IOException;

    public abstract void e0(int i11, boolean z11) throws IOException;

    public final void f0(boolean z11) throws IOException {
        d0(z11 ? (byte) 1 : (byte) 0);
    }

    public final void g0(byte[] bArr) throws IOException {
        h0(bArr, 0, bArr.length);
    }

    abstract void h0(byte[] bArr, int i11, int i12) throws IOException;

    public abstract void i0(int i11, ByteString byteString) throws IOException;

    public abstract void j0(ByteString byteString) throws IOException;

    public final void k0(int i11, double d11) throws IOException {
        q0(i11, Double.doubleToRawLongBits(d11));
    }

    public final void l0(double d11) throws IOException {
        r0(Double.doubleToRawLongBits(d11));
    }

    public final void m0(int i11, int i12) throws IOException {
        w0(i11, i12);
    }

    public final void n0(int i11) throws IOException {
        x0(i11);
    }

    public abstract void o0(int i11, int i12) throws IOException;

    public abstract void p0(int i11) throws IOException;

    public abstract void q0(int i11, long j11) throws IOException;

    public abstract void r0(long j11) throws IOException;

    public final void s0(int i11, float f11) throws IOException {
        o0(i11, Float.floatToRawIntBits(f11));
    }

    public final void t0(float f11) throws IOException {
        p0(Float.floatToRawIntBits(f11));
    }

    @Deprecated
    public final void u0(int i11, f0 f0Var) throws IOException {
        L0(i11, 3);
        v0(f0Var);
        L0(i11, 4);
    }

    @Deprecated
    public final void v0(f0 f0Var) throws IOException {
        f0Var.writeTo(this);
    }

    public abstract void w0(int i11, int i12) throws IOException;

    public abstract void x0(int i11) throws IOException;

    public final void y0(int i11, long j11) throws IOException {
        O0(i11, j11);
    }

    public final void z0(long j11) throws IOException {
        P0(j11);
    }

    private CodedOutputStream() {
    }

    private static class c extends CodedOutputStream {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final byte[] f8436d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f8437e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f8438f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f8439g;

        c(byte[] bArr, int i11, int i12) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i13 = i11 + i12;
            if ((i11 | i12 | (bArr.length - i13)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i11), Integer.valueOf(i12)));
            }
            this.f8436d = bArr;
            this.f8437e = i11;
            this.f8439g = i11;
            this.f8438f = i13;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void A0(int i11, f0 f0Var) throws IOException {
            L0(i11, 2);
            B0(f0Var);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void B0(f0 f0Var) throws IOException {
            N0(f0Var.getSerializedSize());
            f0Var.writeTo(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void C0(int i11, f0 f0Var) throws IOException {
            L0(1, 3);
            M0(2, i11);
            A0(3, f0Var);
            L0(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void D0(int i11, ByteString byteString) throws IOException {
            L0(1, 3);
            M0(2, i11);
            i0(3, byteString);
            L0(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void J0(int i11, String str) throws IOException {
            L0(i11, 2);
            K0(str);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void K0(String str) throws IOException {
            int i11 = this.f8439g;
            try {
                int iR = CodedOutputStream.R(str.length() * 3);
                int iR2 = CodedOutputStream.R(str.length());
                if (iR2 == iR) {
                    int i12 = i11 + iR2;
                    this.f8439g = i12;
                    int iG = Utf8.g(str, this.f8436d, i12, c0());
                    this.f8439g = i11;
                    N0((iG - i11) - iR2);
                    this.f8439g = iG;
                } else {
                    N0(Utf8.h(str));
                    this.f8439g = Utf8.g(str, this.f8436d, this.f8439g, c0());
                }
            } catch (Utf8.UnpairedSurrogateException e11) {
                this.f8439g = i11;
                X(str, e11);
            } catch (IndexOutOfBoundsException e12) {
                throw new OutOfSpaceException(e12);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void L0(int i11, int i12) throws IOException {
            N0(WireFormat.c(i11, i12));
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void M0(int i11, int i12) throws IOException {
            L0(i11, 0);
            N0(i12);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void N0(int i11) throws IOException {
            if (CodedOutputStream.f8430c && c0() >= 10) {
                while ((i11 & (-128)) != 0) {
                    byte[] bArr = this.f8436d;
                    int i12 = this.f8439g;
                    this.f8439g = i12 + 1;
                    d1.r(bArr, i12, (byte) ((i11 & BR.liveTagVisible) | 128));
                    i11 >>>= 7;
                }
                byte[] bArr2 = this.f8436d;
                int i13 = this.f8439g;
                this.f8439g = i13 + 1;
                d1.r(bArr2, i13, (byte) i11);
                return;
            }
            while ((i11 & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f8436d;
                    int i14 = this.f8439g;
                    this.f8439g = i14 + 1;
                    bArr3[i14] = (byte) ((i11 & BR.liveTagVisible) | 128);
                    i11 >>>= 7;
                } catch (IndexOutOfBoundsException e11) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f8439g), Integer.valueOf(this.f8438f), 1), e11);
                }
            }
            byte[] bArr4 = this.f8436d;
            int i15 = this.f8439g;
            this.f8439g = i15 + 1;
            bArr4[i15] = (byte) i11;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void O0(int i11, long j11) throws IOException {
            L0(i11, 0);
            P0(j11);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void P0(long j11) throws IOException {
            if (CodedOutputStream.f8430c && c0() >= 10) {
                while ((j11 & (-128)) != 0) {
                    byte[] bArr = this.f8436d;
                    int i11 = this.f8439g;
                    this.f8439g = i11 + 1;
                    d1.r(bArr, i11, (byte) ((((int) j11) & BR.liveTagVisible) | 128));
                    j11 >>>= 7;
                }
                byte[] bArr2 = this.f8436d;
                int i12 = this.f8439g;
                this.f8439g = i12 + 1;
                d1.r(bArr2, i12, (byte) j11);
                return;
            }
            while ((j11 & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f8436d;
                    int i13 = this.f8439g;
                    this.f8439g = i13 + 1;
                    bArr3[i13] = (byte) ((((int) j11) & BR.liveTagVisible) | 128);
                    j11 >>>= 7;
                } catch (IndexOutOfBoundsException e11) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f8439g), Integer.valueOf(this.f8438f), 1), e11);
                }
            }
            byte[] bArr4 = this.f8436d;
            int i14 = this.f8439g;
            this.f8439g = i14 + 1;
            bArr4[i14] = (byte) j11;
        }

        public final void Q0(ByteBuffer byteBuffer) throws IOException {
            int iRemaining = byteBuffer.remaining();
            try {
                byteBuffer.get(this.f8436d, this.f8439g, iRemaining);
                this.f8439g += iRemaining;
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f8439g), Integer.valueOf(this.f8438f), Integer.valueOf(iRemaining)), e11);
            }
        }

        public final void R0(byte[] bArr, int i11, int i12) throws IOException {
            try {
                System.arraycopy(bArr, i11, this.f8436d, this.f8439g, i12);
                this.f8439g += i12;
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f8439g), Integer.valueOf(this.f8438f), Integer.valueOf(i12)), e11);
            }
        }

        @Override // com.google.protobuf.j
        public final void a(ByteBuffer byteBuffer) throws IOException {
            Q0(byteBuffer);
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.j
        public final void b(byte[] bArr, int i11, int i12) throws IOException {
            R0(bArr, i11, i12);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final int c0() {
            return this.f8438f - this.f8439g;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void d0(byte b11) throws IOException {
            try {
                byte[] bArr = this.f8436d;
                int i11 = this.f8439g;
                this.f8439g = i11 + 1;
                bArr[i11] = b11;
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f8439g), Integer.valueOf(this.f8438f), 1), e11);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void e0(int i11, boolean z11) throws IOException {
            L0(i11, 0);
            d0(z11 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void h0(byte[] bArr, int i11, int i12) throws IOException {
            N0(i12);
            R0(bArr, i11, i12);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void i0(int i11, ByteString byteString) throws IOException {
            L0(i11, 2);
            j0(byteString);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void j0(ByteString byteString) throws IOException {
            N0(byteString.size());
            byteString.writeTo(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void o0(int i11, int i12) throws IOException {
            L0(i11, 5);
            p0(i12);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void p0(int i11) throws IOException {
            try {
                byte[] bArr = this.f8436d;
                int i12 = this.f8439g;
                int i13 = i12 + 1;
                bArr[i12] = (byte) (i11 & 255);
                int i14 = i13 + 1;
                bArr[i13] = (byte) ((i11 >> 8) & 255);
                int i15 = i14 + 1;
                bArr[i14] = (byte) ((i11 >> 16) & 255);
                this.f8439g = i15 + 1;
                bArr[i15] = (byte) ((i11 >> 24) & 255);
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f8439g), Integer.valueOf(this.f8438f), 1), e11);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void q0(int i11, long j11) throws IOException {
            L0(i11, 1);
            r0(j11);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void r0(long j11) throws IOException {
            try {
                byte[] bArr = this.f8436d;
                int i11 = this.f8439g;
                int i12 = i11 + 1;
                bArr[i11] = (byte) (((int) j11) & 255);
                int i13 = i12 + 1;
                bArr[i12] = (byte) (((int) (j11 >> 8)) & 255);
                int i14 = i13 + 1;
                bArr[i13] = (byte) (((int) (j11 >> 16)) & 255);
                int i15 = i14 + 1;
                bArr[i14] = (byte) (((int) (j11 >> 24)) & 255);
                int i16 = i15 + 1;
                bArr[i15] = (byte) (((int) (j11 >> 32)) & 255);
                int i17 = i16 + 1;
                bArr[i16] = (byte) (((int) (j11 >> 40)) & 255);
                int i18 = i17 + 1;
                bArr[i17] = (byte) (((int) (j11 >> 48)) & 255);
                this.f8439g = i18 + 1;
                bArr[i18] = (byte) (((int) (j11 >> 56)) & 255);
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f8439g), Integer.valueOf(this.f8438f), 1), e11);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void w0(int i11, int i12) throws IOException {
            L0(i11, 0);
            x0(i12);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void x0(int i11) throws IOException {
            if (i11 >= 0) {
                N0(i11);
            } else {
                P0(i11);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void W() {
        }
    }
}
