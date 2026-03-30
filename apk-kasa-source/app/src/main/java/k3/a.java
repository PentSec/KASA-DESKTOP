package k3;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.s0;
import h3.a;
import h3.c;
import h3.e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: PgsDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final d0 f80577o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final d0 f80578p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C0576a f80579q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private Inflater f80580r;

    /* JADX INFO: renamed from: k3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PgsDecoder.java */
    private static final class C0576a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d0 f80581a = new d0();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f80582b = new int[256];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f80583c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f80584d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f80585e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f80586f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f80587g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f80588h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f80589i;

        /* JADX INFO: Access modifiers changed from: private */
        public void e(d0 buffer, int sectionLength) {
            int iG;
            if (sectionLength < 4) {
                return;
            }
            buffer.Q(3);
            int i11 = sectionLength - 4;
            if ((buffer.D() & 128) != 0) {
                if (i11 < 7 || (iG = buffer.G()) < 4) {
                    return;
                }
                this.f80588h = buffer.J();
                this.f80589i = buffer.J();
                this.f80581a.L(iG - 4);
                i11 -= 7;
            }
            int iE = this.f80581a.e();
            int iF = this.f80581a.f();
            if (iE >= iF || i11 <= 0) {
                return;
            }
            int iMin = Math.min(i11, iF - iE);
            buffer.j(this.f80581a.d(), iE, iMin);
            this.f80581a.P(iE + iMin);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(d0 buffer, int sectionLength) {
            if (sectionLength < 19) {
                return;
            }
            this.f80584d = buffer.J();
            this.f80585e = buffer.J();
            buffer.Q(11);
            this.f80586f = buffer.J();
            this.f80587g = buffer.J();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(d0 buffer, int sectionLength) {
            if (sectionLength % 5 != 2) {
                return;
            }
            buffer.Q(2);
            Arrays.fill(this.f80582b, 0);
            int i11 = sectionLength / 5;
            for (int i12 = 0; i12 < i11; i12++) {
                int iD = buffer.D();
                int iD2 = buffer.D();
                int iD3 = buffer.D();
                int iD4 = buffer.D();
                double d11 = iD2;
                double d12 = iD3 - 128;
                double d13 = iD4 - 128;
                this.f80582b[iD] = (s0.q((int) ((d11 - (0.34414d * d13)) - (d12 * 0.71414d)), 0, 255) << 8) | (buffer.D() << 24) | (s0.q((int) ((1.402d * d12) + d11), 0, 255) << 16) | s0.q((int) (d11 + (d13 * 1.772d)), 0, 255);
            }
            this.f80583c = true;
        }

        @Nullable
        public h3.a d() {
            int iD;
            if (this.f80584d == 0 || this.f80585e == 0 || this.f80588h == 0 || this.f80589i == 0 || this.f80581a.f() == 0 || this.f80581a.e() != this.f80581a.f() || !this.f80583c) {
                return null;
            }
            this.f80581a.P(0);
            int i11 = this.f80588h * this.f80589i;
            int[] iArr = new int[i11];
            int i12 = 0;
            while (i12 < i11) {
                int iD2 = this.f80581a.D();
                if (iD2 != 0) {
                    iD = i12 + 1;
                    iArr[i12] = this.f80582b[iD2];
                } else {
                    int iD3 = this.f80581a.D();
                    if (iD3 != 0) {
                        iD = ((iD3 & 64) == 0 ? iD3 & 63 : ((iD3 & 63) << 8) | this.f80581a.D()) + i12;
                        Arrays.fill(iArr, i12, iD, (iD3 & 128) == 0 ? 0 : this.f80582b[this.f80581a.D()]);
                    }
                }
                i12 = iD;
            }
            return new a.b().f(Bitmap.createBitmap(iArr, this.f80588h, this.f80589i, Bitmap.Config.ARGB_8888)).k(this.f80586f / this.f80584d).l(0).h(this.f80587g / this.f80585e, 0).i(0).n(this.f80588h / this.f80584d).g(this.f80589i / this.f80585e).a();
        }

        public void h() {
            this.f80584d = 0;
            this.f80585e = 0;
            this.f80586f = 0;
            this.f80587g = 0;
            this.f80588h = 0;
            this.f80589i = 0;
            this.f80581a.L(0);
            this.f80583c = false;
        }
    }

    public a() {
        super("PgsDecoder");
        this.f80577o = new d0();
        this.f80578p = new d0();
        this.f80579q = new C0576a();
    }

    private void B(d0 buffer) {
        if (buffer.a() <= 0 || buffer.h() != 120) {
            return;
        }
        if (this.f80580r == null) {
            this.f80580r = new Inflater();
        }
        if (s0.k0(buffer, this.f80578p, this.f80580r)) {
            buffer.N(this.f80578p.d(), this.f80578p.f());
        }
    }

    @Nullable
    private static h3.a C(d0 buffer, C0576a cueBuilder) {
        int iF = buffer.f();
        int iD = buffer.D();
        int iJ = buffer.J();
        int iE = buffer.e() + iJ;
        h3.a aVarD = null;
        if (iE > iF) {
            buffer.P(iF);
            return null;
        }
        if (iD != 128) {
            switch (iD) {
                case 20:
                    cueBuilder.g(buffer, iJ);
                    break;
                case 21:
                    cueBuilder.e(buffer, iJ);
                    break;
                case 22:
                    cueBuilder.f(buffer, iJ);
                    break;
            }
        } else {
            aVarD = cueBuilder.d();
            cueBuilder.h();
        }
        buffer.P(iE);
        return aVarD;
    }

    @Override // h3.c
    protected e A(byte[] data, int size, boolean reset) throws SubtitleDecoderException {
        this.f80577o.N(data, size);
        B(this.f80577o);
        this.f80579q.h();
        ArrayList arrayList = new ArrayList();
        while (this.f80577o.a() >= 3) {
            h3.a aVarC = C(this.f80577o, this.f80579q);
            if (aVarC != null) {
                arrayList.add(aVarC);
            }
        }
        return new b(Collections.unmodifiableList(arrayList));
    }
}
