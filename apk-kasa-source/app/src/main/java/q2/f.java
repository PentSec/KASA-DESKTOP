package q2;

import androidx.annotation.Nullable;
import androidx.databinding.library.baseAdapters.BR;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.k0;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.s0;
import java.io.EOFException;
import java.io.IOException;
import k2.j;
import k2.m;
import k2.s;
import k2.t;
import k2.v;
import k2.y;
import q2.g;
import z2.b;

/* JADX INFO: compiled from: Mp3Extractor.java */
/* JADX INFO: loaded from: classes.dex */
public final class f implements k2.h {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final m f86888u = new m() { // from class: q2.d
        @Override // k2.m
        public final k2.h[] c() {
            return f.o();
        }
    };

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final b.a f86889v = new b.a() { // from class: q2.e
        @Override // z2.b.a
        public final boolean a(int i11, int i12, int i13, int i14, int i15) {
            return f.p(i11, i12, i13, i14, i15);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f86890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f86891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d0 f86892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k0.a f86893d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s f86894e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final t f86895f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final y f86896g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private j f86897h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private y f86898i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private y f86899j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f86900k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    private Metadata f86901l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f86902m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f86903n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f86904o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f86905p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private g f86906q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f86907r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f86908s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f86909t;

    public f() {
        this(0);
    }

    private void g() {
        com.google.android.exoplayer2.util.a.i(this.f86898i);
        s0.j(this.f86897h);
    }

    private g h(k2.i input) throws IOException {
        long jL;
        long jG;
        g gVarR = r(input);
        c cVarQ = q(this.f86901l, input.getPosition());
        if (this.f86907r) {
            return new g.a();
        }
        if ((this.f86890a & 2) != 0) {
            if (cVarQ != null) {
                jL = cVarQ.i();
                jG = cVarQ.g();
            } else if (gVarR != null) {
                jL = gVarR.i();
                jG = gVarR.g();
            } else {
                jL = l(this.f86901l);
                jG = -1;
            }
            gVarR = new b(jL, input.getPosition(), jG);
        } else if (cVarQ != null) {
            gVarR = cVarQ;
        } else if (gVarR == null) {
            gVarR = null;
        }
        return (gVarR == null || !(gVarR.e() || (this.f86890a & 1) == 0)) ? k(input) : gVarR;
    }

    private long i(long samplesRead) {
        return this.f86902m + ((samplesRead * 1000000) / ((long) this.f86893d.f4216d));
    }

    private g k(k2.i input) throws IOException {
        input.g(this.f86892c.d(), 0, 4);
        this.f86892c.P(0);
        this.f86893d.a(this.f86892c.n());
        return new a(input.getLength(), input.getPosition(), this.f86893d);
    }

    private static long l(@Nullable Metadata metadata) {
        if (metadata == null) {
            return -9223372036854775807L;
        }
        int iD = metadata.d();
        for (int i11 = 0; i11 < iD; i11++) {
            Metadata.Entry entryC = metadata.c(i11);
            if (entryC instanceof TextInformationFrame) {
                TextInformationFrame textInformationFrame = (TextInformationFrame) entryC;
                if (textInformationFrame.f4943a.equals("TLEN")) {
                    return com.google.android.exoplayer2.i.d(Long.parseLong(textInformationFrame.f4955c));
                }
            }
        }
        return -9223372036854775807L;
    }

    private static int m(d0 frame, int xingBase) {
        if (frame.f() >= xingBase + 4) {
            frame.P(xingBase);
            int iN = frame.n();
            if (iN == 1483304551 || iN == 1231971951) {
                return iN;
            }
        }
        if (frame.f() < 40) {
            return 0;
        }
        frame.P(36);
        return frame.n() == 1447187017 ? 1447187017 : 0;
    }

    private static boolean n(int headerA, long headerB) {
        return ((long) (headerA & (-128000))) == (headerB & (-128000));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ k2.h[] o() {
        return new k2.h[]{new f()};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean p(int i11, int i12, int i13, int i14, int i15) {
        return (i12 == 67 && i13 == 79 && i14 == 77 && (i15 == 77 || i11 == 2)) || (i12 == 77 && i13 == 76 && i14 == 76 && (i15 == 84 || i11 == 2));
    }

    @Nullable
    private static c q(@Nullable Metadata metadata, long firstFramePosition) {
        if (metadata == null) {
            return null;
        }
        int iD = metadata.d();
        for (int i11 = 0; i11 < iD; i11++) {
            Metadata.Entry entryC = metadata.c(i11);
            if (entryC instanceof MlltFrame) {
                return c.a(firstFramePosition, (MlltFrame) entryC, l(metadata));
            }
        }
        return null;
    }

    @Nullable
    private g r(k2.i input) throws IOException {
        d0 d0Var = new d0(this.f86893d.f4215c);
        input.g(d0Var.d(), 0, this.f86893d.f4215c);
        k0.a aVar = this.f86893d;
        int i11 = 21;
        if ((aVar.f4213a & 1) != 0) {
            if (aVar.f4217e != 1) {
                i11 = 36;
            }
        } else if (aVar.f4217e == 1) {
            i11 = 13;
        }
        int i12 = i11;
        int iM = m(d0Var, i12);
        if (iM != 1483304551 && iM != 1231971951) {
            if (iM != 1447187017) {
                input.i();
                return null;
            }
            h hVarA = h.a(input.getLength(), input.getPosition(), this.f86893d, d0Var);
            input.l(this.f86893d.f4215c);
            return hVarA;
        }
        i iVarA = i.a(input.getLength(), input.getPosition(), this.f86893d, d0Var);
        if (iVarA != null && !this.f86894e.a()) {
            input.i();
            input.k(i12 + BR.memoriesFilterViewModel);
            input.g(this.f86892c.d(), 0, 3);
            this.f86892c.P(0);
            this.f86894e.d(this.f86892c.G());
        }
        input.l(this.f86893d.f4215c);
        return (iVarA == null || iVarA.e() || iM != 1231971951) ? iVarA : k(input);
    }

    private boolean s(k2.i extractorInput) throws IOException {
        g gVar = this.f86906q;
        if (gVar != null) {
            long jG = gVar.g();
            if (jG != -1 && extractorInput.j() > jG - 4) {
                return true;
            }
        }
        try {
            return !extractorInput.h(this.f86892c.d(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    private int t(k2.i input) throws IOException {
        if (this.f86900k == 0) {
            try {
                v(input, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.f86906q == null) {
            g gVarH = h(input);
            this.f86906q = gVarH;
            this.f86897h.g(gVarH);
            this.f86899j.d(new Format.b().e0(this.f86893d.f4214b).W(4096).H(this.f86893d.f4217e).f0(this.f86893d.f4216d).M(this.f86894e.f80546a).N(this.f86894e.f80547b).X((this.f86890a & 4) != 0 ? null : this.f86901l).E());
            this.f86904o = input.getPosition();
        } else if (this.f86904o != 0) {
            long position = input.getPosition();
            long j11 = this.f86904o;
            if (position < j11) {
                input.l((int) (j11 - position));
            }
        }
        return u(input);
    }

    private int u(k2.i extractorInput) throws IOException {
        if (this.f86905p == 0) {
            extractorInput.i();
            if (s(extractorInput)) {
                return -1;
            }
            this.f86892c.P(0);
            int iN = this.f86892c.n();
            if (!n(iN, this.f86900k) || k0.j(iN) == -1) {
                extractorInput.l(1);
                this.f86900k = 0;
                return 0;
            }
            this.f86893d.a(iN);
            if (this.f86902m == -9223372036854775807L) {
                this.f86902m = this.f86906q.h(extractorInput.getPosition());
                if (this.f86891b != -9223372036854775807L) {
                    this.f86902m += this.f86891b - this.f86906q.h(0L);
                }
            }
            k0.a aVar = this.f86893d;
            this.f86905p = aVar.f4215c;
            g gVar = this.f86906q;
            if (gVar instanceof b) {
                b bVar = (b) gVar;
                bVar.b(i(this.f86903n + ((long) aVar.f4219g)), extractorInput.getPosition() + ((long) this.f86893d.f4215c));
                if (this.f86908s && bVar.a(this.f86909t)) {
                    this.f86908s = false;
                    this.f86899j = this.f86898i;
                }
            }
        }
        int iE = this.f86899j.e(extractorInput, this.f86905p, true);
        if (iE == -1) {
            return -1;
        }
        int i11 = this.f86905p - iE;
        this.f86905p = i11;
        if (i11 > 0) {
            return 0;
        }
        this.f86899j.a(i(this.f86903n), 1, this.f86893d.f4215c, 0, null);
        this.f86903n += (long) this.f86893d.f4219g;
        this.f86905p = 0;
        return 0;
    }

    private boolean v(k2.i input, boolean sniffing) throws IOException {
        int iJ;
        int i11;
        int iJ2;
        int i12 = sniffing ? 32768 : 131072;
        input.i();
        if (input.getPosition() == 0) {
            Metadata metadataA = this.f86895f.a(input, (this.f86890a & 4) == 0 ? null : f86889v);
            this.f86901l = metadataA;
            if (metadataA != null) {
                this.f86894e.c(metadataA);
            }
            iJ = (int) input.j();
            if (!sniffing) {
                input.l(iJ);
            }
            i11 = 0;
        } else {
            iJ = 0;
            i11 = 0;
        }
        int i13 = i11;
        int i14 = i13;
        while (true) {
            if (!s(input)) {
                this.f86892c.P(0);
                int iN = this.f86892c.n();
                if ((i11 == 0 || n(iN, i11)) && (iJ2 = k0.j(iN)) != -1) {
                    i13++;
                    if (i13 != 1) {
                        if (i13 == 4) {
                            break;
                        }
                    } else {
                        this.f86893d.a(iN);
                        i11 = iN;
                    }
                    input.k(iJ2 - 4);
                } else {
                    int i15 = i14 + 1;
                    if (i14 == i12) {
                        if (sniffing) {
                            return false;
                        }
                        throw ParserException.createForMalformedContainer("Searched too many bytes.", null);
                    }
                    if (sniffing) {
                        input.i();
                        input.k(iJ + i15);
                    } else {
                        input.l(1);
                    }
                    i13 = 0;
                    i14 = i15;
                    i11 = 0;
                }
            } else if (i13 <= 0) {
                throw new EOFException();
            }
        }
        if (sniffing) {
            input.l(iJ + i14);
        } else {
            input.i();
        }
        this.f86900k = i11;
        return true;
    }

    @Override // k2.h
    public void a(long position, long timeUs) {
        this.f86900k = 0;
        this.f86902m = -9223372036854775807L;
        this.f86903n = 0L;
        this.f86905p = 0;
        this.f86909t = timeUs;
        g gVar = this.f86906q;
        if (!(gVar instanceof b) || ((b) gVar).a(timeUs)) {
            return;
        }
        this.f86908s = true;
        this.f86899j = this.f86896g;
    }

    @Override // k2.h
    public void b(j output) {
        this.f86897h = output;
        y yVarM = output.m(0, 1);
        this.f86898i = yVarM;
        this.f86899j = yVarM;
        this.f86897h.l();
    }

    @Override // k2.h
    public boolean c(k2.i input) throws IOException {
        return v(input, true);
    }

    @Override // k2.h
    public int f(k2.i input, v seekPosition) throws IOException {
        g();
        int iT = t(input);
        if (iT == -1 && (this.f86906q instanceof b)) {
            long jI = i(this.f86903n);
            if (this.f86906q.i() != jI) {
                ((b) this.f86906q).c(jI);
                this.f86897h.g(this.f86906q);
            }
        }
        return iT;
    }

    public void j() {
        this.f86907r = true;
    }

    public f(int flags) {
        this(flags, -9223372036854775807L);
    }

    public f(int flags, long forcedFirstSampleTimestampUs) {
        this.f86890a = flags;
        this.f86891b = forcedFirstSampleTimestampUs;
        this.f86892c = new d0(10);
        this.f86893d = new k0.a();
        this.f86894e = new s();
        this.f86902m = -9223372036854775807L;
        this.f86895f = new t();
        k2.g gVar = new k2.g();
        this.f86896g = gVar;
        this.f86899j = gVar;
    }

    @Override // k2.h
    public void release() {
    }
}
