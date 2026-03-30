package t2;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import androidx.core.view.InputDeviceCompat;
import androidx.databinding.library.baseAdapters.BR;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.o0;
import java.io.IOException;
import k2.w;
import t2.i0;

/* JADX INFO: compiled from: PsExtractor.java */
/* JADX INFO: loaded from: classes.dex */
public final class a0 implements k2.h {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final k2.m f89498l = new k2.m() { // from class: t2.z
        @Override // k2.m
        public final k2.h[] c() {
            return a0.e();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o0 f89499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray<a> f89500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.d0 f89501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y f89502d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f89503e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f89504f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f89505g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f89506h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private x f89507i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private k2.j f89508j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f89509k;

    /* JADX INFO: compiled from: PsExtractor.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m f89510a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final o0 f89511b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final com.google.android.exoplayer2.util.c0 f89512c = new com.google.android.exoplayer2.util.c0(new byte[64]);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f89513d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f89514e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f89515f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f89516g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f89517h;

        public a(m pesPayloadReader, o0 timestampAdjuster) {
            this.f89510a = pesPayloadReader;
            this.f89511b = timestampAdjuster;
        }

        private void b() {
            this.f89512c.r(8);
            this.f89513d = this.f89512c.g();
            this.f89514e = this.f89512c.g();
            this.f89512c.r(6);
            this.f89516g = this.f89512c.h(8);
        }

        private void c() {
            this.f89517h = 0L;
            if (this.f89513d) {
                this.f89512c.r(4);
                long jH = ((long) this.f89512c.h(3)) << 30;
                this.f89512c.r(1);
                long jH2 = jH | ((long) (this.f89512c.h(15) << 15));
                this.f89512c.r(1);
                long jH3 = jH2 | ((long) this.f89512c.h(15));
                this.f89512c.r(1);
                if (!this.f89515f && this.f89514e) {
                    this.f89512c.r(4);
                    long jH4 = ((long) this.f89512c.h(3)) << 30;
                    this.f89512c.r(1);
                    long jH5 = jH4 | ((long) (this.f89512c.h(15) << 15));
                    this.f89512c.r(1);
                    long jH6 = jH5 | ((long) this.f89512c.h(15));
                    this.f89512c.r(1);
                    this.f89511b.b(jH6);
                    this.f89515f = true;
                }
                this.f89517h = this.f89511b.b(jH3);
            }
        }

        public void a(com.google.android.exoplayer2.util.d0 data) throws ParserException {
            data.j(this.f89512c.f6584a, 0, 3);
            this.f89512c.p(0);
            b();
            data.j(this.f89512c.f6584a, 0, this.f89516g);
            this.f89512c.p(0);
            c();
            this.f89510a.f(this.f89517h, 4);
            this.f89510a.c(data);
            this.f89510a.d();
        }

        public void d() {
            this.f89515f = false;
            this.f89510a.a();
        }
    }

    public a0() {
        this(new o0(0L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ k2.h[] e() {
        return new k2.h[]{new a0()};
    }

    private void g(long inputLength) {
        if (this.f89509k) {
            return;
        }
        this.f89509k = true;
        if (this.f89502d.c() == -9223372036854775807L) {
            this.f89508j.g(new w.b(this.f89502d.c()));
            return;
        }
        x xVar = new x(this.f89502d.d(), this.f89502d.c(), inputLength);
        this.f89507i = xVar;
        this.f89508j.g(xVar.b());
    }

    @Override // k2.h
    public void a(long position, long timeUs) {
        boolean z11 = this.f89499a.e() == -9223372036854775807L;
        if (!z11) {
            long jC = this.f89499a.c();
            z11 = (jC == -9223372036854775807L || jC == 0 || jC == timeUs) ? false : true;
        }
        if (z11) {
            this.f89499a.g(timeUs);
        }
        x xVar = this.f89507i;
        if (xVar != null) {
            xVar.h(timeUs);
        }
        for (int i11 = 0; i11 < this.f89500b.size(); i11++) {
            this.f89500b.valueAt(i11).d();
        }
    }

    @Override // k2.h
    public void b(k2.j output) {
        this.f89508j = output;
    }

    @Override // k2.h
    public boolean c(k2.i input) throws IOException {
        byte[] bArr = new byte[14];
        input.g(bArr, 0, 14);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        input.k(bArr[13] & 7);
        input.g(bArr, 0, 3);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    @Override // k2.h
    public int f(k2.i input, k2.v seekPosition) throws IOException {
        m nVar;
        com.google.android.exoplayer2.util.a.i(this.f89508j);
        long length = input.getLength();
        if ((length != -1) && !this.f89502d.e()) {
            return this.f89502d.g(input, seekPosition);
        }
        g(length);
        x xVar = this.f89507i;
        if (xVar != null && xVar.d()) {
            return this.f89507i.c(input, seekPosition);
        }
        input.i();
        long j11 = length != -1 ? length - input.j() : -1L;
        if ((j11 != -1 && j11 < 4) || !input.h(this.f89501c.d(), 0, 4, true)) {
            return -1;
        }
        this.f89501c.P(0);
        int iN = this.f89501c.n();
        if (iN == 441) {
            return -1;
        }
        if (iN == 442) {
            input.g(this.f89501c.d(), 0, 10);
            this.f89501c.P(9);
            input.l((this.f89501c.D() & 7) + 14);
            return 0;
        }
        if (iN == 443) {
            input.g(this.f89501c.d(), 0, 2);
            this.f89501c.P(0);
            input.l(this.f89501c.J() + 6);
            return 0;
        }
        if (((iN & InputDeviceCompat.SOURCE_ANY) >> 8) != 1) {
            input.l(1);
            return 0;
        }
        int i11 = iN & 255;
        a aVar = this.f89500b.get(i11);
        if (!this.f89503e) {
            if (aVar == null) {
                if (i11 == 189) {
                    nVar = new c();
                    this.f89504f = true;
                    this.f89506h = input.getPosition();
                } else if ((i11 & BR.visible) == 192) {
                    nVar = new t();
                    this.f89504f = true;
                    this.f89506h = input.getPosition();
                } else if ((i11 & 240) == 224) {
                    nVar = new n();
                    this.f89505g = true;
                    this.f89506h = input.getPosition();
                } else {
                    nVar = null;
                }
                if (nVar != null) {
                    nVar.e(this.f89508j, new i0.d(i11, 256));
                    aVar = new a(nVar, this.f89499a);
                    this.f89500b.put(i11, aVar);
                }
            }
            if (input.getPosition() > ((this.f89504f && this.f89505g) ? this.f89506h + 8192 : PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED)) {
                this.f89503e = true;
                this.f89508j.l();
            }
        }
        input.g(this.f89501c.d(), 0, 2);
        this.f89501c.P(0);
        int iJ = this.f89501c.J() + 6;
        if (aVar == null) {
            input.l(iJ);
        } else {
            this.f89501c.L(iJ);
            input.readFully(this.f89501c.d(), 0, iJ);
            this.f89501c.P(6);
            aVar.a(this.f89501c);
            com.google.android.exoplayer2.util.d0 d0Var = this.f89501c;
            d0Var.O(d0Var.b());
        }
        return 0;
    }

    public a0(o0 timestampAdjuster) {
        this.f89499a = timestampAdjuster;
        this.f89501c = new com.google.android.exoplayer2.util.d0(4096);
        this.f89500b = new SparseArray<>();
        this.f89502d = new y();
    }

    @Override // k2.h
    public void release() {
    }
}
