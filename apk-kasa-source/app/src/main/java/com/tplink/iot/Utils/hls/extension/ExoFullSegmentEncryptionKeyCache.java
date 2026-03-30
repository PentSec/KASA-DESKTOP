package com.tplink.iot.Utils.hls.extension;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class ExoFullSegmentEncryptionKeyCache {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashMap<Uri, byte[]> f23267a;

    public ExoFullSegmentEncryptionKeyCache(final int i11) {
        this.f23267a = new LinkedHashMap<Uri, byte[]>(i11 + 1, 1.0f, false) { // from class: com.tplink.iot.Utils.hls.extension.ExoFullSegmentEncryptionKeyCache.1
            @Override // java.util.LinkedHashMap
            protected boolean removeEldestEntry(Map.Entry<Uri, byte[]> entry) {
                return size() > i11;
            }
        };
    }

    @Nullable
    public byte[] a(@Nullable Uri uri) {
        if (uri == null) {
            return null;
        }
        return this.f23267a.get(uri);
    }

    @Nullable
    public byte[] b(Uri uri, byte[] bArr) {
        return this.f23267a.put((Uri) com.google.android.exoplayer2.util.a.e(uri), (byte[]) com.google.android.exoplayer2.util.a.e(bArr));
    }

    @Nullable
    public byte[] c(Uri uri) {
        return this.f23267a.remove(com.google.android.exoplayer2.util.a.e(uri));
    }
}
