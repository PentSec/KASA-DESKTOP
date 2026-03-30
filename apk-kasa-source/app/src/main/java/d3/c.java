package d3;

import androidx.core.location.LocationRequestCompat;
import com.google.android.exoplayer2.source.w;

/* JADX INFO: compiled from: CompositeSequenceableLoader.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final w[] f74313a;

    public c(w[] loaders) {
        this.f74313a = loaders;
    }

    @Override // com.google.android.exoplayer2.source.w
    public boolean a() {
        for (w wVar : this.f74313a) {
            if (wVar.a()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.w
    public boolean c(long positionUs) {
        boolean zC;
        boolean z11 = false;
        do {
            long jF = f();
            if (jF == Long.MIN_VALUE) {
                break;
            }
            zC = false;
            for (w wVar : this.f74313a) {
                long jF2 = wVar.f();
                boolean z12 = jF2 != Long.MIN_VALUE && jF2 <= positionUs;
                if (jF2 == jF || z12) {
                    zC |= wVar.c(positionUs);
                }
            }
            z11 |= zC;
        } while (zC);
        return z11;
    }

    @Override // com.google.android.exoplayer2.source.w
    public final long d() {
        long jMin = Long.MAX_VALUE;
        for (w wVar : this.f74313a) {
            long jD = wVar.d();
            if (jD != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jD);
            }
        }
        if (jMin == LocationRequestCompat.PASSIVE_INTERVAL) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // com.google.android.exoplayer2.source.w
    public final void e(long positionUs) {
        for (w wVar : this.f74313a) {
            wVar.e(positionUs);
        }
    }

    @Override // com.google.android.exoplayer2.source.w
    public final long f() {
        long jMin = Long.MAX_VALUE;
        for (w wVar : this.f74313a) {
            long jF = wVar.f();
            if (jF != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jF);
            }
        }
        if (jMin == LocationRequestCompat.PASSIVE_INTERVAL) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }
}
