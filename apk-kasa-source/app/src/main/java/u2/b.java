package u2;

import android.util.Pair;
import androidx.databinding.library.baseAdapters.BR;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.r0;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.s0;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import java.io.IOException;
import k2.h;
import k2.i;
import k2.j;
import k2.m;
import k2.v;
import k2.y;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: compiled from: WavExtractor.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m f90409f = new m() { // from class: u2.a
        @Override // k2.m
        public final h[] c() {
            return b.g();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private j f90410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private y f90411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC0746b f90412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f90413d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f90414e = -1;

    /* JADX INFO: compiled from: WavExtractor.java */
    private static final class a implements InterfaceC0746b {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final int[] f90415m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final int[] f90416n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, BR.longClickListener, BR.monthDateClickListener, BR.openQuestion3, BR.resolutionVisible, BR.specialFunctionVisiable, BR.tip, BR.weeklyReportStatus, 253, 279, StatusLine.HTTP_TEMP_REDIRECT, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j f90417a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final y f90418b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final u2.c f90419c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f90420d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final byte[] f90421e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final d0 f90422f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f90423g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Format f90424h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f90425i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f90426j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f90427k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f90428l;

        public a(j extractorOutput, y trackOutput, u2.c header) throws ParserException {
            this.f90417a = extractorOutput;
            this.f90418b = trackOutput;
            this.f90419c = header;
            int iMax = Math.max(1, header.f90439c / 10);
            this.f90423g = iMax;
            d0 d0Var = new d0(header.f90443g);
            d0Var.v();
            int iV = d0Var.v();
            this.f90420d = iV;
            int i11 = header.f90438b;
            int i12 = (((header.f90441e - (i11 * 4)) * 8) / (header.f90442f * i11)) + 1;
            if (iV == i12) {
                int iL = s0.l(iMax, iV);
                this.f90421e = new byte[header.f90441e * iL];
                this.f90422f = new d0(iL * h(iV, i11));
                int i13 = ((header.f90439c * header.f90441e) * 8) / iV;
                this.f90424h = new Format.b().e0(MediaMimeType.AUDIO_RAW).G(i13).Z(i13).W(h(iMax, i11)).H(header.f90438b).f0(header.f90439c).Y(2).E();
                return;
            }
            StringBuilder sb2 = new StringBuilder(56);
            sb2.append("Expected frames per block: ");
            sb2.append(i12);
            sb2.append("; got: ");
            sb2.append(iV);
            throw ParserException.createForMalformedContainer(sb2.toString(), null);
        }

        private void d(byte[] input, int blockCount, d0 output) {
            for (int i11 = 0; i11 < blockCount; i11++) {
                for (int i12 = 0; i12 < this.f90419c.f90438b; i12++) {
                    e(input, i11, i12, output.d());
                }
            }
            int iG = g(this.f90420d * blockCount);
            output.P(0);
            output.O(iG);
        }

        private void e(byte[] input, int blockIndex, int channelIndex, byte[] output) {
            u2.c cVar = this.f90419c;
            int i11 = cVar.f90441e;
            int i12 = cVar.f90438b;
            int i13 = (blockIndex * i11) + (channelIndex * 4);
            int i14 = (i12 * 4) + i13;
            int i15 = (i11 / i12) - 4;
            int iQ = (short) (((input[i13 + 1] & 255) << 8) | (input[i13] & 255));
            int iMin = Math.min(input[i13 + 2] & 255, 88);
            int i16 = f90416n[iMin];
            int i17 = ((blockIndex * this.f90420d * i12) + channelIndex) * 2;
            output[i17] = (byte) (iQ & 255);
            output[i17 + 1] = (byte) (iQ >> 8);
            for (int i18 = 0; i18 < i15 * 2; i18++) {
                int i19 = input[((i18 / 8) * i12 * 4) + i14 + ((i18 / 2) % 4)] & 255;
                int i21 = i18 % 2 == 0 ? i19 & 15 : i19 >> 4;
                int i22 = ((((i21 & 7) * 2) + 1) * i16) >> 3;
                if ((i21 & 8) != 0) {
                    i22 = -i22;
                }
                iQ = s0.q(iQ + i22, -32768, 32767);
                i17 += i12 * 2;
                output[i17] = (byte) (iQ & 255);
                output[i17 + 1] = (byte) (iQ >> 8);
                int i23 = iMin + f90415m[i21];
                int[] iArr = f90416n;
                iMin = s0.q(i23, 0, iArr.length - 1);
                i16 = iArr[iMin];
            }
        }

        private int f(int bytes) {
            return bytes / (this.f90419c.f90438b * 2);
        }

        private int g(int frames) {
            return h(frames, this.f90419c.f90438b);
        }

        private static int h(int frames, int numChannels) {
            return frames * 2 * numChannels;
        }

        private void i(int sampleFrames) {
            long jE0 = this.f90426j + s0.E0(this.f90428l, 1000000L, this.f90419c.f90439c);
            int iG = g(sampleFrames);
            this.f90418b.a(jE0, 1, iG, this.f90427k - iG, null);
            this.f90428l += (long) sampleFrames;
            this.f90427k -= iG;
        }

        @Override // u2.b.InterfaceC0746b
        public void a(int dataStartPosition, long dataEndPosition) {
            this.f90417a.g(new e(this.f90419c, this.f90420d, dataStartPosition, dataEndPosition));
            this.f90418b.d(this.f90424h);
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0035 -> B:4:0x001b). Please report as a decompilation issue!!! */
        @Override // u2.b.InterfaceC0746b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean b(k2.i r7, long r8) throws java.io.IOException {
            /*
                r6 = this;
                int r0 = r6.f90423g
                int r1 = r6.f90427k
                int r1 = r6.f(r1)
                int r0 = r0 - r1
                int r1 = r6.f90420d
                int r0 = com.google.android.exoplayer2.util.s0.l(r0, r1)
                u2.c r1 = r6.f90419c
                int r1 = r1.f90441e
                int r0 = r0 * r1
                r1 = 0
                int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                r2 = 1
                if (r1 != 0) goto L1d
            L1b:
                r1 = r2
                goto L1e
            L1d:
                r1 = 0
            L1e:
                if (r1 != 0) goto L3e
                int r3 = r6.f90425i
                if (r3 >= r0) goto L3e
                int r3 = r0 - r3
                long r3 = (long) r3
                long r3 = java.lang.Math.min(r3, r8)
                int r3 = (int) r3
                byte[] r4 = r6.f90421e
                int r5 = r6.f90425i
                int r3 = r7.read(r4, r5, r3)
                r4 = -1
                if (r3 != r4) goto L38
                goto L1b
            L38:
                int r4 = r6.f90425i
                int r4 = r4 + r3
                r6.f90425i = r4
                goto L1e
            L3e:
                int r7 = r6.f90425i
                u2.c r8 = r6.f90419c
                int r8 = r8.f90441e
                int r7 = r7 / r8
                if (r7 <= 0) goto L75
                byte[] r8 = r6.f90421e
                com.google.android.exoplayer2.util.d0 r9 = r6.f90422f
                r6.d(r8, r7, r9)
                int r8 = r6.f90425i
                u2.c r9 = r6.f90419c
                int r9 = r9.f90441e
                int r7 = r7 * r9
                int r8 = r8 - r7
                r6.f90425i = r8
                com.google.android.exoplayer2.util.d0 r7 = r6.f90422f
                int r7 = r7.f()
                k2.y r8 = r6.f90418b
                com.google.android.exoplayer2.util.d0 r9 = r6.f90422f
                r8.b(r9, r7)
                int r8 = r6.f90427k
                int r8 = r8 + r7
                r6.f90427k = r8
                int r7 = r6.f(r8)
                int r8 = r6.f90423g
                if (r7 < r8) goto L75
                r6.i(r8)
            L75:
                if (r1 == 0) goto L82
                int r7 = r6.f90427k
                int r7 = r6.f(r7)
                if (r7 <= 0) goto L82
                r6.i(r7)
            L82:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: u2.b.a.b(k2.i, long):boolean");
        }

        @Override // u2.b.InterfaceC0746b
        public void c(long timeUs) {
            this.f90425i = 0;
            this.f90426j = timeUs;
            this.f90427k = 0;
            this.f90428l = 0L;
        }
    }

    /* JADX INFO: renamed from: u2.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: WavExtractor.java */
    private interface InterfaceC0746b {
        void a(int dataStartPosition, long dataEndPosition) throws ParserException;

        boolean b(i input, long bytesLeft) throws IOException;

        void c(long timeUs);
    }

    /* JADX INFO: compiled from: WavExtractor.java */
    private static final class c implements InterfaceC0746b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j f90429a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final y f90430b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final u2.c f90431c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Format f90432d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f90433e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f90434f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f90435g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f90436h;

        public c(j extractorOutput, y trackOutput, u2.c header, String mimeType, int pcmEncoding) throws ParserException {
            this.f90429a = extractorOutput;
            this.f90430b = trackOutput;
            this.f90431c = header;
            int i11 = (header.f90438b * header.f90442f) / 8;
            int i12 = header.f90441e;
            if (i12 == i11) {
                int i13 = header.f90439c;
                int i14 = i13 * i11 * 8;
                int iMax = Math.max(i11, (i13 * i11) / 10);
                this.f90433e = iMax;
                this.f90432d = new Format.b().e0(mimeType).G(i14).Z(i14).W(iMax).H(header.f90438b).f0(header.f90439c).Y(pcmEncoding).E();
                return;
            }
            StringBuilder sb2 = new StringBuilder(50);
            sb2.append("Expected block size: ");
            sb2.append(i11);
            sb2.append("; got: ");
            sb2.append(i12);
            throw ParserException.createForMalformedContainer(sb2.toString(), null);
        }

        @Override // u2.b.InterfaceC0746b
        public void a(int dataStartPosition, long dataEndPosition) {
            this.f90429a.g(new e(this.f90431c, 1, dataStartPosition, dataEndPosition));
            this.f90430b.d(this.f90432d);
        }

        @Override // u2.b.InterfaceC0746b
        public boolean b(i input, long bytesLeft) throws IOException {
            int i11;
            int i12;
            long j11 = bytesLeft;
            while (j11 > 0 && (i11 = this.f90435g) < (i12 = this.f90433e)) {
                int iE = this.f90430b.e(input, (int) Math.min(i12 - i11, j11), true);
                if (iE == -1) {
                    j11 = 0;
                } else {
                    this.f90435g += iE;
                    j11 -= (long) iE;
                }
            }
            int i13 = this.f90431c.f90441e;
            int i14 = this.f90435g / i13;
            if (i14 > 0) {
                long jE0 = this.f90434f + s0.E0(this.f90436h, 1000000L, r1.f90439c);
                int i15 = i14 * i13;
                int i16 = this.f90435g - i15;
                this.f90430b.a(jE0, 1, i15, i16, null);
                this.f90436h += (long) i14;
                this.f90435g = i16;
            }
            return j11 <= 0;
        }

        @Override // u2.b.InterfaceC0746b
        public void c(long timeUs) {
            this.f90434f = timeUs;
            this.f90435g = 0;
            this.f90436h = 0L;
        }
    }

    private void e() {
        com.google.android.exoplayer2.util.a.i(this.f90411b);
        s0.j(this.f90410a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ h[] g() {
        return new h[]{new b()};
    }

    @Override // k2.h
    public void a(long position, long timeUs) {
        InterfaceC0746b interfaceC0746b = this.f90412c;
        if (interfaceC0746b != null) {
            interfaceC0746b.c(timeUs);
        }
    }

    @Override // k2.h
    public void b(j output) {
        this.f90410a = output;
        this.f90411b = output.m(0, 1);
        output.l();
    }

    @Override // k2.h
    public boolean c(i input) throws IOException {
        return d.a(input) != null;
    }

    @Override // k2.h
    public int f(i input, v seekPosition) throws IOException {
        e();
        if (this.f90412c == null) {
            u2.c cVarA = d.a(input);
            if (cVarA == null) {
                throw ParserException.createForMalformedContainer("Unsupported or unrecognized wav header.", null);
            }
            int i11 = cVarA.f90437a;
            if (i11 == 17) {
                this.f90412c = new a(this.f90410a, this.f90411b, cVarA);
            } else if (i11 == 6) {
                this.f90412c = new c(this.f90410a, this.f90411b, cVarA, MediaMimeType.AUDIO_G711_ALAW, -1);
            } else if (i11 == 7) {
                this.f90412c = new c(this.f90410a, this.f90411b, cVarA, MediaMimeType.AUDIO_G711_MLAW, -1);
            } else {
                int iA = r0.a(i11, cVarA.f90442f);
                if (iA == 0) {
                    int i12 = cVarA.f90437a;
                    StringBuilder sb2 = new StringBuilder(40);
                    sb2.append("Unsupported WAV format type: ");
                    sb2.append(i12);
                    throw ParserException.createForUnsupportedContainerFeature(sb2.toString());
                }
                this.f90412c = new c(this.f90410a, this.f90411b, cVarA, MediaMimeType.AUDIO_RAW, iA);
            }
        }
        if (this.f90413d == -1) {
            Pair<Long, Long> pairB = d.b(input);
            this.f90413d = ((Long) pairB.first).intValue();
            long jLongValue = ((Long) pairB.second).longValue();
            this.f90414e = jLongValue;
            this.f90412c.a(this.f90413d, jLongValue);
        } else if (input.getPosition() == 0) {
            input.l(this.f90413d);
        }
        com.google.android.exoplayer2.util.a.g(this.f90414e != -1);
        return this.f90412c.b(input, this.f90414e - input.getPosition()) ? -1 : 0;
    }

    @Override // k2.h
    public void release() {
    }
}
