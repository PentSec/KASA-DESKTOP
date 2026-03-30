package xo;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.d;
import java.util.ArrayList;
import java.util.List;
import t2.c0;
import t2.d0;
import t2.f;
import t2.i;
import t2.i0;
import t2.k;
import t2.l;
import t2.p;
import t2.q;
import t2.r;
import t2.s;
import t2.t;
import t2.v;
import t2.w;

/* JADX INFO: compiled from: ExoTsPayloadReaderFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements i0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f92860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<Format> f92861b;

    public b(int i11, List<Format> list) {
        this.f92860a = i11;
        this.f92861b = list;
    }

    private d0 c(i0.b bVar) {
        return new d0(d(bVar));
    }

    private List<Format> d(i0.b bVar) {
        String str;
        int i11;
        if (e(32)) {
            return this.f92861b;
        }
        com.google.android.exoplayer2.util.d0 d0Var = new com.google.android.exoplayer2.util.d0(bVar.f89640d);
        List<Format> arrayList = this.f92861b;
        while (d0Var.a() > 0) {
            int iD = d0Var.D();
            int iE = d0Var.e() + d0Var.D();
            if (iD == 134) {
                arrayList = new ArrayList<>();
                int iD2 = d0Var.D() & 31;
                for (int i12 = 0; i12 < iD2; i12++) {
                    String strA = d0Var.A(3);
                    int iD3 = d0Var.D();
                    boolean z11 = (iD3 & 128) != 0;
                    if (z11) {
                        i11 = iD3 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i11 = 1;
                    }
                    byte bD = (byte) d0Var.D();
                    d0Var.Q(1);
                    arrayList.add(new Format.b().e0(str).V(strA).F(i11).T(z11 ? d.b((bD & 64) != 0) : null).E());
                }
            }
            d0Var.P(iE);
        }
        return arrayList;
    }

    private boolean e(int i11) {
        return (i11 & this.f92860a) != 0;
    }

    @Override // t2.i0.c
    public SparseArray<i0> a() {
        return new SparseArray<>();
    }

    @Override // t2.i0.c
    @Nullable
    public i0 b(int i11, i0.b bVar) {
        if (i11 == 3 || i11 == 4) {
            return new w(new t(bVar.f89638b));
        }
        if (i11 == 15) {
            if (e(2)) {
                return null;
            }
            return new w(new i(false, bVar.f89638b));
        }
        if (i11 == 17) {
            if (e(2)) {
                return null;
            }
            return new w(new s(bVar.f89638b));
        }
        if (i11 == 21) {
            return new w(new r());
        }
        if (i11 == 27) {
            if (e(4)) {
                return null;
            }
            return new w(new p(c(bVar), e(1), e(8)));
        }
        if (i11 == 36) {
            return new w(new q(c(bVar)));
        }
        if (i11 == 89) {
            return new w(new l(bVar.f89639c));
        }
        if (i11 != 138) {
            if (i11 == 172) {
                return new w(new f(bVar.f89638b));
            }
            if (i11 == 257) {
                return new c0(new v("application/vnd.dvb.ait"));
            }
            if (i11 != 129) {
                if (i11 != 130) {
                    if (i11 == 134) {
                        if (e(16)) {
                            return null;
                        }
                        return new c0(new v("application/x-scte35"));
                    }
                    if (i11 != 135) {
                        if (i11 == 144) {
                            return new w(new c(bVar.f89638b, 0));
                        }
                        if (i11 != 145) {
                            return null;
                        }
                        return new w(new c(bVar.f89638b, 1));
                    }
                } else if (!e(64)) {
                    return null;
                }
            }
            return new w(new t2.c(bVar.f89638b));
        }
        return new w(new k(bVar.f89638b));
    }
}
