package t2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.o0;
import t2.i0;

/* JADX INFO: compiled from: PesReader.java */
/* JADX INFO: loaded from: classes.dex */
public final class w implements i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f89838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.c0 f89839b = new com.google.android.exoplayer2.util.c0(new byte[10]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f89840c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f89841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private o0 f89842e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f89843f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f89844g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f89845h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f89846i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f89847j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f89848k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f89849l;

    public w(m reader) {
        this.f89838a = reader;
    }

    private boolean d(com.google.android.exoplayer2.util.d0 source, @Nullable byte[] target, int targetLength) {
        int iMin = Math.min(source.a(), targetLength - this.f89841d);
        if (iMin <= 0) {
            return true;
        }
        if (target == null) {
            source.Q(iMin);
        } else {
            source.j(target, this.f89841d, iMin);
        }
        int i11 = this.f89841d + iMin;
        this.f89841d = i11;
        return i11 == targetLength;
    }

    private boolean e() {
        this.f89839b.p(0);
        int iH = this.f89839b.h(24);
        if (iH != 1) {
            StringBuilder sb2 = new StringBuilder(41);
            sb2.append("Unexpected start code prefix: ");
            sb2.append(iH);
            com.google.android.exoplayer2.util.s.h("PesReader", sb2.toString());
            this.f89847j = -1;
            return false;
        }
        this.f89839b.r(8);
        int iH2 = this.f89839b.h(16);
        this.f89839b.r(5);
        this.f89848k = this.f89839b.g();
        this.f89839b.r(2);
        this.f89843f = this.f89839b.g();
        this.f89844g = this.f89839b.g();
        this.f89839b.r(6);
        int iH3 = this.f89839b.h(8);
        this.f89846i = iH3;
        if (iH2 == 0) {
            this.f89847j = -1;
        } else {
            int i11 = ((iH2 + 6) - 9) - iH3;
            this.f89847j = i11;
            if (i11 < 0) {
                StringBuilder sb3 = new StringBuilder(47);
                sb3.append("Found negative packet payload size: ");
                sb3.append(i11);
                com.google.android.exoplayer2.util.s.h("PesReader", sb3.toString());
                this.f89847j = -1;
            }
        }
        return true;
    }

    private void f() {
        this.f89839b.p(0);
        this.f89849l = -9223372036854775807L;
        if (this.f89843f) {
            this.f89839b.r(4);
            long jH = ((long) this.f89839b.h(3)) << 30;
            this.f89839b.r(1);
            long jH2 = jH | ((long) (this.f89839b.h(15) << 15));
            this.f89839b.r(1);
            long jH3 = jH2 | ((long) this.f89839b.h(15));
            this.f89839b.r(1);
            if (!this.f89845h && this.f89844g) {
                this.f89839b.r(4);
                long jH4 = ((long) this.f89839b.h(3)) << 30;
                this.f89839b.r(1);
                long jH5 = jH4 | ((long) (this.f89839b.h(15) << 15));
                this.f89839b.r(1);
                long jH6 = jH5 | ((long) this.f89839b.h(15));
                this.f89839b.r(1);
                this.f89842e.b(jH6);
                this.f89845h = true;
            }
            this.f89849l = this.f89842e.b(jH3);
        }
    }

    private void g(int state) {
        this.f89840c = state;
        this.f89841d = 0;
    }

    @Override // t2.i0
    public final void a() {
        this.f89840c = 0;
        this.f89841d = 0;
        this.f89845h = false;
        this.f89838a.a();
    }

    @Override // t2.i0
    public void b(o0 timestampAdjuster, k2.j extractorOutput, i0.d idGenerator) {
        this.f89842e = timestampAdjuster;
        this.f89838a.e(extractorOutput, idGenerator);
    }

    @Override // t2.i0
    public final void c(com.google.android.exoplayer2.util.d0 data, int flags) throws ParserException {
        com.google.android.exoplayer2.util.a.i(this.f89842e);
        if ((flags & 1) != 0) {
            int i11 = this.f89840c;
            if (i11 != 0 && i11 != 1) {
                if (i11 == 2) {
                    com.google.android.exoplayer2.util.s.h("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i11 != 3) {
                        throw new IllegalStateException();
                    }
                    int i12 = this.f89847j;
                    if (i12 != -1) {
                        StringBuilder sb2 = new StringBuilder(59);
                        sb2.append("Unexpected start indicator: expected ");
                        sb2.append(i12);
                        sb2.append(" more bytes");
                        com.google.android.exoplayer2.util.s.h("PesReader", sb2.toString());
                    }
                    this.f89838a.d();
                }
            }
            g(1);
        }
        while (data.a() > 0) {
            int i13 = this.f89840c;
            if (i13 != 0) {
                if (i13 != 1) {
                    if (i13 == 2) {
                        if (d(data, this.f89839b.f6584a, Math.min(10, this.f89846i)) && d(data, null, this.f89846i)) {
                            f();
                            flags |= this.f89848k ? 4 : 0;
                            this.f89838a.f(this.f89849l, flags);
                            g(3);
                        }
                    } else {
                        if (i13 != 3) {
                            throw new IllegalStateException();
                        }
                        int iA = data.a();
                        int i14 = this.f89847j;
                        int i15 = i14 != -1 ? iA - i14 : 0;
                        if (i15 > 0) {
                            iA -= i15;
                            data.O(data.e() + iA);
                        }
                        this.f89838a.c(data);
                        int i16 = this.f89847j;
                        if (i16 != -1) {
                            int i17 = i16 - iA;
                            this.f89847j = i17;
                            if (i17 == 0) {
                                this.f89838a.d();
                                g(1);
                            }
                        }
                    }
                } else if (d(data, this.f89839b.f6584a, 9)) {
                    g(e() ? 2 : 0);
                }
            } else {
                data.Q(data.a());
            }
        }
    }
}
