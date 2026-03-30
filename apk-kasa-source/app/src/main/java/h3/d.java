package h3;

import com.google.android.exoplayer2.decoder.f;

/* JADX INFO: compiled from: SimpleSubtitleOutputBuffer.java */
/* JADX INFO: loaded from: classes.dex */
final class d extends i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f.a<i> f77018c;

    public d(f.a<i> owner) {
        this.f77018c = owner;
    }

    @Override // com.google.android.exoplayer2.decoder.f
    public final void release() {
        this.f77018c.a(this);
    }
}
