package r3;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;

/* JADX INFO: compiled from: TrackSelection.java */
/* JADX INFO: loaded from: classes.dex */
public interface f {
    int a(int index);

    int g(int indexInTrackGroup);

    TrackGroup h();

    int length();

    Format o(int index);

    int s(Format format);
}
