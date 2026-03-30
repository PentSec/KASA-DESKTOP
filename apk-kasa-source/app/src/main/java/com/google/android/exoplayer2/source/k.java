package com.google.android.exoplayer2.source;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.u1;
import com.google.android.exoplayer2.x0;
import java.io.IOException;

/* JADX INFO: compiled from: MediaSource.java */
/* JADX INFO: loaded from: classes.dex */
public interface k {

    /* JADX INFO: compiled from: MediaSource.java */
    public static final class a extends d3.j {
        public a(Object periodUid) {
            super(periodUid);
        }

        public a c(Object newPeriodUid) {
            return new a(super.a(newPeriodUid));
        }

        public a(Object periodUid, long windowSequenceNumber, int nextAdGroupIndex) {
            super(periodUid, windowSequenceNumber, nextAdGroupIndex);
        }

        public a(Object periodUid, int adGroupIndex, int adIndexInAdGroup, long windowSequenceNumber) {
            super(periodUid, adGroupIndex, adIndexInAdGroup, windowSequenceNumber);
        }

        public a(d3.j mediaPeriodId) {
            super(mediaPeriodId);
        }
    }

    /* JADX INFO: compiled from: MediaSource.java */
    public interface b {
        void a(k source, u1 timeline);
    }

    void a(b caller);

    void b(l eventListener);

    x0 c();

    void d() throws IOException;

    @Nullable
    default u1 e() {
        return null;
    }

    void g(Handler handler, l eventListener);

    void h(j mediaPeriod);

    void i(b caller);

    j j(a id2, s3.b allocator, long startPositionUs);

    void k(b caller);

    void m(Handler handler, com.google.android.exoplayer2.drm.q eventListener);

    void n(com.google.android.exoplayer2.drm.q eventListener);

    default boolean o() {
        return true;
    }

    void p(b caller, @Nullable s3.r mediaTransferListener);
}
