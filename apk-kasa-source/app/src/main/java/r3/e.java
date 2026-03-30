package r3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.TrackGroup;
import java.util.List;

/* JADX INFO: compiled from: FixedTrackSelection.java */
/* JADX INFO: loaded from: classes.dex */
public final class e extends b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f87619h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private final Object f87620i;

    public e(TrackGroup group, int track, int type) {
        this(group, track, type, 0, null);
    }

    @Override // com.google.android.exoplayer2.trackselection.b
    public int d() {
        return 0;
    }

    @Override // com.google.android.exoplayer2.trackselection.b
    @Nullable
    public Object q() {
        return this.f87620i;
    }

    @Override // com.google.android.exoplayer2.trackselection.b
    public int t() {
        return this.f87619h;
    }

    public e(TrackGroup group, int track, int type, int reason, @Nullable Object data) {
        super(group, new int[]{track}, type);
        this.f87619h = reason;
        this.f87620i = data;
    }

    @Override // com.google.android.exoplayer2.trackselection.b
    public void i(long playbackPositionUs, long bufferedDurationUs, long availableDurationUs, List<? extends f3.d> queue, f3.e[] mediaChunkIterators) {
    }
}
