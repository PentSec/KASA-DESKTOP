package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class FullSegmentEncryptionKeyCache {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashMap<Uri, byte[]> f5355a;

    public FullSegmentEncryptionKeyCache(final int maxSize) {
        this.f5355a = new LinkedHashMap<Uri, byte[]>(this, maxSize + 1, 1.0f, false) { // from class: com.google.android.exoplayer2.source.hls.FullSegmentEncryptionKeyCache.1
            @Override // java.util.LinkedHashMap
            protected boolean removeEldestEntry(Map.Entry<Uri, byte[]> eldest) {
                return size() > maxSize;
            }
        };
    }

    @Nullable
    public byte[] a(@Nullable Uri uri) {
        if (uri == null) {
            return null;
        }
        return this.f5355a.get(uri);
    }

    @Nullable
    public byte[] b(Uri uri, byte[] encryptionKey) {
        return this.f5355a.put((Uri) com.google.android.exoplayer2.util.a.e(uri), (byte[]) com.google.android.exoplayer2.util.a.e(encryptionKey));
    }

    @Nullable
    public byte[] c(Uri uri) {
        return this.f5355a.remove(com.google.android.exoplayer2.util.a.e(uri));
    }
}
