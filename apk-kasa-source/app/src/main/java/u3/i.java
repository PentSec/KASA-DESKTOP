package u3;

import android.media.MediaFormat;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;

/* JADX INFO: compiled from: VideoFrameMetadataListener.java */
/* JADX INFO: loaded from: classes.dex */
public interface i {
    void a(long presentationTimeUs, long releaseTimeNs, Format format, @Nullable MediaFormat mediaFormat);
}
