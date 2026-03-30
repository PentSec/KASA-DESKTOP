package t2;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import t2.i0;

/* JADX INFO: compiled from: DefaultTsPayloadReaderFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class j implements i0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f89646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<Format> f89647b;

    public j(int flags) {
        this(flags, ImmutableList.of());
    }

    private d0 c(i0.b esInfo) {
        return new d0(e(esInfo));
    }

    private k0 d(i0.b esInfo) {
        return new k0(e(esInfo));
    }

    private List<Format> e(i0.b esInfo) {
        String str;
        int i11;
        if (f(32)) {
            return this.f89647b;
        }
        com.google.android.exoplayer2.util.d0 d0Var = new com.google.android.exoplayer2.util.d0(esInfo.f89640d);
        List<Format> arrayList = this.f89647b;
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
                    arrayList.add(new Format.b().e0(str).V(strA).F(i11).T(z11 ? com.google.android.exoplayer2.util.d.b((bD & 64) != 0) : null).E());
                }
            }
            d0Var.P(iE);
        }
        return arrayList;
    }

    private boolean f(int flag) {
        return (flag & this.f89646a) != 0;
    }

    @Override // t2.i0.c
    public SparseArray<i0> a() {
        return new SparseArray<>();
    }

    @Override // t2.i0.c
    @Nullable
    public i0 b(int streamType, i0.b esInfo) {
        if (streamType == 2) {
            return new w(new n(d(esInfo)));
        }
        if (streamType == 3 || streamType == 4) {
            return new w(new t(esInfo.f89638b));
        }
        if (streamType == 21) {
            return new w(new r());
        }
        if (streamType == 27) {
            if (f(4)) {
                return null;
            }
            return new w(new p(c(esInfo), f(1), f(8)));
        }
        if (streamType == 36) {
            return new w(new q(c(esInfo)));
        }
        if (streamType == 89) {
            return new w(new l(esInfo.f89639c));
        }
        if (streamType != 138) {
            if (streamType == 172) {
                return new w(new f(esInfo.f89638b));
            }
            if (streamType == 257) {
                return new c0(new v("application/vnd.dvb.ait"));
            }
            if (streamType != 129) {
                if (streamType != 130) {
                    if (streamType == 134) {
                        if (f(16)) {
                            return null;
                        }
                        return new c0(new v("application/x-scte35"));
                    }
                    if (streamType != 135) {
                        switch (streamType) {
                            case 15:
                                if (f(2)) {
                                    return null;
                                }
                                return new w(new i(false, esInfo.f89638b));
                            case 16:
                                return new w(new o(d(esInfo)));
                            case 17:
                                if (f(2)) {
                                    return null;
                                }
                                return new w(new s(esInfo.f89638b));
                            default:
                                return null;
                        }
                    }
                } else if (!f(64)) {
                    return null;
                }
            }
            return new w(new c(esInfo.f89638b));
        }
        return new w(new k(esInfo.f89638b));
    }

    public j(int flags, List<Format> closedCaptionFormats) {
        this.f89646a = flags;
        this.f89647b = closedCaptionFormats;
    }
}
