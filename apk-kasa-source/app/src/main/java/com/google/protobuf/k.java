package com.google.protobuf;

import androidx.databinding.library.baseAdapters.BR;
import com.google.protobuf.f0;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheRequest;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: CodedInputStream.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile boolean f9069e = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f9070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f9071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f9072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f9073d;

    /* JADX INFO: compiled from: CodedInputStream.java */
    private static final class b extends k {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final byte[] f9074f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f9075g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f9076h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f9077i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f9078j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f9079k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f9080l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f9081m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f9082n;

        private void W() {
            int i11 = this.f9076h + this.f9077i;
            this.f9076h = i11;
            int i12 = i11 - this.f9079k;
            int i13 = this.f9082n;
            if (i12 <= i13) {
                this.f9077i = 0;
                return;
            }
            int i14 = i12 - i13;
            this.f9077i = i14;
            this.f9076h = i11 - i14;
        }

        private void Z() throws IOException {
            if (this.f9076h - this.f9078j >= 10) {
                a0();
            } else {
                b0();
            }
        }

        private void a0() throws IOException {
            for (int i11 = 0; i11 < 10; i11++) {
                byte[] bArr = this.f9074f;
                int i12 = this.f9078j;
                this.f9078j = i12 + 1;
                if (bArr[i12] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private void b0() throws IOException {
            for (int i11 = 0; i11 < 10; i11++) {
                if (Q() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x0068, code lost:
        
            if (r2[r3] < 0) goto L34;
         */
        @Override // com.google.protobuf.k
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int A() throws java.io.IOException {
            /*
                r5 = this;
                int r0 = r5.f9078j
                int r1 = r5.f9076h
                if (r1 != r0) goto L7
                goto L6a
            L7:
                byte[] r2 = r5.f9074f
                int r3 = r0 + 1
                r0 = r2[r0]
                if (r0 < 0) goto L12
                r5.f9078j = r3
                return r0
            L12:
                int r1 = r1 - r3
                r4 = 9
                if (r1 >= r4) goto L18
                goto L6a
            L18:
                int r1 = r3 + 1
                r3 = r2[r3]
                int r3 = r3 << 7
                r0 = r0 ^ r3
                if (r0 >= 0) goto L24
                r0 = r0 ^ (-128(0xffffffffffffff80, float:NaN))
                goto L70
            L24:
                int r3 = r1 + 1
                r1 = r2[r1]
                int r1 = r1 << 14
                r0 = r0 ^ r1
                if (r0 < 0) goto L31
                r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
            L2f:
                r1 = r3
                goto L70
            L31:
                int r1 = r3 + 1
                r3 = r2[r3]
                int r3 = r3 << 21
                r0 = r0 ^ r3
                if (r0 >= 0) goto L3f
                r2 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto L70
            L3f:
                int r3 = r1 + 1
                r1 = r2[r1]
                int r4 = r1 << 28
                r0 = r0 ^ r4
                r4 = 266354560(0xfe03f80, float:2.2112565E-29)
                r0 = r0 ^ r4
                if (r1 >= 0) goto L2f
                int r1 = r3 + 1
                r3 = r2[r3]
                if (r3 >= 0) goto L70
                int r3 = r1 + 1
                r1 = r2[r1]
                if (r1 >= 0) goto L2f
                int r1 = r3 + 1
                r3 = r2[r3]
                if (r3 >= 0) goto L70
                int r3 = r1 + 1
                r1 = r2[r1]
                if (r1 >= 0) goto L2f
                int r1 = r3 + 1
                r2 = r2[r3]
                if (r2 >= 0) goto L70
            L6a:
                long r0 = r5.V()
                int r0 = (int) r0
                return r0
            L70:
                r5.f9078j = r1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.k.b.A():int");
        }

        @Override // com.google.protobuf.k
        public int C() throws IOException {
            return S();
        }

        @Override // com.google.protobuf.k
        public long D() throws IOException {
            return T();
        }

        @Override // com.google.protobuf.k
        public int E() throws IOException {
            return k.b(A());
        }

        @Override // com.google.protobuf.k
        public long F() throws IOException {
            return k.c(U());
        }

        @Override // com.google.protobuf.k
        public String G() throws IOException {
            int iA = A();
            if (iA > 0) {
                int i11 = this.f9076h;
                int i12 = this.f9078j;
                if (iA <= i11 - i12) {
                    String str = new String(this.f9074f, i12, iA, w.f9168a);
                    this.f9078j += iA;
                    return str;
                }
            }
            if (iA == 0) {
                return "";
            }
            if (iA < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.k
        public String H() throws IOException {
            int iA = A();
            if (iA > 0) {
                int i11 = this.f9076h;
                int i12 = this.f9078j;
                if (iA <= i11 - i12) {
                    if (!Utf8.r(this.f9074f, i12, i12 + iA)) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    int i13 = this.f9078j;
                    this.f9078j = i13 + iA;
                    return new String(this.f9074f, i13, iA, w.f9168a);
                }
            }
            if (iA == 0) {
                return "";
            }
            if (iA <= 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.k
        public int I() throws IOException {
            if (P()) {
                this.f9080l = 0;
                return 0;
            }
            int iA = A();
            this.f9080l = iA;
            if (WireFormat.a(iA) != 0) {
                return this.f9080l;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // com.google.protobuf.k
        public int J() throws IOException {
            return A();
        }

        @Override // com.google.protobuf.k
        public long K() throws IOException {
            return U();
        }

        @Override // com.google.protobuf.k
        public boolean N(int i11) throws IOException {
            int iB = WireFormat.b(i11);
            if (iB == 0) {
                Z();
                return true;
            }
            if (iB == 1) {
                Y(8);
                return true;
            }
            if (iB == 2) {
                Y(A());
                return true;
            }
            if (iB == 3) {
                X();
                a(WireFormat.c(WireFormat.a(i11), 4));
                return true;
            }
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            Y(4);
            return true;
        }

        public int O() {
            return this.f9078j - this.f9079k;
        }

        public boolean P() throws IOException {
            return this.f9078j == this.f9076h;
        }

        public byte Q() throws IOException {
            int i11 = this.f9078j;
            if (i11 == this.f9076h) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.f9074f;
            this.f9078j = i11 + 1;
            return bArr[i11];
        }

        public byte[] R(int i11) throws IOException {
            if (i11 > 0) {
                int i12 = this.f9076h;
                int i13 = this.f9078j;
                if (i11 <= i12 - i13) {
                    int i14 = i11 + i13;
                    this.f9078j = i14;
                    return Arrays.copyOfRange(this.f9074f, i13, i14);
                }
            }
            if (i11 > 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (i11 == 0) {
                return w.f9170c;
            }
            throw InvalidProtocolBufferException.negativeSize();
        }

        public int S() throws IOException {
            int i11 = this.f9078j;
            if (this.f9076h - i11 < 4) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.f9074f;
            this.f9078j = i11 + 4;
            return ((bArr[i11 + 3] & 255) << 24) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16);
        }

        public long T() throws IOException {
            int i11 = this.f9078j;
            if (this.f9076h - i11 < 8) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.f9074f;
            this.f9078j = i11 + 8;
            return ((((long) bArr[i11 + 7]) & 255) << 56) | (((long) bArr[i11]) & 255) | ((((long) bArr[i11 + 1]) & 255) << 8) | ((((long) bArr[i11 + 2]) & 255) << 16) | ((((long) bArr[i11 + 3]) & 255) << 24) | ((((long) bArr[i11 + 4]) & 255) << 32) | ((((long) bArr[i11 + 5]) & 255) << 40) | ((((long) bArr[i11 + 6]) & 255) << 48);
        }

        /* JADX WARN: Code restructure failed: missing block: B:39:0x00b4, code lost:
        
            if (r2[r0] < 0) goto L40;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public long U() throws java.io.IOException {
            /*
                r11 = this;
                int r0 = r11.f9078j
                int r1 = r11.f9076h
                if (r1 != r0) goto L8
                goto Lb6
            L8:
                byte[] r2 = r11.f9074f
                int r3 = r0 + 1
                r0 = r2[r0]
                if (r0 < 0) goto L14
                r11.f9078j = r3
                long r0 = (long) r0
                return r0
            L14:
                int r1 = r1 - r3
                r4 = 9
                if (r1 >= r4) goto L1b
                goto Lb6
            L1b:
                int r1 = r3 + 1
                r3 = r2[r3]
                int r3 = r3 << 7
                r0 = r0 ^ r3
                if (r0 >= 0) goto L29
                r0 = r0 ^ (-128(0xffffffffffffff80, float:NaN))
            L26:
                long r2 = (long) r0
                goto Lbd
            L29:
                int r3 = r1 + 1
                r1 = r2[r1]
                int r1 = r1 << 14
                r0 = r0 ^ r1
                if (r0 < 0) goto L3a
                r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
                long r0 = (long) r0
                r9 = r0
                r1 = r3
                r2 = r9
                goto Lbd
            L3a:
                int r1 = r3 + 1
                r3 = r2[r3]
                int r3 = r3 << 21
                r0 = r0 ^ r3
                if (r0 >= 0) goto L48
                r2 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto L26
            L48:
                long r3 = (long) r0
                int r0 = r1 + 1
                r1 = r2[r1]
                long r5 = (long) r1
                r1 = 28
                long r5 = r5 << r1
                long r3 = r3 ^ r5
                r5 = 0
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 < 0) goto L5f
                r1 = 266354560(0xfe03f80, double:1.315966377E-315)
            L5b:
                long r2 = r3 ^ r1
                r1 = r0
                goto Lbd
            L5f:
                int r1 = r0 + 1
                r0 = r2[r0]
                long r7 = (long) r0
                r0 = 35
                long r7 = r7 << r0
                long r3 = r3 ^ r7
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 >= 0) goto L74
                r5 = -34093383808(0xfffffff80fe03f80, double:NaN)
            L71:
                long r2 = r3 ^ r5
                goto Lbd
            L74:
                int r0 = r1 + 1
                r1 = r2[r1]
                long r7 = (long) r1
                r1 = 42
                long r7 = r7 << r1
                long r3 = r3 ^ r7
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 < 0) goto L87
                r1 = 4363953127296(0x3f80fe03f80, double:2.1560793202584E-311)
                goto L5b
            L87:
                int r1 = r0 + 1
                r0 = r2[r0]
                long r7 = (long) r0
                r0 = 49
                long r7 = r7 << r0
                long r3 = r3 ^ r7
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 >= 0) goto L9a
                r5 = -558586000294016(0xfffe03f80fe03f80, double:NaN)
                goto L71
            L9a:
                int r0 = r1 + 1
                r1 = r2[r1]
                long r7 = (long) r1
                r1 = 56
                long r7 = r7 << r1
                long r3 = r3 ^ r7
                r7 = 71499008037633920(0xfe03f80fe03f80, double:6.838959413692434E-304)
                long r3 = r3 ^ r7
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 >= 0) goto Lbb
                int r1 = r0 + 1
                r0 = r2[r0]
                long r7 = (long) r0
                int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
                if (r0 >= 0) goto Lbc
            Lb6:
                long r0 = r11.V()
                return r0
            Lbb:
                r1 = r0
            Lbc:
                r2 = r3
            Lbd:
                r11.f9078j = r1
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.k.b.U():long");
        }

        long V() throws IOException {
            long j11 = 0;
            for (int i11 = 0; i11 < 64; i11 += 7) {
                byte bQ = Q();
                j11 |= ((long) (bQ & 127)) << i11;
                if ((bQ & DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE) == 0) {
                    return j11;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        public void X() throws IOException {
            int I;
            do {
                I = I();
                if (I == 0) {
                    return;
                }
            } while (N(I));
        }

        public void Y(int i11) throws IOException {
            if (i11 >= 0) {
                int i12 = this.f9076h;
                int i13 = this.f9078j;
                if (i11 <= i12 - i13) {
                    this.f9078j = i13 + i11;
                    return;
                }
            }
            if (i11 >= 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            throw InvalidProtocolBufferException.negativeSize();
        }

        @Override // com.google.protobuf.k
        public void a(int i11) throws InvalidProtocolBufferException {
            if (this.f9080l != i11) {
                throw InvalidProtocolBufferException.invalidEndTag();
            }
        }

        @Override // com.google.protobuf.k
        public int d() {
            int i11 = this.f9082n;
            if (i11 == Integer.MAX_VALUE) {
                return -1;
            }
            return i11 - O();
        }

        @Override // com.google.protobuf.k
        public void m(int i11) {
            this.f9082n = i11;
            W();
        }

        @Override // com.google.protobuf.k
        public int n(int i11) throws InvalidProtocolBufferException {
            if (i11 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int iO = i11 + O();
            int i12 = this.f9082n;
            if (iO > i12) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f9082n = iO;
            W();
            return i12;
        }

        @Override // com.google.protobuf.k
        public boolean o() throws IOException {
            return U() != 0;
        }

        @Override // com.google.protobuf.k
        public ByteString p() throws IOException {
            int iA = A();
            if (iA > 0) {
                int i11 = this.f9076h;
                int i12 = this.f9078j;
                if (iA <= i11 - i12) {
                    ByteString byteStringWrap = (this.f9075g && this.f9081m) ? ByteString.wrap(this.f9074f, i12, iA) : ByteString.copyFrom(this.f9074f, i12, iA);
                    this.f9078j += iA;
                    return byteStringWrap;
                }
            }
            return iA == 0 ? ByteString.EMPTY : ByteString.wrap(R(iA));
        }

        @Override // com.google.protobuf.k
        public double q() throws IOException {
            return Double.longBitsToDouble(T());
        }

        @Override // com.google.protobuf.k
        public int r() throws IOException {
            return A();
        }

        @Override // com.google.protobuf.k
        public int s() throws IOException {
            return S();
        }

        @Override // com.google.protobuf.k
        public long t() throws IOException {
            return T();
        }

        @Override // com.google.protobuf.k
        public float u() throws IOException {
            return Float.intBitsToFloat(S());
        }

        @Override // com.google.protobuf.k
        public void v(int i11, f0.a aVar, s sVar) throws IOException {
            int i12 = this.f9070a;
            if (i12 >= this.f9071b) {
                throw InvalidProtocolBufferException.recursionLimitExceeded();
            }
            this.f9070a = i12 + 1;
            aVar.I(this, sVar);
            a(WireFormat.c(i11, 4));
            this.f9070a--;
        }

        @Override // com.google.protobuf.k
        public int w() throws IOException {
            return A();
        }

        @Override // com.google.protobuf.k
        public long x() throws IOException {
            return U();
        }

        @Override // com.google.protobuf.k
        public <T extends f0> T y(m0<T> m0Var, s sVar) throws IOException {
            int iA = A();
            if (this.f9070a >= this.f9071b) {
                throw InvalidProtocolBufferException.recursionLimitExceeded();
            }
            int iN = n(iA);
            this.f9070a++;
            T tK = m0Var.k(this, sVar);
            a(0);
            this.f9070a--;
            m(iN);
            return tK;
        }

        @Override // com.google.protobuf.k
        public void z(f0.a aVar, s sVar) throws IOException {
            int iA = A();
            if (this.f9070a >= this.f9071b) {
                throw InvalidProtocolBufferException.recursionLimitExceeded();
            }
            int iN = n(iA);
            this.f9070a++;
            aVar.I(this, sVar);
            a(0);
            this.f9070a--;
            m(iN);
        }

        private b(byte[] bArr, int i11, int i12, boolean z11) {
            super();
            this.f9082n = Integer.MAX_VALUE;
            this.f9074f = bArr;
            this.f9076h = i12 + i11;
            this.f9078j = i11;
            this.f9079k = i11;
            this.f9075g = z11;
        }
    }

    /* JADX INFO: compiled from: CodedInputStream.java */
    private static final class c extends k {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final InputStream f9083f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final byte[] f9084g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f9085h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f9086i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f9087j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f9088k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f9089l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f9090m;

        private ByteString P(int i11) throws IOException {
            byte[] bArrS = S(i11);
            if (bArrS != null) {
                return ByteString.wrap(bArrS);
            }
            int i12 = this.f9087j;
            int i13 = this.f9085h;
            int i14 = i13 - i12;
            this.f9089l += i13;
            this.f9087j = 0;
            this.f9085h = 0;
            List<byte[]> listT = T(i11 - i14);
            ArrayList arrayList = new ArrayList(listT.size() + 1);
            arrayList.add(ByteString.copyFrom(this.f9084g, i12, i14));
            Iterator<byte[]> it = listT.iterator();
            while (it.hasNext()) {
                arrayList.add(ByteString.wrap(it.next()));
            }
            return ByteString.copyFrom(arrayList);
        }

        private byte[] R(int i11) throws IOException {
            byte[] bArrS = S(i11);
            if (bArrS != null) {
                return bArrS;
            }
            int i12 = this.f9087j;
            int i13 = this.f9085h;
            int length = i13 - i12;
            this.f9089l += i13;
            this.f9087j = 0;
            this.f9085h = 0;
            List<byte[]> listT = T(i11 - length);
            byte[] bArr = new byte[i11];
            System.arraycopy(this.f9084g, i12, bArr, 0, length);
            for (byte[] bArr2 : listT) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        private byte[] S(int i11) throws IOException {
            if (i11 == 0) {
                return w.f9170c;
            }
            if (i11 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int i12 = this.f9089l;
            int i13 = this.f9087j;
            int i14 = i12 + i13 + i11;
            if (i14 - this.f9072c > 0) {
                throw InvalidProtocolBufferException.sizeLimitExceeded();
            }
            int i15 = this.f9090m;
            if (i14 > i15) {
                b0((i15 - i12) - i13);
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            int i16 = this.f9085h - i13;
            int i17 = i11 - i16;
            if (i17 >= 4096 && i17 > this.f9083f.available()) {
                return null;
            }
            byte[] bArr = new byte[i11];
            System.arraycopy(this.f9084g, this.f9087j, bArr, 0, i16);
            this.f9089l += this.f9085h;
            this.f9087j = 0;
            this.f9085h = 0;
            while (i16 < i11) {
                int i18 = this.f9083f.read(bArr, i16, i11 - i16);
                if (i18 == -1) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                this.f9089l += i18;
                i16 += i18;
            }
            return bArr;
        }

        private List<byte[]> T(int i11) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i11 > 0) {
                int iMin = Math.min(i11, 4096);
                byte[] bArr = new byte[iMin];
                int i12 = 0;
                while (i12 < iMin) {
                    int i13 = this.f9083f.read(bArr, i12, iMin - i12);
                    if (i13 == -1) {
                        throw InvalidProtocolBufferException.truncatedMessage();
                    }
                    this.f9089l += i13;
                    i12 += i13;
                }
                i11 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        private void Y() {
            int i11 = this.f9085h + this.f9086i;
            this.f9085h = i11;
            int i12 = this.f9089l + i11;
            int i13 = this.f9090m;
            if (i12 <= i13) {
                this.f9086i = 0;
                return;
            }
            int i14 = i12 - i13;
            this.f9086i = i14;
            this.f9085h = i11 - i14;
        }

        private void Z(int i11) throws IOException {
            if (g0(i11)) {
                return;
            }
            if (i11 <= (this.f9072c - this.f9089l) - this.f9087j) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            throw InvalidProtocolBufferException.sizeLimitExceeded();
        }

        private void c0(int i11) throws IOException {
            if (i11 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int i12 = this.f9089l;
            int i13 = this.f9087j;
            int i14 = i12 + i13 + i11;
            int i15 = this.f9090m;
            if (i14 > i15) {
                b0((i15 - i12) - i13);
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            int i16 = this.f9085h;
            int i17 = i16 - i13;
            this.f9087j = i16;
            Z(1);
            while (true) {
                int i18 = i11 - i17;
                int i19 = this.f9085h;
                if (i18 <= i19) {
                    this.f9087j = i18;
                    return;
                } else {
                    i17 += i19;
                    this.f9087j = i19;
                    Z(1);
                }
            }
        }

        private void d0() throws IOException {
            if (this.f9085h - this.f9087j >= 10) {
                e0();
            } else {
                f0();
            }
        }

        private void e0() throws IOException {
            for (int i11 = 0; i11 < 10; i11++) {
                byte[] bArr = this.f9084g;
                int i12 = this.f9087j;
                this.f9087j = i12 + 1;
                if (bArr[i12] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private void f0() throws IOException {
            for (int i11 = 0; i11 < 10; i11++) {
                if (Q() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private boolean g0(int i11) throws IOException {
            int i12 = this.f9087j;
            int i13 = i12 + i11;
            int i14 = this.f9085h;
            if (i13 <= i14) {
                throw new IllegalStateException("refillBuffer() called when " + i11 + " bytes were already available in buffer");
            }
            int i15 = this.f9072c;
            int i16 = this.f9089l;
            if (i11 > (i15 - i16) - i12 || i16 + i12 + i11 > this.f9090m) {
                return false;
            }
            if (i12 > 0) {
                if (i14 > i12) {
                    byte[] bArr = this.f9084g;
                    System.arraycopy(bArr, i12, bArr, 0, i14 - i12);
                }
                this.f9089l += i12;
                this.f9085h -= i12;
                this.f9087j = 0;
            }
            InputStream inputStream = this.f9083f;
            byte[] bArr2 = this.f9084g;
            int i17 = this.f9085h;
            int i18 = inputStream.read(bArr2, i17, Math.min(bArr2.length - i17, (this.f9072c - this.f9089l) - i17));
            if (i18 == 0 || i18 < -1 || i18 > this.f9084g.length) {
                throw new IllegalStateException("InputStream#read(byte[]) returned invalid result: " + i18 + "\nThe InputStream implementation is buggy.");
            }
            if (i18 <= 0) {
                return false;
            }
            this.f9085h += i18;
            Y();
            if (this.f9085h >= i11) {
                return true;
            }
            return g0(i11);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x0068, code lost:
        
            if (r2[r3] < 0) goto L34;
         */
        @Override // com.google.protobuf.k
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int A() throws java.io.IOException {
            /*
                r5 = this;
                int r0 = r5.f9087j
                int r1 = r5.f9085h
                if (r1 != r0) goto L7
                goto L6a
            L7:
                byte[] r2 = r5.f9084g
                int r3 = r0 + 1
                r0 = r2[r0]
                if (r0 < 0) goto L12
                r5.f9087j = r3
                return r0
            L12:
                int r1 = r1 - r3
                r4 = 9
                if (r1 >= r4) goto L18
                goto L6a
            L18:
                int r1 = r3 + 1
                r3 = r2[r3]
                int r3 = r3 << 7
                r0 = r0 ^ r3
                if (r0 >= 0) goto L24
                r0 = r0 ^ (-128(0xffffffffffffff80, float:NaN))
                goto L70
            L24:
                int r3 = r1 + 1
                r1 = r2[r1]
                int r1 = r1 << 14
                r0 = r0 ^ r1
                if (r0 < 0) goto L31
                r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
            L2f:
                r1 = r3
                goto L70
            L31:
                int r1 = r3 + 1
                r3 = r2[r3]
                int r3 = r3 << 21
                r0 = r0 ^ r3
                if (r0 >= 0) goto L3f
                r2 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto L70
            L3f:
                int r3 = r1 + 1
                r1 = r2[r1]
                int r4 = r1 << 28
                r0 = r0 ^ r4
                r4 = 266354560(0xfe03f80, float:2.2112565E-29)
                r0 = r0 ^ r4
                if (r1 >= 0) goto L2f
                int r1 = r3 + 1
                r3 = r2[r3]
                if (r3 >= 0) goto L70
                int r3 = r1 + 1
                r1 = r2[r1]
                if (r1 >= 0) goto L2f
                int r1 = r3 + 1
                r3 = r2[r3]
                if (r3 >= 0) goto L70
                int r3 = r1 + 1
                r1 = r2[r1]
                if (r1 >= 0) goto L2f
                int r1 = r3 + 1
                r2 = r2[r3]
                if (r2 >= 0) goto L70
            L6a:
                long r0 = r5.X()
                int r0 = (int) r0
                return r0
            L70:
                r5.f9087j = r1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.k.c.A():int");
        }

        @Override // com.google.protobuf.k
        public int C() throws IOException {
            return U();
        }

        @Override // com.google.protobuf.k
        public long D() throws IOException {
            return V();
        }

        @Override // com.google.protobuf.k
        public int E() throws IOException {
            return k.b(A());
        }

        @Override // com.google.protobuf.k
        public long F() throws IOException {
            return k.c(W());
        }

        @Override // com.google.protobuf.k
        public String G() throws IOException {
            int iA = A();
            if (iA > 0) {
                int i11 = this.f9085h;
                int i12 = this.f9087j;
                if (iA <= i11 - i12) {
                    String str = new String(this.f9084g, i12, iA, w.f9168a);
                    this.f9087j += iA;
                    return str;
                }
            }
            if (iA == 0) {
                return "";
            }
            if (iA > this.f9085h) {
                return new String(R(iA), w.f9168a);
            }
            Z(iA);
            String str2 = new String(this.f9084g, this.f9087j, iA, w.f9168a);
            this.f9087j += iA;
            return str2;
        }

        @Override // com.google.protobuf.k
        public String H() throws IOException {
            byte[] bArrR;
            int iA = A();
            int i11 = this.f9087j;
            int i12 = this.f9085h;
            if (iA <= i12 - i11 && iA > 0) {
                bArrR = this.f9084g;
                this.f9087j = i11 + iA;
            } else {
                if (iA == 0) {
                    return "";
                }
                i11 = 0;
                if (iA <= i12) {
                    Z(iA);
                    bArrR = this.f9084g;
                    this.f9087j = iA + 0;
                } else {
                    bArrR = R(iA);
                }
            }
            if (Utf8.r(bArrR, i11, i11 + iA)) {
                return new String(bArrR, i11, iA, w.f9168a);
            }
            throw InvalidProtocolBufferException.invalidUtf8();
        }

        @Override // com.google.protobuf.k
        public int I() throws IOException {
            if (O()) {
                this.f9088k = 0;
                return 0;
            }
            int iA = A();
            this.f9088k = iA;
            if (WireFormat.a(iA) != 0) {
                return this.f9088k;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // com.google.protobuf.k
        public int J() throws IOException {
            return A();
        }

        @Override // com.google.protobuf.k
        public long K() throws IOException {
            return W();
        }

        @Override // com.google.protobuf.k
        public boolean N(int i11) throws IOException {
            int iB = WireFormat.b(i11);
            if (iB == 0) {
                d0();
                return true;
            }
            if (iB == 1) {
                b0(8);
                return true;
            }
            if (iB == 2) {
                b0(A());
                return true;
            }
            if (iB == 3) {
                a0();
                a(WireFormat.c(WireFormat.a(i11), 4));
                return true;
            }
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            b0(4);
            return true;
        }

        public boolean O() throws IOException {
            return this.f9087j == this.f9085h && !g0(1);
        }

        public byte Q() throws IOException {
            if (this.f9087j == this.f9085h) {
                Z(1);
            }
            byte[] bArr = this.f9084g;
            int i11 = this.f9087j;
            this.f9087j = i11 + 1;
            return bArr[i11];
        }

        public int U() throws IOException {
            int i11 = this.f9087j;
            if (this.f9085h - i11 < 4) {
                Z(4);
                i11 = this.f9087j;
            }
            byte[] bArr = this.f9084g;
            this.f9087j = i11 + 4;
            return ((bArr[i11 + 3] & 255) << 24) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16);
        }

        public long V() throws IOException {
            int i11 = this.f9087j;
            if (this.f9085h - i11 < 8) {
                Z(8);
                i11 = this.f9087j;
            }
            byte[] bArr = this.f9084g;
            this.f9087j = i11 + 8;
            return ((((long) bArr[i11 + 7]) & 255) << 56) | (((long) bArr[i11]) & 255) | ((((long) bArr[i11 + 1]) & 255) << 8) | ((((long) bArr[i11 + 2]) & 255) << 16) | ((((long) bArr[i11 + 3]) & 255) << 24) | ((((long) bArr[i11 + 4]) & 255) << 32) | ((((long) bArr[i11 + 5]) & 255) << 40) | ((((long) bArr[i11 + 6]) & 255) << 48);
        }

        /* JADX WARN: Code restructure failed: missing block: B:39:0x00b4, code lost:
        
            if (r2[r0] < 0) goto L40;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public long W() throws java.io.IOException {
            /*
                r11 = this;
                int r0 = r11.f9087j
                int r1 = r11.f9085h
                if (r1 != r0) goto L8
                goto Lb6
            L8:
                byte[] r2 = r11.f9084g
                int r3 = r0 + 1
                r0 = r2[r0]
                if (r0 < 0) goto L14
                r11.f9087j = r3
                long r0 = (long) r0
                return r0
            L14:
                int r1 = r1 - r3
                r4 = 9
                if (r1 >= r4) goto L1b
                goto Lb6
            L1b:
                int r1 = r3 + 1
                r3 = r2[r3]
                int r3 = r3 << 7
                r0 = r0 ^ r3
                if (r0 >= 0) goto L29
                r0 = r0 ^ (-128(0xffffffffffffff80, float:NaN))
            L26:
                long r2 = (long) r0
                goto Lbd
            L29:
                int r3 = r1 + 1
                r1 = r2[r1]
                int r1 = r1 << 14
                r0 = r0 ^ r1
                if (r0 < 0) goto L3a
                r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
                long r0 = (long) r0
                r9 = r0
                r1 = r3
                r2 = r9
                goto Lbd
            L3a:
                int r1 = r3 + 1
                r3 = r2[r3]
                int r3 = r3 << 21
                r0 = r0 ^ r3
                if (r0 >= 0) goto L48
                r2 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto L26
            L48:
                long r3 = (long) r0
                int r0 = r1 + 1
                r1 = r2[r1]
                long r5 = (long) r1
                r1 = 28
                long r5 = r5 << r1
                long r3 = r3 ^ r5
                r5 = 0
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 < 0) goto L5f
                r1 = 266354560(0xfe03f80, double:1.315966377E-315)
            L5b:
                long r2 = r3 ^ r1
                r1 = r0
                goto Lbd
            L5f:
                int r1 = r0 + 1
                r0 = r2[r0]
                long r7 = (long) r0
                r0 = 35
                long r7 = r7 << r0
                long r3 = r3 ^ r7
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 >= 0) goto L74
                r5 = -34093383808(0xfffffff80fe03f80, double:NaN)
            L71:
                long r2 = r3 ^ r5
                goto Lbd
            L74:
                int r0 = r1 + 1
                r1 = r2[r1]
                long r7 = (long) r1
                r1 = 42
                long r7 = r7 << r1
                long r3 = r3 ^ r7
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 < 0) goto L87
                r1 = 4363953127296(0x3f80fe03f80, double:2.1560793202584E-311)
                goto L5b
            L87:
                int r1 = r0 + 1
                r0 = r2[r0]
                long r7 = (long) r0
                r0 = 49
                long r7 = r7 << r0
                long r3 = r3 ^ r7
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 >= 0) goto L9a
                r5 = -558586000294016(0xfffe03f80fe03f80, double:NaN)
                goto L71
            L9a:
                int r0 = r1 + 1
                r1 = r2[r1]
                long r7 = (long) r1
                r1 = 56
                long r7 = r7 << r1
                long r3 = r3 ^ r7
                r7 = 71499008037633920(0xfe03f80fe03f80, double:6.838959413692434E-304)
                long r3 = r3 ^ r7
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 >= 0) goto Lbb
                int r1 = r0 + 1
                r0 = r2[r0]
                long r7 = (long) r0
                int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
                if (r0 >= 0) goto Lbc
            Lb6:
                long r0 = r11.X()
                return r0
            Lbb:
                r1 = r0
            Lbc:
                r2 = r3
            Lbd:
                r11.f9087j = r1
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.k.c.W():long");
        }

        long X() throws IOException {
            long j11 = 0;
            for (int i11 = 0; i11 < 64; i11 += 7) {
                byte bQ = Q();
                j11 |= ((long) (bQ & 127)) << i11;
                if ((bQ & DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE) == 0) {
                    return j11;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        @Override // com.google.protobuf.k
        public void a(int i11) throws InvalidProtocolBufferException {
            if (this.f9088k != i11) {
                throw InvalidProtocolBufferException.invalidEndTag();
            }
        }

        public void a0() throws IOException {
            int I;
            do {
                I = I();
                if (I == 0) {
                    return;
                }
            } while (N(I));
        }

        public void b0(int i11) throws IOException {
            int i12 = this.f9085h;
            int i13 = this.f9087j;
            if (i11 > i12 - i13 || i11 < 0) {
                c0(i11);
            } else {
                this.f9087j = i13 + i11;
            }
        }

        @Override // com.google.protobuf.k
        public int d() {
            int i11 = this.f9090m;
            if (i11 == Integer.MAX_VALUE) {
                return -1;
            }
            return i11 - (this.f9089l + this.f9087j);
        }

        @Override // com.google.protobuf.k
        public void m(int i11) {
            this.f9090m = i11;
            Y();
        }

        @Override // com.google.protobuf.k
        public int n(int i11) throws InvalidProtocolBufferException {
            if (i11 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int i12 = i11 + this.f9089l + this.f9087j;
            int i13 = this.f9090m;
            if (i12 > i13) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f9090m = i12;
            Y();
            return i13;
        }

        @Override // com.google.protobuf.k
        public boolean o() throws IOException {
            return W() != 0;
        }

        @Override // com.google.protobuf.k
        public ByteString p() throws IOException {
            int iA = A();
            int i11 = this.f9085h;
            int i12 = this.f9087j;
            if (iA > i11 - i12 || iA <= 0) {
                return iA == 0 ? ByteString.EMPTY : P(iA);
            }
            ByteString byteStringCopyFrom = ByteString.copyFrom(this.f9084g, i12, iA);
            this.f9087j += iA;
            return byteStringCopyFrom;
        }

        @Override // com.google.protobuf.k
        public double q() throws IOException {
            return Double.longBitsToDouble(V());
        }

        @Override // com.google.protobuf.k
        public int r() throws IOException {
            return A();
        }

        @Override // com.google.protobuf.k
        public int s() throws IOException {
            return U();
        }

        @Override // com.google.protobuf.k
        public long t() throws IOException {
            return V();
        }

        @Override // com.google.protobuf.k
        public float u() throws IOException {
            return Float.intBitsToFloat(U());
        }

        @Override // com.google.protobuf.k
        public void v(int i11, f0.a aVar, s sVar) throws IOException {
            int i12 = this.f9070a;
            if (i12 >= this.f9071b) {
                throw InvalidProtocolBufferException.recursionLimitExceeded();
            }
            this.f9070a = i12 + 1;
            aVar.I(this, sVar);
            a(WireFormat.c(i11, 4));
            this.f9070a--;
        }

        @Override // com.google.protobuf.k
        public int w() throws IOException {
            return A();
        }

        @Override // com.google.protobuf.k
        public long x() throws IOException {
            return W();
        }

        @Override // com.google.protobuf.k
        public <T extends f0> T y(m0<T> m0Var, s sVar) throws IOException {
            int iA = A();
            if (this.f9070a >= this.f9071b) {
                throw InvalidProtocolBufferException.recursionLimitExceeded();
            }
            int iN = n(iA);
            this.f9070a++;
            T tK = m0Var.k(this, sVar);
            a(0);
            this.f9070a--;
            m(iN);
            return tK;
        }

        @Override // com.google.protobuf.k
        public void z(f0.a aVar, s sVar) throws IOException {
            int iA = A();
            if (this.f9070a >= this.f9071b) {
                throw InvalidProtocolBufferException.recursionLimitExceeded();
            }
            int iN = n(iA);
            this.f9070a++;
            aVar.I(this, sVar);
            a(0);
            this.f9070a--;
            m(iN);
        }

        private c(InputStream inputStream, int i11) {
            super();
            this.f9090m = Integer.MAX_VALUE;
            w.b(inputStream, "input");
            this.f9083f = inputStream;
            this.f9084g = new byte[i11];
            this.f9085h = 0;
            this.f9087j = 0;
            this.f9089l = 0;
        }
    }

    /* JADX INFO: compiled from: CodedInputStream.java */
    private static final class d extends k {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final ByteBuffer f9091f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f9092g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final long f9093h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f9094i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f9095j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f9096k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f9097l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f9098m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f9099n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f9100o;

        private int O(long j11) {
            return (int) (j11 - this.f9093h);
        }

        static boolean R() {
            return d1.p();
        }

        private void X() {
            long j11 = this.f9094i + ((long) this.f9097l);
            this.f9094i = j11;
            int i11 = (int) (j11 - this.f9096k);
            int i12 = this.f9100o;
            if (i11 <= i12) {
                this.f9097l = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f9097l = i13;
            this.f9094i = j11 - ((long) i13);
        }

        private int Y() {
            return (int) (this.f9094i - this.f9095j);
        }

        private void b0() throws IOException {
            if (Y() >= 10) {
                c0();
            } else {
                d0();
            }
        }

        private void c0() throws IOException {
            for (int i11 = 0; i11 < 10; i11++) {
                long j11 = this.f9095j;
                this.f9095j = 1 + j11;
                if (d1.i(j11) >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private void d0() throws IOException {
            for (int i11 = 0; i11 < 10; i11++) {
                if (S() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private ByteBuffer e0(long j11, long j12) throws IOException {
            int iPosition = this.f9091f.position();
            int iLimit = this.f9091f.limit();
            try {
                try {
                    this.f9091f.position(O(j11));
                    this.f9091f.limit(O(j12));
                    return this.f9091f.slice();
                } catch (IllegalArgumentException unused) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
            } finally {
                this.f9091f.position(iPosition);
                this.f9091f.limit(iLimit);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x0083, code lost:
        
            if (com.google.protobuf.d1.i(r4) < 0) goto L34;
         */
        @Override // com.google.protobuf.k
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int A() throws java.io.IOException {
            /*
                r10 = this;
                long r0 = r10.f9095j
                long r2 = r10.f9094i
                int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r2 != 0) goto La
                goto L85
            La:
                r2 = 1
                long r4 = r0 + r2
                byte r0 = com.google.protobuf.d1.i(r0)
                if (r0 < 0) goto L17
                r10.f9095j = r4
                return r0
            L17:
                long r6 = r10.f9094i
                long r6 = r6 - r4
                r8 = 9
                int r1 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                if (r1 >= 0) goto L21
                goto L85
            L21:
                long r6 = r4 + r2
                byte r1 = com.google.protobuf.d1.i(r4)
                int r1 = r1 << 7
                r0 = r0 ^ r1
                if (r0 >= 0) goto L2f
                r0 = r0 ^ (-128(0xffffffffffffff80, float:NaN))
                goto L8b
            L2f:
                long r4 = r6 + r2
                byte r1 = com.google.protobuf.d1.i(r6)
                int r1 = r1 << 14
                r0 = r0 ^ r1
                if (r0 < 0) goto L3e
                r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
            L3c:
                r6 = r4
                goto L8b
            L3e:
                long r6 = r4 + r2
                byte r1 = com.google.protobuf.d1.i(r4)
                int r1 = r1 << 21
                r0 = r0 ^ r1
                if (r0 >= 0) goto L4e
                r1 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r1
                goto L8b
            L4e:
                long r4 = r6 + r2
                byte r1 = com.google.protobuf.d1.i(r6)
                int r6 = r1 << 28
                r0 = r0 ^ r6
                r6 = 266354560(0xfe03f80, float:2.2112565E-29)
                r0 = r0 ^ r6
                if (r1 >= 0) goto L3c
                long r6 = r4 + r2
                byte r1 = com.google.protobuf.d1.i(r4)
                if (r1 >= 0) goto L8b
                long r4 = r6 + r2
                byte r1 = com.google.protobuf.d1.i(r6)
                if (r1 >= 0) goto L3c
                long r6 = r4 + r2
                byte r1 = com.google.protobuf.d1.i(r4)
                if (r1 >= 0) goto L8b
                long r4 = r6 + r2
                byte r1 = com.google.protobuf.d1.i(r6)
                if (r1 >= 0) goto L3c
                long r6 = r4 + r2
                byte r1 = com.google.protobuf.d1.i(r4)
                if (r1 >= 0) goto L8b
            L85:
                long r0 = r10.W()
                int r0 = (int) r0
                return r0
            L8b:
                r10.f9095j = r6
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.k.d.A():int");
        }

        @Override // com.google.protobuf.k
        public int C() throws IOException {
            return T();
        }

        @Override // com.google.protobuf.k
        public long D() throws IOException {
            return U();
        }

        @Override // com.google.protobuf.k
        public int E() throws IOException {
            return k.b(A());
        }

        @Override // com.google.protobuf.k
        public long F() throws IOException {
            return k.c(V());
        }

        @Override // com.google.protobuf.k
        public String G() throws IOException {
            int iA = A();
            if (iA <= 0 || iA > Y()) {
                if (iA == 0) {
                    return "";
                }
                if (iA < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = new byte[iA];
            long j11 = iA;
            d1.f(this.f9095j, bArr, 0L, j11);
            String str = new String(bArr, w.f9168a);
            this.f9095j += j11;
            return str;
        }

        @Override // com.google.protobuf.k
        public String H() throws IOException {
            int iA = A();
            if (iA <= 0 || iA > Y()) {
                if (iA == 0) {
                    return "";
                }
                if (iA <= 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = new byte[iA];
            long j11 = iA;
            d1.f(this.f9095j, bArr, 0L, j11);
            if (!Utf8.q(bArr)) {
                throw InvalidProtocolBufferException.invalidUtf8();
            }
            String str = new String(bArr, w.f9168a);
            this.f9095j += j11;
            return str;
        }

        @Override // com.google.protobuf.k
        public int I() throws IOException {
            if (Q()) {
                this.f9098m = 0;
                return 0;
            }
            int iA = A();
            this.f9098m = iA;
            if (WireFormat.a(iA) != 0) {
                return this.f9098m;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // com.google.protobuf.k
        public int J() throws IOException {
            return A();
        }

        @Override // com.google.protobuf.k
        public long K() throws IOException {
            return V();
        }

        @Override // com.google.protobuf.k
        public boolean N(int i11) throws IOException {
            int iB = WireFormat.b(i11);
            if (iB == 0) {
                b0();
                return true;
            }
            if (iB == 1) {
                a0(8);
                return true;
            }
            if (iB == 2) {
                a0(A());
                return true;
            }
            if (iB == 3) {
                Z();
                a(WireFormat.c(WireFormat.a(i11), 4));
                return true;
            }
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            a0(4);
            return true;
        }

        public int P() {
            return (int) (this.f9095j - this.f9096k);
        }

        public boolean Q() throws IOException {
            return this.f9095j == this.f9094i;
        }

        public byte S() throws IOException {
            long j11 = this.f9095j;
            if (j11 == this.f9094i) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f9095j = 1 + j11;
            return d1.i(j11);
        }

        public int T() throws IOException {
            long j11 = this.f9095j;
            if (this.f9094i - j11 < 4) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f9095j = 4 + j11;
            return ((d1.i(j11 + 3) & 255) << 24) | (d1.i(j11) & 255) | ((d1.i(1 + j11) & 255) << 8) | ((d1.i(2 + j11) & 255) << 16);
        }

        public long U() throws IOException {
            long j11 = this.f9095j;
            if (this.f9094i - j11 < 8) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f9095j = 8 + j11;
            return ((((long) d1.i(j11 + 7)) & 255) << 56) | (((long) d1.i(j11)) & 255) | ((((long) d1.i(1 + j11)) & 255) << 8) | ((((long) d1.i(2 + j11)) & 255) << 16) | ((((long) d1.i(3 + j11)) & 255) << 24) | ((((long) d1.i(4 + j11)) & 255) << 32) | ((((long) d1.i(5 + j11)) & 255) << 40) | ((((long) d1.i(6 + j11)) & 255) << 48);
        }

        public long V() throws IOException {
            long jI;
            long j11;
            long j12;
            int i11;
            long j13 = this.f9095j;
            if (this.f9094i != j13) {
                long j14 = j13 + 1;
                byte bI = d1.i(j13);
                if (bI >= 0) {
                    this.f9095j = j14;
                    return bI;
                }
                if (this.f9094i - j14 >= 9) {
                    long j15 = j14 + 1;
                    int i12 = bI ^ (d1.i(j14) << 7);
                    if (i12 >= 0) {
                        long j16 = j15 + 1;
                        int i13 = i12 ^ (d1.i(j15) << 14);
                        if (i13 >= 0) {
                            jI = i13 ^ 16256;
                        } else {
                            j15 = j16 + 1;
                            int i14 = i13 ^ (d1.i(j16) << BinaryMemcacheOpcodes.INCREMENTQ);
                            if (i14 < 0) {
                                i11 = i14 ^ (-2080896);
                            } else {
                                j16 = j15 + 1;
                                long jI2 = ((long) i14) ^ (((long) d1.i(j15)) << 28);
                                if (jI2 < 0) {
                                    long j17 = j16 + 1;
                                    long jI3 = jI2 ^ (((long) d1.i(j16)) << 35);
                                    if (jI3 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        j16 = j17 + 1;
                                        jI2 = jI3 ^ (((long) d1.i(j17)) << 42);
                                        if (jI2 >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            j17 = j16 + 1;
                                            jI3 = jI2 ^ (((long) d1.i(j16)) << 49);
                                            if (jI3 >= 0) {
                                                j16 = j17 + 1;
                                                jI = (jI3 ^ (((long) d1.i(j17)) << 56)) ^ 71499008037633920L;
                                                if (jI < 0) {
                                                    long j18 = 1 + j16;
                                                    if (d1.i(j16) >= 0) {
                                                        j15 = j18;
                                                    }
                                                }
                                                this.f9095j = j15;
                                                return jI;
                                            }
                                            j11 = -558586000294016L;
                                        }
                                    }
                                    jI = jI3 ^ j11;
                                    j15 = j17;
                                    this.f9095j = j15;
                                    return jI;
                                }
                                j12 = 266354560;
                                jI = jI2 ^ j12;
                            }
                        }
                        j15 = j16;
                        this.f9095j = j15;
                        return jI;
                    }
                    i11 = i12 ^ (-128);
                    jI = i11;
                    this.f9095j = j15;
                    return jI;
                }
            }
            return W();
        }

        long W() throws IOException {
            long j11 = 0;
            for (int i11 = 0; i11 < 64; i11 += 7) {
                byte bS = S();
                j11 |= ((long) (bS & 127)) << i11;
                if ((bS & DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE) == 0) {
                    return j11;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        public void Z() throws IOException {
            int I;
            do {
                I = I();
                if (I == 0) {
                    return;
                }
            } while (N(I));
        }

        @Override // com.google.protobuf.k
        public void a(int i11) throws InvalidProtocolBufferException {
            if (this.f9098m != i11) {
                throw InvalidProtocolBufferException.invalidEndTag();
            }
        }

        public void a0(int i11) throws IOException {
            if (i11 >= 0 && i11 <= Y()) {
                this.f9095j += (long) i11;
            } else {
                if (i11 >= 0) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                throw InvalidProtocolBufferException.negativeSize();
            }
        }

        @Override // com.google.protobuf.k
        public int d() {
            int i11 = this.f9100o;
            if (i11 == Integer.MAX_VALUE) {
                return -1;
            }
            return i11 - P();
        }

        @Override // com.google.protobuf.k
        public void m(int i11) {
            this.f9100o = i11;
            X();
        }

        @Override // com.google.protobuf.k
        public int n(int i11) throws InvalidProtocolBufferException {
            if (i11 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int iP = i11 + P();
            int i12 = this.f9100o;
            if (iP > i12) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f9100o = iP;
            X();
            return i12;
        }

        @Override // com.google.protobuf.k
        public boolean o() throws IOException {
            return V() != 0;
        }

        @Override // com.google.protobuf.k
        public ByteString p() throws IOException {
            int iA = A();
            if (iA <= 0 || iA > Y()) {
                if (iA == 0) {
                    return ByteString.EMPTY;
                }
                if (iA < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (this.f9092g && this.f9099n) {
                long j11 = this.f9095j;
                long j12 = iA;
                ByteBuffer byteBufferE0 = e0(j11, j11 + j12);
                this.f9095j += j12;
                return ByteString.wrap(byteBufferE0);
            }
            byte[] bArr = new byte[iA];
            long j13 = iA;
            d1.f(this.f9095j, bArr, 0L, j13);
            this.f9095j += j13;
            return ByteString.wrap(bArr);
        }

        @Override // com.google.protobuf.k
        public double q() throws IOException {
            return Double.longBitsToDouble(U());
        }

        @Override // com.google.protobuf.k
        public int r() throws IOException {
            return A();
        }

        @Override // com.google.protobuf.k
        public int s() throws IOException {
            return T();
        }

        @Override // com.google.protobuf.k
        public long t() throws IOException {
            return U();
        }

        @Override // com.google.protobuf.k
        public float u() throws IOException {
            return Float.intBitsToFloat(T());
        }

        @Override // com.google.protobuf.k
        public void v(int i11, f0.a aVar, s sVar) throws IOException {
            int i12 = this.f9070a;
            if (i12 >= this.f9071b) {
                throw InvalidProtocolBufferException.recursionLimitExceeded();
            }
            this.f9070a = i12 + 1;
            aVar.I(this, sVar);
            a(WireFormat.c(i11, 4));
            this.f9070a--;
        }

        @Override // com.google.protobuf.k
        public int w() throws IOException {
            return A();
        }

        @Override // com.google.protobuf.k
        public long x() throws IOException {
            return V();
        }

        @Override // com.google.protobuf.k
        public <T extends f0> T y(m0<T> m0Var, s sVar) throws IOException {
            int iA = A();
            if (this.f9070a >= this.f9071b) {
                throw InvalidProtocolBufferException.recursionLimitExceeded();
            }
            int iN = n(iA);
            this.f9070a++;
            T tK = m0Var.k(this, sVar);
            a(0);
            this.f9070a--;
            m(iN);
            return tK;
        }

        @Override // com.google.protobuf.k
        public void z(f0.a aVar, s sVar) throws IOException {
            int iA = A();
            if (this.f9070a >= this.f9071b) {
                throw InvalidProtocolBufferException.recursionLimitExceeded();
            }
            int iN = n(iA);
            this.f9070a++;
            aVar.I(this, sVar);
            a(0);
            this.f9070a--;
            m(iN);
        }

        private d(ByteBuffer byteBuffer, boolean z11) {
            super();
            this.f9100o = Integer.MAX_VALUE;
            this.f9091f = byteBuffer;
            long jB = d1.b(byteBuffer);
            this.f9093h = jB;
            this.f9094i = ((long) byteBuffer.limit()) + jB;
            long jPosition = jB + ((long) byteBuffer.position());
            this.f9095j = jPosition;
            this.f9096k = jPosition;
            this.f9092g = z11;
        }
    }

    public static int B(int i11, InputStream inputStream) throws IOException {
        if ((i11 & 128) == 0) {
            return i11;
        }
        int i12 = i11 & BR.liveTagVisible;
        int i13 = 7;
        while (i13 < 32) {
            int i14 = inputStream.read();
            if (i14 == -1) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            i12 |= (i14 & BR.liveTagVisible) << i13;
            if ((i14 & 128) == 0) {
                return i12;
            }
            i13 += 7;
        }
        while (i13 < 64) {
            int i15 = inputStream.read();
            if (i15 == -1) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if ((i15 & 128) == 0) {
                return i12;
            }
            i13 += 7;
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }

    public static int b(int i11) {
        return (-(i11 & 1)) ^ (i11 >>> 1);
    }

    public static long c(long j11) {
        return (-(j11 & 1)) ^ (j11 >>> 1);
    }

    static boolean e() {
        return f9069e;
    }

    public static k f(InputStream inputStream) {
        return g(inputStream, 4096);
    }

    static k g(InputStream inputStream, int i11) {
        return inputStream == null ? j(w.f9170c) : new c(inputStream, i11);
    }

    public static k h(ByteBuffer byteBuffer) {
        return i(byteBuffer, false);
    }

    static k i(ByteBuffer byteBuffer, boolean z11) {
        if (byteBuffer.hasArray()) {
            return l(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), z11);
        }
        if (byteBuffer.isDirect() && d.R()) {
            return new d(byteBuffer, z11);
        }
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.duplicate().get(bArr);
        return l(bArr, 0, iRemaining, true);
    }

    public static k j(byte[] bArr) {
        return k(bArr, 0, bArr.length);
    }

    public static k k(byte[] bArr, int i11, int i12) {
        return l(bArr, i11, i12, false);
    }

    static k l(byte[] bArr, int i11, int i12, boolean z11) {
        b bVar = new b(bArr, i11, i12, z11);
        try {
            bVar.n(i12);
            return bVar;
        } catch (InvalidProtocolBufferException e11) {
            throw new IllegalArgumentException(e11);
        }
    }

    public abstract int A() throws IOException;

    public abstract int C() throws IOException;

    public abstract long D() throws IOException;

    public abstract int E() throws IOException;

    public abstract long F() throws IOException;

    public abstract String G() throws IOException;

    public abstract String H() throws IOException;

    public abstract int I() throws IOException;

    public abstract int J() throws IOException;

    public abstract long K() throws IOException;

    final boolean L() {
        return this.f9073d;
    }

    final boolean M() {
        if (this.f9073d) {
            return true;
        }
        return f9069e;
    }

    public abstract boolean N(int i11) throws IOException;

    public abstract void a(int i11) throws InvalidProtocolBufferException;

    public abstract int d();

    public abstract void m(int i11);

    public abstract int n(int i11) throws InvalidProtocolBufferException;

    public abstract boolean o() throws IOException;

    public abstract ByteString p() throws IOException;

    public abstract double q() throws IOException;

    public abstract int r() throws IOException;

    public abstract int s() throws IOException;

    public abstract long t() throws IOException;

    public abstract float u() throws IOException;

    public abstract void v(int i11, f0.a aVar, s sVar) throws IOException;

    public abstract int w() throws IOException;

    public abstract long x() throws IOException;

    public abstract <T extends f0> T y(m0<T> m0Var, s sVar) throws IOException;

    public abstract void z(f0.a aVar, s sVar) throws IOException;

    private k() {
        this.f9071b = 100;
        this.f9072c = Integer.MAX_VALUE;
        this.f9073d = false;
    }
}
