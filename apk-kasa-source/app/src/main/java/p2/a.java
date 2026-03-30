package p2;

import com.google.android.exoplayer2.ParserException;
import java.io.IOException;
import java.util.ArrayDeque;
import k2.i;

/* JADX INFO: compiled from: DefaultEbmlReader.java */
/* JADX INFO: loaded from: classes.dex */
final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f86133a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayDeque<b> f86134b = new ArrayDeque<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f86135c = new g();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p2.b f86136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f86137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f86138f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f86139g;

    /* JADX INFO: compiled from: DefaultEbmlReader.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f86140a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f86141b;

        private b(int elementId, long elementEndPosition) {
            this.f86140a = elementId;
            this.f86141b = elementEndPosition;
        }
    }

    private long c(i input) throws IOException {
        input.i();
        while (true) {
            input.g(this.f86133a, 0, 4);
            int iC = g.c(this.f86133a[0]);
            if (iC != -1 && iC <= 4) {
                int iA = (int) g.a(this.f86133a, iC, false);
                if (this.f86136d.h(iA)) {
                    input.l(iC);
                    return iA;
                }
            }
            input.l(1);
        }
    }

    private double d(i input, int byteLength) throws IOException {
        return byteLength == 4 ? Float.intBitsToFloat((int) r0) : Double.longBitsToDouble(e(input, byteLength));
    }

    private long e(i input, int byteLength) throws IOException {
        input.readFully(this.f86133a, 0, byteLength);
        long j11 = 0;
        for (int i11 = 0; i11 < byteLength; i11++) {
            j11 = (j11 << 8) | ((long) (this.f86133a[i11] & 255));
        }
        return j11;
    }

    private static String f(i input, int byteLength) throws IOException {
        if (byteLength == 0) {
            return "";
        }
        byte[] bArr = new byte[byteLength];
        input.readFully(bArr, 0, byteLength);
        while (byteLength > 0 && bArr[byteLength - 1] == 0) {
            byteLength--;
        }
        return new String(bArr, 0, byteLength);
    }

    @Override // p2.c
    public boolean a(i input) throws IOException {
        com.google.android.exoplayer2.util.a.i(this.f86136d);
        while (true) {
            b bVarPeek = this.f86134b.peek();
            if (bVarPeek != null && input.getPosition() >= bVarPeek.f86141b) {
                this.f86136d.a(this.f86134b.pop().f86140a);
                return true;
            }
            if (this.f86137e == 0) {
                long jD = this.f86135c.d(input, true, false, 4);
                if (jD == -2) {
                    jD = c(input);
                }
                if (jD == -1) {
                    return false;
                }
                this.f86138f = (int) jD;
                this.f86137e = 1;
            }
            if (this.f86137e == 1) {
                this.f86139g = this.f86135c.d(input, false, true, 8);
                this.f86137e = 2;
            }
            int iG = this.f86136d.g(this.f86138f);
            if (iG != 0) {
                if (iG == 1) {
                    long position = input.getPosition();
                    this.f86134b.push(new b(this.f86138f, this.f86139g + position));
                    this.f86136d.f(this.f86138f, position, this.f86139g);
                    this.f86137e = 0;
                    return true;
                }
                if (iG == 2) {
                    long j11 = this.f86139g;
                    if (j11 <= 8) {
                        this.f86136d.c(this.f86138f, e(input, (int) j11));
                        this.f86137e = 0;
                        return true;
                    }
                    StringBuilder sb2 = new StringBuilder(42);
                    sb2.append("Invalid integer size: ");
                    sb2.append(j11);
                    throw ParserException.createForMalformedContainer(sb2.toString(), null);
                }
                if (iG == 3) {
                    long j12 = this.f86139g;
                    if (j12 <= 2147483647L) {
                        this.f86136d.e(this.f86138f, f(input, (int) j12));
                        this.f86137e = 0;
                        return true;
                    }
                    StringBuilder sb3 = new StringBuilder(41);
                    sb3.append("String element size: ");
                    sb3.append(j12);
                    throw ParserException.createForMalformedContainer(sb3.toString(), null);
                }
                if (iG == 4) {
                    this.f86136d.d(this.f86138f, (int) this.f86139g, input);
                    this.f86137e = 0;
                    return true;
                }
                if (iG != 5) {
                    StringBuilder sb4 = new StringBuilder(32);
                    sb4.append("Invalid element type ");
                    sb4.append(iG);
                    throw ParserException.createForMalformedContainer(sb4.toString(), null);
                }
                long j13 = this.f86139g;
                if (j13 == 4 || j13 == 8) {
                    this.f86136d.b(this.f86138f, d(input, (int) j13));
                    this.f86137e = 0;
                    return true;
                }
                StringBuilder sb5 = new StringBuilder(40);
                sb5.append("Invalid float size: ");
                sb5.append(j13);
                throw ParserException.createForMalformedContainer(sb5.toString(), null);
            }
            input.l((int) this.f86139g);
            this.f86137e = 0;
        }
    }

    @Override // p2.c
    public void b(p2.b processor) {
        this.f86136d = processor;
    }

    @Override // p2.c
    public void reset() {
        this.f86137e = 0;
        this.f86134b.clear();
        this.f86135c.e();
    }
}
