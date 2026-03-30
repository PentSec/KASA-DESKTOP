package r3;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.util.s0;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: BaseTrackSelection.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements com.google.android.exoplayer2.trackselection.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final TrackGroup f87612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f87613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int[] f87614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f87615d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Format[] f87616e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long[] f87617f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f87618g;

    public b(TrackGroup group, int... tracks) {
        this(group, tracks, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int w(Format format, Format format2) {
        return format2.f4033i - format.f4033i;
    }

    @Override // r3.f
    public final int a(int index) {
        return this.f87614c[index];
    }

    @Override // com.google.android.exoplayer2.trackselection.b
    public boolean e(int index, long nowMs) {
        return this.f87617f[index] > nowMs;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f87612a == bVar.f87612a && Arrays.equals(this.f87614c, bVar.f87614c);
    }

    @Override // r3.f
    public final int g(int indexInTrackGroup) {
        for (int i11 = 0; i11 < this.f87613b; i11++) {
            if (this.f87614c[i11] == indexInTrackGroup) {
                return i11;
            }
        }
        return -1;
    }

    @Override // r3.f
    public final TrackGroup h() {
        return this.f87612a;
    }

    public int hashCode() {
        if (this.f87618g == 0) {
            this.f87618g = (System.identityHashCode(this.f87612a) * 31) + Arrays.hashCode(this.f87614c);
        }
        return this.f87618g;
    }

    @Override // com.google.android.exoplayer2.trackselection.b
    public int j(long playbackPositionUs, List<? extends f3.d> queue) {
        return queue.size();
    }

    @Override // com.google.android.exoplayer2.trackselection.b
    public final int k() {
        return this.f87614c[d()];
    }

    @Override // com.google.android.exoplayer2.trackselection.b
    public final Format l() {
        return this.f87616e[d()];
    }

    @Override // r3.f
    public final int length() {
        return this.f87614c.length;
    }

    @Override // com.google.android.exoplayer2.trackselection.b
    public boolean n(int index, long exclusionDurationMs) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zE = e(index, jElapsedRealtime);
        int i11 = 0;
        while (i11 < this.f87613b && !zE) {
            zE = (i11 == index || e(i11, jElapsedRealtime)) ? false : true;
            i11++;
        }
        if (!zE) {
            return false;
        }
        long[] jArr = this.f87617f;
        jArr[index] = Math.max(jArr[index], s0.b(jElapsedRealtime, exclusionDurationMs, LocationRequestCompat.PASSIVE_INTERVAL));
        return true;
    }

    @Override // r3.f
    public final Format o(int index) {
        return this.f87616e[index];
    }

    @Override // r3.f
    public final int s(Format format) {
        for (int i11 = 0; i11 < this.f87613b; i11++) {
            if (this.f87616e[i11] == format) {
                return i11;
            }
        }
        return -1;
    }

    public b(TrackGroup group, int[] tracks, int type) {
        int i11 = 0;
        com.google.android.exoplayer2.util.a.g(tracks.length > 0);
        this.f87615d = type;
        this.f87612a = (TrackGroup) com.google.android.exoplayer2.util.a.e(group);
        int length = tracks.length;
        this.f87613b = length;
        this.f87616e = new Format[length];
        for (int i12 = 0; i12 < tracks.length; i12++) {
            this.f87616e[i12] = group.a(tracks[i12]);
        }
        Arrays.sort(this.f87616e, new Comparator() { // from class: r3.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return b.w((Format) obj, (Format) obj2);
            }
        });
        this.f87614c = new int[this.f87613b];
        while (true) {
            int i13 = this.f87613b;
            if (i11 >= i13) {
                this.f87617f = new long[i13];
                return;
            } else {
                this.f87614c[i11] = group.b(this.f87616e[i11]);
                i11++;
            }
        }
    }

    @Override // com.google.android.exoplayer2.trackselection.b
    public void b() {
    }

    @Override // com.google.android.exoplayer2.trackselection.b
    public void c() {
    }

    @Override // com.google.android.exoplayer2.trackselection.b
    public void p(float playbackSpeed) {
    }
}
