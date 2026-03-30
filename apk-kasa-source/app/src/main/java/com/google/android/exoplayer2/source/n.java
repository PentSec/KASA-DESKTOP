package com.google.android.exoplayer2.source;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ProgressiveMediaExtractor.java */
/* JADX INFO: loaded from: classes.dex */
public interface n {

    /* JADX INFO: compiled from: ProgressiveMediaExtractor.java */
    public interface a {
        n a();
    }

    void a(long position, long seekTimeUs);

    long b();

    int c(k2.v positionHolder) throws IOException;

    void d(s3.f dataReader, Uri uri, Map<String, List<String>> responseHeaders, long position, long length, k2.j output) throws IOException;

    void e();

    void release();
}
