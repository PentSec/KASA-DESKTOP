package com.google.android.exoplayer2;

import android.util.Pair;
import com.google.android.exoplayer2.u1;

/* JADX INFO: compiled from: AbstractConcatenatedTimeline.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends u1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f4072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.exoplayer2.source.x f4073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f4074e;

    public a(boolean isAtomic, com.google.android.exoplayer2.source.x shuffleOrder) {
        this.f4074e = isAtomic;
        this.f4073d = shuffleOrder;
        this.f4072c = shuffleOrder.getLength();
    }

    private int B(int childIndex, boolean shuffleModeEnabled) {
        if (shuffleModeEnabled) {
            return this.f4073d.b(childIndex);
        }
        if (childIndex < this.f4072c - 1) {
            return childIndex + 1;
        }
        return -1;
    }

    private int C(int childIndex, boolean shuffleModeEnabled) {
        if (shuffleModeEnabled) {
            return this.f4073d.a(childIndex);
        }
        if (childIndex > 0) {
            return childIndex - 1;
        }
        return -1;
    }

    public static Object v(Object concatenatedUid) {
        return ((Pair) concatenatedUid).second;
    }

    public static Object w(Object concatenatedUid) {
        return ((Pair) concatenatedUid).first;
    }

    public static Object y(Object childTimelineUid, Object childPeriodOrWindowUid) {
        return Pair.create(childTimelineUid, childPeriodOrWindowUid);
    }

    protected abstract int A(int childIndex);

    protected abstract u1 D(int childIndex);

    @Override // com.google.android.exoplayer2.u1
    public int a(boolean shuffleModeEnabled) {
        if (this.f4072c == 0) {
            return -1;
        }
        if (this.f4074e) {
            shuffleModeEnabled = false;
        }
        int iE = shuffleModeEnabled ? this.f4073d.e() : 0;
        while (D(iE).q()) {
            iE = B(iE, shuffleModeEnabled);
            if (iE == -1) {
                return -1;
            }
        }
        return A(iE) + D(iE).a(shuffleModeEnabled);
    }

    @Override // com.google.android.exoplayer2.u1
    public final int b(Object uid) {
        int iB;
        if (!(uid instanceof Pair)) {
            return -1;
        }
        Object objW = w(uid);
        Object objV = v(uid);
        int iS = s(objW);
        if (iS == -1 || (iB = D(iS).b(objV)) == -1) {
            return -1;
        }
        return z(iS) + iB;
    }

    @Override // com.google.android.exoplayer2.u1
    public int c(boolean shuffleModeEnabled) {
        int i11 = this.f4072c;
        if (i11 == 0) {
            return -1;
        }
        if (this.f4074e) {
            shuffleModeEnabled = false;
        }
        int iC = shuffleModeEnabled ? this.f4073d.c() : i11 - 1;
        while (D(iC).q()) {
            iC = C(iC, shuffleModeEnabled);
            if (iC == -1) {
                return -1;
            }
        }
        return A(iC) + D(iC).c(shuffleModeEnabled);
    }

    @Override // com.google.android.exoplayer2.u1
    public int e(int windowIndex, int repeatMode, boolean shuffleModeEnabled) {
        if (this.f4074e) {
            if (repeatMode == 1) {
                repeatMode = 2;
            }
            shuffleModeEnabled = false;
        }
        int iU = u(windowIndex);
        int iA = A(iU);
        int iE = D(iU).e(windowIndex - iA, repeatMode != 2 ? repeatMode : 0, shuffleModeEnabled);
        if (iE != -1) {
            return iA + iE;
        }
        int iB = B(iU, shuffleModeEnabled);
        while (iB != -1 && D(iB).q()) {
            iB = B(iB, shuffleModeEnabled);
        }
        if (iB != -1) {
            return A(iB) + D(iB).a(shuffleModeEnabled);
        }
        if (repeatMode == 2) {
            return a(shuffleModeEnabled);
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.u1
    public final u1.b g(int periodIndex, u1.b period, boolean setIds) {
        int iT = t(periodIndex);
        int iA = A(iT);
        D(iT).g(periodIndex - z(iT), period, setIds);
        period.f5978c += iA;
        if (setIds) {
            period.f5977b = y(x(iT), com.google.android.exoplayer2.util.a.e(period.f5977b));
        }
        return period;
    }

    @Override // com.google.android.exoplayer2.u1
    public final u1.b h(Object periodUid, u1.b period) {
        Object objW = w(periodUid);
        Object objV = v(periodUid);
        int iS = s(objW);
        int iA = A(iS);
        D(iS).h(objV, period);
        period.f5978c += iA;
        period.f5977b = periodUid;
        return period;
    }

    @Override // com.google.android.exoplayer2.u1
    public int l(int windowIndex, int repeatMode, boolean shuffleModeEnabled) {
        if (this.f4074e) {
            if (repeatMode == 1) {
                repeatMode = 2;
            }
            shuffleModeEnabled = false;
        }
        int iU = u(windowIndex);
        int iA = A(iU);
        int iL = D(iU).l(windowIndex - iA, repeatMode != 2 ? repeatMode : 0, shuffleModeEnabled);
        if (iL != -1) {
            return iA + iL;
        }
        int iC = C(iU, shuffleModeEnabled);
        while (iC != -1 && D(iC).q()) {
            iC = C(iC, shuffleModeEnabled);
        }
        if (iC != -1) {
            return A(iC) + D(iC).c(shuffleModeEnabled);
        }
        if (repeatMode == 2) {
            return c(shuffleModeEnabled);
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.u1
    public final Object m(int periodIndex) {
        int iT = t(periodIndex);
        return y(x(iT), D(iT).m(periodIndex - z(iT)));
    }

    @Override // com.google.android.exoplayer2.u1
    public final u1.c o(int windowIndex, u1.c window, long defaultPositionProjectionUs) {
        int iU = u(windowIndex);
        int iA = A(iU);
        int iZ = z(iU);
        D(iU).o(windowIndex - iA, window, defaultPositionProjectionUs);
        Object objX = x(iU);
        if (!u1.c.f5983r.equals(window.f5987a)) {
            objX = y(objX, window.f5987a);
        }
        window.f5987a = objX;
        window.f6001o += iZ;
        window.f6002p += iZ;
        return window;
    }

    protected abstract int s(Object childUid);

    protected abstract int t(int periodIndex);

    protected abstract int u(int windowIndex);

    protected abstract Object x(int childIndex);

    protected abstract int z(int childIndex);
}
