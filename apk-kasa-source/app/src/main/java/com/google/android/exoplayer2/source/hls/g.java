package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.o0;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: HlsExtractorFactory.java */
/* JADX INFO: loaded from: classes.dex */
public interface g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f5434a = new d();

    j a(Uri uri, Format format, @Nullable List<Format> muxedCaptionFormats, o0 timestampAdjuster, Map<String, List<String>> responseHeaders, k2.i sniffingExtractorInput) throws IOException;
}
