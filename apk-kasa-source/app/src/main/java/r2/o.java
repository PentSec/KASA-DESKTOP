package r2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;

/* JADX INFO: compiled from: Track.java */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f87564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f87565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f87566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f87567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f87568e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Format f87569f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f87570g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final long[] f87571h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final long[] f87572i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f87573j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private final p[] f87574k;

    public o(int id2, int type, long timescale, long movieTimescale, long durationUs, Format format, int sampleTransformation, @Nullable p[] sampleDescriptionEncryptionBoxes, int nalUnitLengthFieldLength, @Nullable long[] editListDurations, @Nullable long[] editListMediaTimes) {
        this.f87564a = id2;
        this.f87565b = type;
        this.f87566c = timescale;
        this.f87567d = movieTimescale;
        this.f87568e = durationUs;
        this.f87569f = format;
        this.f87570g = sampleTransformation;
        this.f87574k = sampleDescriptionEncryptionBoxes;
        this.f87573j = nalUnitLengthFieldLength;
        this.f87571h = editListDurations;
        this.f87572i = editListMediaTimes;
    }

    @Nullable
    public p a(int sampleDescriptionIndex) {
        p[] pVarArr = this.f87574k;
        if (pVarArr == null) {
            return null;
        }
        return pVarArr[sampleDescriptionIndex];
    }
}
