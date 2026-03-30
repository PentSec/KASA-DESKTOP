package com.google.android.exoplayer2.upstream.cache;

import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public interface Cache {

    public static class CacheException extends IOException {
        public CacheException(String message) {
            super(message);
        }

        public CacheException(Throwable cause) {
            super(cause);
        }

        public CacheException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    public interface a {
        void a(Cache cache, t3.c span);

        void b(Cache cache, t3.c oldSpan, t3.c newSpan);

        void f(Cache cache, t3.c span);
    }

    t3.d a(String key);

    @WorkerThread
    void b(String key, t3.e mutations) throws CacheException;

    void c(t3.c holeSpan);

    @WorkerThread
    t3.c d(String key, long position, long length) throws InterruptedException, CacheException;

    @WorkerThread
    void e(t3.c span);

    @WorkerThread
    File f(String key, long position, long length) throws CacheException;

    @Nullable
    @WorkerThread
    t3.c g(String key, long position, long length) throws CacheException;

    @WorkerThread
    void h(File file, long length) throws CacheException;
}
