package com.google.android.exoplayer2.drm;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.q;
import java.io.IOException;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public interface DrmSession {

    public static class DrmSessionException extends IOException {
        public final int errorCode;

        public DrmSessionException(Throwable cause, int errorCode) {
            super(cause);
            this.errorCode = errorCode;
        }
    }

    static void d(@Nullable DrmSession previousSession, @Nullable DrmSession newSession) {
        if (previousSession == newSession) {
            return;
        }
        if (newSession != null) {
            newSession.f(null);
        }
        if (previousSession != null) {
            previousSession.b(null);
        }
    }

    @Nullable
    DrmSessionException a();

    void b(@Nullable q.a eventDispatcher);

    default boolean c() {
        return false;
    }

    @Nullable
    Map<String, String> e();

    void f(@Nullable q.a eventDispatcher);

    UUID g();

    int getState();

    @Nullable
    x h();
}
