package h3;

import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import java.util.List;

/* JADX INFO: compiled from: SubtitleOutputBuffer.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class i extends com.google.android.exoplayer2.decoder.f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private e f77021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f77022b;

    @Override // h3.e
    public long a(int index) {
        return ((e) com.google.android.exoplayer2.util.a.e(this.f77021a)).a(index) + this.f77022b;
    }

    @Override // h3.e
    public int b() {
        return ((e) com.google.android.exoplayer2.util.a.e(this.f77021a)).b();
    }

    @Override // h3.e
    public int c(long timeUs) {
        return ((e) com.google.android.exoplayer2.util.a.e(this.f77021a)).c(timeUs - this.f77022b);
    }

    @Override // com.google.android.exoplayer2.decoder.a
    public void clear() {
        super.clear();
        this.f77021a = null;
    }

    @Override // h3.e
    public List<a> d(long timeUs) {
        return ((e) com.google.android.exoplayer2.util.a.e(this.f77021a)).d(timeUs - this.f77022b);
    }

    public void f(long timeUs, e subtitle, long subsampleOffsetUs) {
        this.timeUs = timeUs;
        this.f77021a = subtitle;
        if (subsampleOffsetUs != LocationRequestCompat.PASSIVE_INTERVAL) {
            timeUs = subsampleOffsetUs;
        }
        this.f77022b = timeUs;
    }
}
