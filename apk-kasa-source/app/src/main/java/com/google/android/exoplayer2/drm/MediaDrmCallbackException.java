package com.google.android.exoplayer2.drm;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class MediaDrmCallbackException extends IOException {
    public final long bytesLoaded;
    public final com.google.android.exoplayer2.upstream.b dataSpec;
    public final Map<String, List<String>> responseHeaders;
    public final Uri uriAfterRedirects;

    public MediaDrmCallbackException(com.google.android.exoplayer2.upstream.b dataSpec, Uri uriAfterRedirects, Map<String, List<String>> responseHeaders, long bytesLoaded, Throwable cause) {
        super(cause);
        this.dataSpec = dataSpec;
        this.uriAfterRedirects = uriAfterRedirects;
        this.responseHeaders = responseHeaders;
        this.bytesLoaded = bytesLoaded;
    }
}
