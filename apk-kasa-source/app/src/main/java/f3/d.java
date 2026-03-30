package f3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;

/* JADX INFO: compiled from: MediaChunk.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class d extends b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f75643j;

    public d(com.google.android.exoplayer2.upstream.a dataSource, com.google.android.exoplayer2.upstream.b dataSpec, Format trackFormat, int trackSelectionReason, @Nullable Object trackSelectionData, long startTimeUs, long endTimeUs, long chunkIndex) {
        super(dataSource, dataSpec, 1, trackFormat, trackSelectionReason, trackSelectionData, startTimeUs, endTimeUs);
        com.google.android.exoplayer2.util.a.e(trackFormat);
        this.f75643j = chunkIndex;
    }

    public long g() {
        long j11 = this.f75643j;
        if (j11 != -1) {
            return 1 + j11;
        }
        return -1L;
    }
}
