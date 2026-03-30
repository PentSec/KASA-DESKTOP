package d3;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: LoadEventInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final AtomicLong f74315h = new AtomicLong();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f74316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.b f74317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uri f74318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map<String, List<String>> f74319d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f74320e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f74321f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f74322g;

    public h(long loadTaskId, com.google.android.exoplayer2.upstream.b dataSpec, long elapsedRealtimeMs) {
        this(loadTaskId, dataSpec, dataSpec.f6412a, Collections.emptyMap(), elapsedRealtimeMs, 0L, 0L);
    }

    public static long a() {
        return f74315h.getAndIncrement();
    }

    public h(long loadTaskId, com.google.android.exoplayer2.upstream.b dataSpec, Uri uri, Map<String, List<String>> responseHeaders, long elapsedRealtimeMs, long loadDurationMs, long bytesLoaded) {
        this.f74316a = loadTaskId;
        this.f74317b = dataSpec;
        this.f74318c = uri;
        this.f74319d = responseHeaders;
        this.f74320e = elapsedRealtimeMs;
        this.f74321f = loadDurationMs;
        this.f74322g = bytesLoaded;
    }
}
