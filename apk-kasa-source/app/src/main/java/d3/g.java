package d3;

import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.u0;

/* JADX INFO: compiled from: EmptySampleStream.java */
/* JADX INFO: loaded from: classes.dex */
public final class g implements s {
    @Override // d3.s
    public int a(u0 formatHolder, DecoderInputBuffer buffer, int readFlags) {
        buffer.setFlags(4);
        return -4;
    }

    @Override // d3.s
    public int c(long positionUs) {
        return 0;
    }

    @Override // d3.s
    public boolean isReady() {
        return true;
    }

    @Override // d3.s
    public void b() {
    }
}
