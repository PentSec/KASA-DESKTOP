package r3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.n1;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.k;
import com.google.android.exoplayer2.u1;

/* JADX INFO: compiled from: TrackSelector.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private a f87624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private s3.d f87625b;

    /* JADX INFO: compiled from: TrackSelector.java */
    public interface a {
        void a();
    }

    protected final s3.d a() {
        return (s3.d) com.google.android.exoplayer2.util.a.e(this.f87625b);
    }

    public final void b(a listener, s3.d bandwidthMeter) {
        this.f87624a = listener;
        this.f87625b = bandwidthMeter;
    }

    protected final void c() {
        a aVar = this.f87624a;
        if (aVar != null) {
            aVar.a();
        }
    }

    public abstract void d(@Nullable Object info);

    public abstract i e(n1[] rendererCapabilities, TrackGroupArray trackGroups, k.a periodId, u1 timeline) throws ExoPlaybackException;
}
