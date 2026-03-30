package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.upstream.cache.Cache;

/* JADX INFO: compiled from: CacheEvictor.java */
/* JADX INFO: loaded from: classes.dex */
public interface b extends Cache.a {
    boolean c();

    void d(Cache cache, String key, long position, long length);

    void e();
}
