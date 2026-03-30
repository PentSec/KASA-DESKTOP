package d3;

import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.u0;
import java.io.IOException;

/* JADX INFO: compiled from: SampleStream.java */
/* JADX INFO: loaded from: classes.dex */
public interface s {
    int a(u0 formatHolder, DecoderInputBuffer buffer, int readFlags);

    void b() throws IOException;

    int c(long positionUs);

    boolean isReady();
}
