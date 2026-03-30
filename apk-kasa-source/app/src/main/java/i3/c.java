package i3;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.Nullable;
import androidx.databinding.library.baseAdapters.BR;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.c0;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.s;
import h3.a;
import h3.h;
import h3.i;
import i3.c;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: Cea708Decoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final d0 f77710g = new d0();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final c0 f77711h = new c0();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f77712i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f77713j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f77714k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final b[] f77715l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private b f77716m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    private List<h3.a> f77717n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private List<h3.a> f77718o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private C0520c f77719p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f77720q;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Cea708Decoder.java */
    static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Comparator<a> f77721c = new Comparator() { // from class: i3.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return c.a.c((c.a) obj, (c.a) obj2);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final h3.a f77722a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f77723b;

        public a(CharSequence text, Layout.Alignment textAlignment, float line, int lineType, int lineAnchor, float position, int positionAnchor, float size, boolean windowColorSet, int windowColor, int priority) {
            a.b bVarN = new a.b().o(text).p(textAlignment).h(line, lineType).i(lineAnchor).k(position).l(positionAnchor).n(size);
            if (windowColorSet) {
                bVarN.s(windowColor);
            }
            this.f77722a = bVarN.a();
            this.f77723b = priority;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int c(a aVar, a aVar2) {
            return Integer.compare(aVar2.f77723b, aVar.f77723b);
        }
    }

    /* JADX INFO: compiled from: Cea708Decoder.java */
    private static final class b {
        private static final int[] A;
        private static final int[] B;
        private static final boolean[] C;
        private static final int[] D;
        private static final int[] E;
        private static final int[] F;
        private static final int[] G;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final int f77724w = h(2, 2, 2, 0);

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final int f77725x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final int f77726y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final int[] f77727z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<SpannableString> f77728a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SpannableStringBuilder f77729b = new SpannableStringBuilder();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f77730c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f77731d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f77732e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f77733f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f77734g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f77735h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f77736i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f77737j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f77738k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f77739l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f77740m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f77741n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f77742o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f77743p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f77744q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f77745r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f77746s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f77747t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f77748u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f77749v;

        static {
            int iH = h(0, 0, 0, 0);
            f77725x = iH;
            int iH2 = h(0, 0, 0, 3);
            f77726y = iH2;
            f77727z = new int[]{0, 0, 0, 0, 0, 2, 0};
            A = new int[]{0, 0, 0, 0, 0, 0, 2};
            B = new int[]{3, 3, 3, 3, 3, 3, 1};
            C = new boolean[]{false, false, false, true, true, true, false};
            D = new int[]{iH, iH2, iH, iH, iH2, iH, iH};
            E = new int[]{0, 1, 2, 3, 4, 3, 4};
            F = new int[]{0, 0, 0, 0, 0, 3, 3};
            G = new int[]{iH, iH, iH, iH, iH, iH2, iH2};
        }

        public b() {
            l();
        }

        public static int g(int red, int green, int blue) {
            return h(red, green, blue, 0);
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0021  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static int h(int r4, int r5, int r6, int r7) {
            /*
                r0 = 0
                r1 = 4
                com.google.android.exoplayer2.util.a.c(r4, r0, r1)
                com.google.android.exoplayer2.util.a.c(r5, r0, r1)
                com.google.android.exoplayer2.util.a.c(r6, r0, r1)
                com.google.android.exoplayer2.util.a.c(r7, r0, r1)
                r1 = 1
                r2 = 255(0xff, float:3.57E-43)
                if (r7 == 0) goto L21
                if (r7 == r1) goto L21
                r3 = 2
                if (r7 == r3) goto L1e
                r3 = 3
                if (r7 == r3) goto L1c
                goto L21
            L1c:
                r7 = r0
                goto L22
            L1e:
                r7 = 127(0x7f, float:1.78E-43)
                goto L22
            L21:
                r7 = r2
            L22:
                if (r4 <= r1) goto L26
                r4 = r2
                goto L27
            L26:
                r4 = r0
            L27:
                if (r5 <= r1) goto L2b
                r5 = r2
                goto L2c
            L2b:
                r5 = r0
            L2c:
                if (r6 <= r1) goto L2f
                r0 = r2
            L2f:
                int r4 = android.graphics.Color.argb(r7, r4, r5, r0)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: i3.c.b.h(int, int, int, int):int");
        }

        public void a(char text) {
            if (text != '\n') {
                this.f77729b.append(text);
                return;
            }
            this.f77728a.add(d());
            this.f77729b.clear();
            if (this.f77743p != -1) {
                this.f77743p = 0;
            }
            if (this.f77744q != -1) {
                this.f77744q = 0;
            }
            if (this.f77745r != -1) {
                this.f77745r = 0;
            }
            if (this.f77747t != -1) {
                this.f77747t = 0;
            }
            while (true) {
                if ((!this.f77738k || this.f77728a.size() < this.f77737j) && this.f77728a.size() < 15) {
                    return;
                } else {
                    this.f77728a.remove(0);
                }
            }
        }

        public void b() {
            int length = this.f77729b.length();
            if (length > 0) {
                this.f77729b.delete(length - 1, length);
            }
        }

        @Nullable
        public a c() {
            Layout.Alignment alignment;
            float f11;
            float f12;
            if (j()) {
                return null;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i11 = 0; i11 < this.f77728a.size(); i11++) {
                spannableStringBuilder.append((CharSequence) this.f77728a.get(i11));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) d());
            int i12 = this.f77739l;
            if (i12 == 0) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else if (i12 == 1) {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else if (i12 != 2) {
                if (i12 != 3) {
                    int i13 = this.f77739l;
                    StringBuilder sb2 = new StringBuilder(43);
                    sb2.append("Unexpected justification value: ");
                    sb2.append(i13);
                    throw new IllegalArgumentException(sb2.toString());
                }
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                alignment = Layout.Alignment.ALIGN_CENTER;
            }
            Layout.Alignment alignment2 = alignment;
            if (this.f77733f) {
                f11 = this.f77735h / 99.0f;
                f12 = this.f77734g / 99.0f;
            } else {
                f11 = this.f77735h / 209.0f;
                f12 = this.f77734g / 74.0f;
            }
            float f13 = (f11 * 0.9f) + 0.05f;
            float f14 = (f12 * 0.9f) + 0.05f;
            int i14 = this.f77736i;
            return new a(spannableStringBuilder, alignment2, f14, 0, i14 / 3 == 0 ? 0 : i14 / 3 == 1 ? 1 : 2, f13, i14 % 3 == 0 ? 0 : i14 % 3 == 1 ? 1 : 2, -3.4028235E38f, this.f77742o != f77725x, this.f77742o, this.f77732e);
        }

        public SpannableString d() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f77729b);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.f77743p != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f77743p, length, 33);
                }
                if (this.f77744q != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f77744q, length, 33);
                }
                if (this.f77745r != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f77746s), this.f77745r, length, 33);
                }
                if (this.f77747t != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f77748u), this.f77747t, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        public void e() {
            this.f77728a.clear();
            this.f77729b.clear();
            this.f77743p = -1;
            this.f77744q = -1;
            this.f77745r = -1;
            this.f77747t = -1;
            this.f77749v = 0;
        }

        public void f(boolean visible, boolean rowLock, boolean columnLock, int priority, boolean relativePositioning, int verticalAnchor, int horizontalAnchor, int rowCount, int columnCount, int anchorId, int windowStyleId, int penStyleId) {
            this.f77730c = true;
            this.f77731d = visible;
            this.f77738k = rowLock;
            this.f77732e = priority;
            this.f77733f = relativePositioning;
            this.f77734g = verticalAnchor;
            this.f77735h = horizontalAnchor;
            this.f77736i = anchorId;
            int i11 = rowCount + 1;
            if (this.f77737j != i11) {
                this.f77737j = i11;
                while (true) {
                    if ((!rowLock || this.f77728a.size() < this.f77737j) && this.f77728a.size() < 15) {
                        break;
                    } else {
                        this.f77728a.remove(0);
                    }
                }
            }
            if (windowStyleId != 0 && this.f77740m != windowStyleId) {
                this.f77740m = windowStyleId;
                int i12 = windowStyleId - 1;
                q(D[i12], f77726y, C[i12], 0, A[i12], B[i12], f77727z[i12]);
            }
            if (penStyleId == 0 || this.f77741n == penStyleId) {
                return;
            }
            this.f77741n = penStyleId;
            int i13 = penStyleId - 1;
            m(0, 1, 1, false, false, F[i13], E[i13]);
            n(f77724w, G[i13], f77725x);
        }

        public boolean i() {
            return this.f77730c;
        }

        public boolean j() {
            return !i() || (this.f77728a.isEmpty() && this.f77729b.length() == 0);
        }

        public boolean k() {
            return this.f77731d;
        }

        public void l() {
            e();
            this.f77730c = false;
            this.f77731d = false;
            this.f77732e = 4;
            this.f77733f = false;
            this.f77734g = 0;
            this.f77735h = 0;
            this.f77736i = 0;
            this.f77737j = 15;
            this.f77738k = true;
            this.f77739l = 0;
            this.f77740m = 0;
            this.f77741n = 0;
            int i11 = f77725x;
            this.f77742o = i11;
            this.f77746s = f77724w;
            this.f77748u = i11;
        }

        public void m(int textTag, int offset, int penSize, boolean italicsToggle, boolean underlineToggle, int edgeType, int fontStyle) {
            if (this.f77743p != -1) {
                if (!italicsToggle) {
                    this.f77729b.setSpan(new StyleSpan(2), this.f77743p, this.f77729b.length(), 33);
                    this.f77743p = -1;
                }
            } else if (italicsToggle) {
                this.f77743p = this.f77729b.length();
            }
            if (this.f77744q == -1) {
                if (underlineToggle) {
                    this.f77744q = this.f77729b.length();
                }
            } else {
                if (underlineToggle) {
                    return;
                }
                this.f77729b.setSpan(new UnderlineSpan(), this.f77744q, this.f77729b.length(), 33);
                this.f77744q = -1;
            }
        }

        public void n(int foregroundColor, int backgroundColor, int edgeColor) {
            if (this.f77745r != -1 && this.f77746s != foregroundColor) {
                this.f77729b.setSpan(new ForegroundColorSpan(this.f77746s), this.f77745r, this.f77729b.length(), 33);
            }
            if (foregroundColor != f77724w) {
                this.f77745r = this.f77729b.length();
                this.f77746s = foregroundColor;
            }
            if (this.f77747t != -1 && this.f77748u != backgroundColor) {
                this.f77729b.setSpan(new BackgroundColorSpan(this.f77748u), this.f77747t, this.f77729b.length(), 33);
            }
            if (backgroundColor != f77725x) {
                this.f77747t = this.f77729b.length();
                this.f77748u = backgroundColor;
            }
        }

        public void o(int row, int column) {
            if (this.f77749v != row) {
                a('\n');
            }
            this.f77749v = row;
        }

        public void p(boolean visible) {
            this.f77731d = visible;
        }

        public void q(int fillColor, int borderColor, boolean wordWrapToggle, int borderType, int printDirection, int scrollDirection, int justification) {
            this.f77742o = fillColor;
            this.f77739l = justification;
        }
    }

    /* JADX INFO: renamed from: i3.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Cea708Decoder.java */
    private static final class C0520c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f77750a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f77751b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f77752c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f77753d = 0;

        public C0520c(int sequenceNumber, int packetSize) {
            this.f77750a = sequenceNumber;
            this.f77751b = packetSize;
            this.f77752c = new byte[(packetSize * 2) - 1];
        }
    }

    public c(int accessibilityChannel, @Nullable List<byte[]> initializationData) {
        this.f77714k = accessibilityChannel == -1 ? 1 : accessibilityChannel;
        this.f77713j = initializationData != null && com.google.android.exoplayer2.util.d.f(initializationData);
        this.f77715l = new b[8];
        for (int i11 = 0; i11 < 8; i11++) {
            this.f77715l[i11] = new b();
        }
        this.f77716m = this.f77715l[0];
    }

    private void A() {
        int iH = b.h(this.f77711h.h(2), this.f77711h.h(2), this.f77711h.h(2), this.f77711h.h(2));
        int iH2 = b.h(this.f77711h.h(2), this.f77711h.h(2), this.f77711h.h(2), this.f77711h.h(2));
        this.f77711h.r(2);
        this.f77716m.n(iH, iH2, b.g(this.f77711h.h(2), this.f77711h.h(2), this.f77711h.h(2)));
    }

    private void B() {
        this.f77711h.r(4);
        int iH = this.f77711h.h(4);
        this.f77711h.r(2);
        this.f77716m.o(iH, this.f77711h.h(6));
    }

    private void C() {
        int iH = b.h(this.f77711h.h(2), this.f77711h.h(2), this.f77711h.h(2), this.f77711h.h(2));
        int iH2 = this.f77711h.h(2);
        int iG = b.g(this.f77711h.h(2), this.f77711h.h(2), this.f77711h.h(2));
        if (this.f77711h.g()) {
            iH2 |= 4;
        }
        boolean zG = this.f77711h.g();
        int iH3 = this.f77711h.h(2);
        int iH4 = this.f77711h.h(2);
        int iH5 = this.f77711h.h(2);
        this.f77711h.r(8);
        this.f77716m.q(iH, iG, zG, iH2, iH3, iH4, iH5);
    }

    private void D() {
        C0520c c0520c = this.f77719p;
        int i11 = c0520c.f77753d;
        int i12 = c0520c.f77751b;
        if (i11 != (i12 * 2) - 1) {
            int i13 = c0520c.f77750a;
            StringBuilder sb2 = new StringBuilder(115);
            sb2.append("DtvCcPacket ended prematurely; size is ");
            sb2.append((i12 * 2) - 1);
            sb2.append(", but current index is ");
            sb2.append(i11);
            sb2.append(" (sequence number ");
            sb2.append(i13);
            sb2.append(");");
            s.b("Cea708Decoder", sb2.toString());
        }
        c0 c0Var = this.f77711h;
        C0520c c0520c2 = this.f77719p;
        c0Var.o(c0520c2.f77752c, c0520c2.f77753d);
        int iH = this.f77711h.h(3);
        int iH2 = this.f77711h.h(5);
        if (iH == 7) {
            this.f77711h.r(2);
            iH = this.f77711h.h(6);
            if (iH < 7) {
                StringBuilder sb3 = new StringBuilder(44);
                sb3.append("Invalid extended service number: ");
                sb3.append(iH);
                s.h("Cea708Decoder", sb3.toString());
            }
        }
        if (iH2 == 0) {
            if (iH != 0) {
                StringBuilder sb4 = new StringBuilder(59);
                sb4.append("serviceNumber is non-zero (");
                sb4.append(iH);
                sb4.append(") when blockSize is 0");
                s.h("Cea708Decoder", sb4.toString());
                return;
            }
            return;
        }
        if (iH != this.f77714k) {
            return;
        }
        boolean z11 = false;
        while (this.f77711h.b() > 0) {
            int iH3 = this.f77711h.h(8);
            if (iH3 == 16) {
                int iH4 = this.f77711h.h(8);
                if (iH4 <= 31) {
                    s(iH4);
                } else {
                    if (iH4 <= 127) {
                        x(iH4);
                    } else if (iH4 <= 159) {
                        t(iH4);
                    } else if (iH4 <= 255) {
                        y(iH4);
                    } else {
                        StringBuilder sb5 = new StringBuilder(37);
                        sb5.append("Invalid extended command: ");
                        sb5.append(iH4);
                        s.h("Cea708Decoder", sb5.toString());
                    }
                    z11 = true;
                }
            } else if (iH3 <= 31) {
                q(iH3);
            } else {
                if (iH3 <= 127) {
                    v(iH3);
                } else if (iH3 <= 159) {
                    r(iH3);
                } else if (iH3 <= 255) {
                    w(iH3);
                } else {
                    StringBuilder sb6 = new StringBuilder(33);
                    sb6.append("Invalid base command: ");
                    sb6.append(iH3);
                    s.h("Cea708Decoder", sb6.toString());
                }
                z11 = true;
            }
        }
        if (z11) {
            this.f77717n = p();
        }
    }

    private void E() {
        for (int i11 = 0; i11 < 8; i11++) {
            this.f77715l[i11].l();
        }
    }

    private void o() {
        if (this.f77719p == null) {
            return;
        }
        D();
        this.f77719p = null;
    }

    private List<h3.a> p() {
        a aVarC;
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < 8; i11++) {
            if (!this.f77715l[i11].j() && this.f77715l[i11].k() && (aVarC = this.f77715l[i11].c()) != null) {
                arrayList.add(aVarC);
            }
        }
        Collections.sort(arrayList, a.f77721c);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            arrayList2.add(((a) arrayList.get(i12)).f77722a);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    private void q(int command) {
        if (command != 0) {
            if (command == 3) {
                this.f77717n = p();
            }
            if (command == 8) {
                this.f77716m.b();
                return;
            }
            switch (command) {
                case 12:
                    E();
                    break;
                case 13:
                    this.f77716m.a('\n');
                    break;
                case 14:
                    break;
                default:
                    if (command >= 17 && command <= 23) {
                        StringBuilder sb2 = new StringBuilder(55);
                        sb2.append("Currently unsupported COMMAND_EXT1 Command: ");
                        sb2.append(command);
                        s.h("Cea708Decoder", sb2.toString());
                        this.f77711h.r(8);
                    } else if (command >= 24 && command <= 31) {
                        StringBuilder sb3 = new StringBuilder(54);
                        sb3.append("Currently unsupported COMMAND_P16 Command: ");
                        sb3.append(command);
                        s.h("Cea708Decoder", sb3.toString());
                        this.f77711h.r(16);
                    } else {
                        StringBuilder sb4 = new StringBuilder(31);
                        sb4.append("Invalid C0 command: ");
                        sb4.append(command);
                        s.h("Cea708Decoder", sb4.toString());
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private void r(int command) {
        int i11 = 1;
        switch (command) {
            case 128:
            case BR.location /* 129 */:
            case BR.longClickListener /* 130 */:
            case BR.macAddress /* 131 */:
            case BR.mainViewModel /* 132 */:
            case BR.maintenance /* 133 */:
            case BR.maintenanceImgId /* 134 */:
            case BR.mapName /* 135 */:
                int i12 = command - 128;
                if (this.f77720q != i12) {
                    this.f77720q = i12;
                    this.f77716m = this.f77715l[i12];
                }
                break;
            case BR.mapNameVisible /* 136 */:
                while (i11 <= 8) {
                    if (this.f77711h.g()) {
                        this.f77715l[8 - i11].e();
                    }
                    i11++;
                }
                break;
            case BR.mapNumber /* 137 */:
                for (int i13 = 1; i13 <= 8; i13++) {
                    if (this.f77711h.g()) {
                        this.f77715l[8 - i13].p(true);
                    }
                }
                break;
            case BR.mapValid /* 138 */:
                while (i11 <= 8) {
                    if (this.f77711h.g()) {
                        this.f77715l[8 - i11].p(false);
                    }
                    i11++;
                }
                break;
            case BR.markPointName /* 139 */:
                for (int i14 = 1; i14 <= 8; i14++) {
                    if (this.f77711h.g()) {
                        this.f77715l[8 - i14].p(!r0.k());
                    }
                }
                break;
            case BR.maybeLater /* 140 */:
                while (i11 <= 8) {
                    if (this.f77711h.g()) {
                        this.f77715l[8 - i11].l();
                    }
                    i11++;
                }
                break;
            case BR.memoriesFilterViewModel /* 141 */:
                this.f77711h.r(8);
                break;
            case BR.memoriesViewModel /* 142 */:
                break;
            case BR.monthDateClickListener /* 143 */:
                E();
                break;
            case BR.monthSelectedListener /* 144 */:
                if (this.f77716m.i()) {
                    z();
                } else {
                    this.f77711h.r(16);
                }
                break;
            case BR.moveListener /* 145 */:
                if (this.f77716m.i()) {
                    A();
                } else {
                    this.f77711h.r(24);
                }
                break;
            case BR.multiVM /* 146 */:
                if (this.f77716m.i()) {
                    B();
                } else {
                    this.f77711h.r(16);
                }
                break;
            case BR.name /* 147 */:
            case BR.needCleaning /* 148 */:
            case BR.nightModeSetting /* 149 */:
            case BR.onBoardingViewModel /* 150 */:
            default:
                StringBuilder sb2 = new StringBuilder(31);
                sb2.append("Invalid C1 command: ");
                sb2.append(command);
                s.h("Cea708Decoder", sb2.toString());
                break;
            case BR.onClickListener /* 151 */:
                if (this.f77716m.i()) {
                    C();
                } else {
                    this.f77711h.r(32);
                }
                break;
            case BR.onItemClickListener /* 152 */:
            case BR.onLongClickListener /* 153 */:
            case BR.onTimeChangedListener /* 154 */:
            case BR.openQuestion1 /* 155 */:
            case BR.openQuestion2 /* 156 */:
            case BR.openQuestion3 /* 157 */:
            case BR.playProperly /* 158 */:
            case BR.playVM /* 159 */:
                int i15 = command - 152;
                u(i15);
                if (this.f77720q != i15) {
                    this.f77720q = i15;
                    this.f77716m = this.f77715l[i15];
                }
                break;
        }
    }

    private void s(int command) {
        if (command <= 7) {
            return;
        }
        if (command <= 15) {
            this.f77711h.r(8);
        } else if (command <= 23) {
            this.f77711h.r(16);
        } else if (command <= 31) {
            this.f77711h.r(24);
        }
    }

    private void t(int command) {
        if (command <= 135) {
            this.f77711h.r(32);
            return;
        }
        if (command <= 143) {
            this.f77711h.r(40);
        } else if (command <= 159) {
            this.f77711h.r(2);
            this.f77711h.r(this.f77711h.h(6) * 8);
        }
    }

    private void u(int window) {
        b bVar = this.f77715l[window];
        this.f77711h.r(2);
        boolean zG = this.f77711h.g();
        boolean zG2 = this.f77711h.g();
        boolean zG3 = this.f77711h.g();
        int iH = this.f77711h.h(3);
        boolean zG4 = this.f77711h.g();
        int iH2 = this.f77711h.h(7);
        int iH3 = this.f77711h.h(8);
        int iH4 = this.f77711h.h(4);
        int iH5 = this.f77711h.h(4);
        this.f77711h.r(2);
        int iH6 = this.f77711h.h(6);
        this.f77711h.r(2);
        bVar.f(zG, zG2, zG3, iH, zG4, iH2, iH3, iH5, iH6, iH4, this.f77711h.h(3), this.f77711h.h(3));
    }

    private void v(int characterCode) {
        if (characterCode == 127) {
            this.f77716m.a((char) 9835);
        } else {
            this.f77716m.a((char) (characterCode & 255));
        }
    }

    private void w(int characterCode) {
        this.f77716m.a((char) (characterCode & 255));
    }

    private void x(int characterCode) {
        if (characterCode == 32) {
            this.f77716m.a(' ');
        }
        if (characterCode == 33) {
            this.f77716m.a((char) 160);
            return;
        }
        if (characterCode == 37) {
            this.f77716m.a((char) 8230);
            return;
        }
        if (characterCode == 42) {
            this.f77716m.a((char) 352);
            return;
        }
        if (characterCode == 44) {
            this.f77716m.a((char) 338);
            return;
        }
        if (characterCode == 63) {
            this.f77716m.a((char) 376);
            return;
        }
        if (characterCode == 57) {
            this.f77716m.a((char) 8482);
            return;
        }
        if (characterCode == 58) {
            this.f77716m.a((char) 353);
            return;
        }
        if (characterCode == 60) {
            this.f77716m.a((char) 339);
            return;
        }
        if (characterCode == 61) {
            this.f77716m.a((char) 8480);
            return;
        }
        switch (characterCode) {
            case 48:
                this.f77716m.a((char) 9608);
                break;
            case 49:
                this.f77716m.a((char) 8216);
                break;
            case 50:
                this.f77716m.a((char) 8217);
                break;
            case 51:
                this.f77716m.a((char) 8220);
                break;
            case 52:
                this.f77716m.a((char) 8221);
                break;
            case 53:
                this.f77716m.a((char) 8226);
                break;
            default:
                switch (characterCode) {
                    case 118:
                        this.f77716m.a((char) 8539);
                        break;
                    case 119:
                        this.f77716m.a((char) 8540);
                        break;
                    case 120:
                        this.f77716m.a((char) 8541);
                        break;
                    case 121:
                        this.f77716m.a((char) 8542);
                        break;
                    case 122:
                        this.f77716m.a((char) 9474);
                        break;
                    case 123:
                        this.f77716m.a((char) 9488);
                        break;
                    case 124:
                        this.f77716m.a((char) 9492);
                        break;
                    case BR.listener /* 125 */:
                        this.f77716m.a((char) 9472);
                        break;
                    case BR.liveTagLiveData /* 126 */:
                        this.f77716m.a((char) 9496);
                        break;
                    case BR.liveTagVisible /* 127 */:
                        this.f77716m.a((char) 9484);
                        break;
                    default:
                        StringBuilder sb2 = new StringBuilder(33);
                        sb2.append("Invalid G2 character: ");
                        sb2.append(characterCode);
                        s.h("Cea708Decoder", sb2.toString());
                        break;
                }
                break;
        }
    }

    private void y(int characterCode) {
        if (characterCode == 160) {
            this.f77716m.a((char) 13252);
            return;
        }
        StringBuilder sb2 = new StringBuilder(33);
        sb2.append("Invalid G3 character: ");
        sb2.append(characterCode);
        s.h("Cea708Decoder", sb2.toString());
        this.f77716m.a('_');
    }

    private void z() {
        this.f77716m.m(this.f77711h.h(4), this.f77711h.h(2), this.f77711h.h(2), this.f77711h.g(), this.f77711h.g(), this.f77711h.h(3), this.f77711h.h(3));
    }

    @Override // i3.e, h3.f
    public /* bridge */ /* synthetic */ void b(long positionUs) {
        super.b(positionUs);
    }

    @Override // i3.e
    protected h3.e e() {
        List<h3.a> list = this.f77717n;
        this.f77718o = list;
        return new f((List) com.google.android.exoplayer2.util.a.e(list));
    }

    @Override // i3.e
    protected void f(h inputBuffer) {
        ByteBuffer byteBuffer = (ByteBuffer) com.google.android.exoplayer2.util.a.e(inputBuffer.f4383b);
        this.f77710g.N(byteBuffer.array(), byteBuffer.limit());
        while (this.f77710g.a() >= 3) {
            int iD = this.f77710g.D() & 7;
            int i11 = iD & 3;
            boolean z11 = (iD & 4) == 4;
            byte bD = (byte) this.f77710g.D();
            byte bD2 = (byte) this.f77710g.D();
            if (i11 == 2 || i11 == 3) {
                if (z11) {
                    if (i11 == 3) {
                        o();
                        int i12 = (bD & 192) >> 6;
                        int i13 = this.f77712i;
                        if (i13 != -1 && i12 != (i13 + 1) % 4) {
                            E();
                            int i14 = this.f77712i;
                            StringBuilder sb2 = new StringBuilder(71);
                            sb2.append("Sequence number discontinuity. previous=");
                            sb2.append(i14);
                            sb2.append(" current=");
                            sb2.append(i12);
                            s.h("Cea708Decoder", sb2.toString());
                        }
                        this.f77712i = i12;
                        int i15 = bD & 63;
                        if (i15 == 0) {
                            i15 = 64;
                        }
                        C0520c c0520c = new C0520c(i12, i15);
                        this.f77719p = c0520c;
                        byte[] bArr = c0520c.f77752c;
                        int i16 = c0520c.f77753d;
                        c0520c.f77753d = i16 + 1;
                        bArr[i16] = bD2;
                    } else {
                        com.google.android.exoplayer2.util.a.a(i11 == 2);
                        C0520c c0520c2 = this.f77719p;
                        if (c0520c2 == null) {
                            s.c("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = c0520c2.f77752c;
                            int i17 = c0520c2.f77753d;
                            int i18 = i17 + 1;
                            bArr2[i17] = bD;
                            c0520c2.f77753d = i18 + 1;
                            bArr2[i18] = bD2;
                        }
                    }
                    C0520c c0520c3 = this.f77719p;
                    if (c0520c3.f77753d == (c0520c3.f77751b * 2) - 1) {
                        o();
                    }
                }
            }
        }
    }

    @Override // i3.e, com.google.android.exoplayer2.decoder.c
    public void flush() {
        super.flush();
        this.f77717n = null;
        this.f77718o = null;
        this.f77720q = 0;
        this.f77716m = this.f77715l[0];
        E();
        this.f77719p = null;
    }

    @Override // i3.e
    @Nullable
    /* JADX INFO: renamed from: g */
    public /* bridge */ /* synthetic */ h a() throws SubtitleDecoderException {
        return super.a();
    }

    @Override // com.google.android.exoplayer2.decoder.c
    public String getName() {
        return "Cea708Decoder";
    }

    @Override // i3.e
    @Nullable
    /* JADX INFO: renamed from: h */
    public /* bridge */ /* synthetic */ i c() throws SubtitleDecoderException {
        return super.c();
    }

    @Override // i3.e
    protected boolean k() {
        return this.f77717n != this.f77718o;
    }

    @Override // i3.e
    /* JADX INFO: renamed from: l */
    public /* bridge */ /* synthetic */ void d(h inputBuffer) throws SubtitleDecoderException {
        super.d(inputBuffer);
    }

    @Override // i3.e, com.google.android.exoplayer2.decoder.c
    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }
}
