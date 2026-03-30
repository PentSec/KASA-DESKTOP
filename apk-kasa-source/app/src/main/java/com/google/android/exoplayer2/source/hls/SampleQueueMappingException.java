package com.google.android.exoplayer2.source.hls;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class SampleQueueMappingException extends IOException {
    public SampleQueueMappingException(@Nullable String mimeType) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(mimeType).length() + 60);
        sb2.append("Unable to bind a sample queue to TrackGroup with mime type ");
        sb2.append(mimeType);
        sb2.append(".");
        super(sb2.toString());
    }
}
