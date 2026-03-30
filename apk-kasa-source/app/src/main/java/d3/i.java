package d3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;

/* JADX INFO: compiled from: MediaLoadData.java */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f74323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f74324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Format f74325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f74326d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final Object f74327e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f74328f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f74329g;

    public i(int dataType) {
        this(dataType, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public i(int dataType, int trackType, @Nullable Format trackFormat, int trackSelectionReason, @Nullable Object trackSelectionData, long mediaStartTimeMs, long mediaEndTimeMs) {
        this.f74323a = dataType;
        this.f74324b = trackType;
        this.f74325c = trackFormat;
        this.f74326d = trackSelectionReason;
        this.f74327e = trackSelectionData;
        this.f74328f = mediaStartTimeMs;
        this.f74329g = mediaEndTimeMs;
    }
}
