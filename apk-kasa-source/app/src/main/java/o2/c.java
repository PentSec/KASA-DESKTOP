package o2;

import k2.i;
import k2.r;

/* JADX INFO: compiled from: StartOffsetExtractorInput.java */
/* JADX INFO: loaded from: classes.dex */
final class c extends r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f83840b;

    public c(i input, long startOffset) {
        super(input);
        com.google.android.exoplayer2.util.a.a(input.getPosition() >= startOffset);
        this.f83840b = startOffset;
    }

    @Override // k2.r, k2.i
    public long getLength() {
        return super.getLength() - this.f83840b;
    }

    @Override // k2.r, k2.i
    public long getPosition() {
        return super.getPosition() - this.f83840b;
    }

    @Override // k2.r, k2.i
    public long j() {
        return super.j() - this.f83840b;
    }
}
