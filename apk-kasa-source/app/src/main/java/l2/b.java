package l2;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.s0;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import k2.d;
import k2.h;
import k2.i;
import k2.j;
import k2.m;
import k2.v;
import k2.w;
import k2.y;

/* JADX INFO: compiled from: AmrExtractor.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements h {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f81684r;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f81687u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f81688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f81689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f81690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f81691d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f81692e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f81693f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f81694g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f81695h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f81696i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f81697j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f81698k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private j f81699l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private y f81700m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private w f81701n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f81702o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final m f81682p = new m() { // from class: l2.a
        @Override // k2.m
        public final h[] c() {
            return b.m();
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int[] f81683q = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final byte[] f81685s = s0.g0("#!AMR\n");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final byte[] f81686t = s0.g0("#!AMR-WB\n");

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        f81684r = iArr;
        f81687u = iArr[8];
    }

    public b() {
        this(0);
    }

    private void e() {
        com.google.android.exoplayer2.util.a.i(this.f81700m);
        s0.j(this.f81699l);
    }

    private static int g(int frameSize, long durationUsPerFrame) {
        return (int) ((((long) (frameSize * 8)) * 1000000) / durationUsPerFrame);
    }

    private w h(long inputLength) {
        return new d(inputLength, this.f81695h, g(this.f81696i, 20000L), this.f81696i);
    }

    private int i(int frameType) throws ParserException {
        if (k(frameType)) {
            return this.f81690c ? f81684r[frameType] : f81683q[frameType];
        }
        String str = this.f81690c ? "WB" : "NB";
        StringBuilder sb2 = new StringBuilder(str.length() + 35);
        sb2.append("Illegal AMR ");
        sb2.append(str);
        sb2.append(" frame type ");
        sb2.append(frameType);
        throw ParserException.createForMalformedContainer(sb2.toString(), null);
    }

    private boolean j(int frameType) {
        return !this.f81690c && (frameType < 12 || frameType > 14);
    }

    private boolean k(int frameType) {
        return frameType >= 0 && frameType <= 15 && (l(frameType) || j(frameType));
    }

    private boolean l(int frameType) {
        return this.f81690c && (frameType < 10 || frameType > 13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ h[] m() {
        return new h[]{new b()};
    }

    private void n() {
        if (this.f81702o) {
            return;
        }
        this.f81702o = true;
        boolean z11 = this.f81690c;
        this.f81700m.d(new Format.b().e0(z11 ? "audio/amr-wb" : "audio/3gpp").W(f81687u).H(1).f0(z11 ? 16000 : 8000).E());
    }

    private void o(long inputLength, int sampleReadResult) {
        int i11;
        if (this.f81694g) {
            return;
        }
        if ((this.f81689b & 1) == 0 || inputLength == -1 || !((i11 = this.f81696i) == -1 || i11 == this.f81692e)) {
            w.b bVar = new w.b(-9223372036854775807L);
            this.f81701n = bVar;
            this.f81699l.g(bVar);
            this.f81694g = true;
            return;
        }
        if (this.f81697j >= 20 || sampleReadResult == -1) {
            w wVarH = h(inputLength);
            this.f81701n = wVarH;
            this.f81699l.g(wVarH);
            this.f81694g = true;
        }
    }

    private static boolean p(i input, byte[] amrSignature) throws IOException {
        input.i();
        byte[] bArr = new byte[amrSignature.length];
        input.g(bArr, 0, amrSignature.length);
        return Arrays.equals(bArr, amrSignature);
    }

    private int q(i extractorInput) throws IOException {
        extractorInput.i();
        extractorInput.g(this.f81688a, 0, 1);
        byte b11 = this.f81688a[0];
        if ((b11 & 131) <= 0) {
            return i((b11 >> 3) & 15);
        }
        StringBuilder sb2 = new StringBuilder(42);
        sb2.append("Invalid padding bits for frame header ");
        sb2.append((int) b11);
        throw ParserException.createForMalformedContainer(sb2.toString(), null);
    }

    private boolean r(i input) throws IOException {
        byte[] bArr = f81685s;
        if (p(input, bArr)) {
            this.f81690c = false;
            input.l(bArr.length);
            return true;
        }
        byte[] bArr2 = f81686t;
        if (!p(input, bArr2)) {
            return false;
        }
        this.f81690c = true;
        input.l(bArr2.length);
        return true;
    }

    private int s(i extractorInput) throws IOException {
        if (this.f81693f == 0) {
            try {
                int iQ = q(extractorInput);
                this.f81692e = iQ;
                this.f81693f = iQ;
                if (this.f81696i == -1) {
                    this.f81695h = extractorInput.getPosition();
                    this.f81696i = this.f81692e;
                }
                if (this.f81696i == this.f81692e) {
                    this.f81697j++;
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int iE = this.f81700m.e(extractorInput, this.f81693f, true);
        if (iE == -1) {
            return -1;
        }
        int i11 = this.f81693f - iE;
        this.f81693f = i11;
        if (i11 > 0) {
            return 0;
        }
        this.f81700m.a(this.f81698k + this.f81691d, 1, this.f81692e, 0, null);
        this.f81691d += 20000;
        return 0;
    }

    @Override // k2.h
    public void a(long position, long timeUs) {
        this.f81691d = 0L;
        this.f81692e = 0;
        this.f81693f = 0;
        if (position != 0) {
            w wVar = this.f81701n;
            if (wVar instanceof d) {
                this.f81698k = ((d) wVar).b(position);
                return;
            }
        }
        this.f81698k = 0L;
    }

    @Override // k2.h
    public void b(j output) {
        this.f81699l = output;
        this.f81700m = output.m(0, 1);
        output.l();
    }

    @Override // k2.h
    public boolean c(i input) throws IOException {
        return r(input);
    }

    @Override // k2.h
    public int f(i input, v seekPosition) throws IOException {
        e();
        if (input.getPosition() == 0 && !r(input)) {
            throw ParserException.createForMalformedContainer("Could not find AMR header.", null);
        }
        n();
        int iS = s(input);
        o(input.getLength(), iS);
        return iS;
    }

    public b(int flags) {
        this.f81689b = flags;
        this.f81688a = new byte[1];
        this.f81696i = -1;
    }

    @Override // k2.h
    public void release() {
    }
}
