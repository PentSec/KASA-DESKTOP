package com.google.android.exoplayer2.drm;

import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.q;
import com.google.android.exoplayer2.drm.r;

/* JADX INFO: compiled from: DrmSessionManager.java */
/* JADX INFO: loaded from: classes.dex */
public interface r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f4553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public static final r f4554b;

    /* JADX INFO: compiled from: DrmSessionManager.java */
    class a implements r {
        a() {
        }

        @Override // com.google.android.exoplayer2.drm.r
        @Nullable
        public DrmSession a(Looper playbackLooper, @Nullable q.a eventDispatcher, Format format) {
            if (format.f4041v == null) {
                return null;
            }
            return new w(new DrmSession.DrmSessionException(new UnsupportedDrmException(1), PlaybackException.ERROR_CODE_DRM_SCHEME_UNSUPPORTED));
        }

        @Override // com.google.android.exoplayer2.drm.r
        @Nullable
        public Class<f0> c(Format format) {
            if (format.f4041v != null) {
                return f0.class;
            }
            return null;
        }
    }

    static {
        a aVar = new a();
        f4553a = aVar;
        f4554b = aVar;
    }

    @Nullable
    DrmSession a(Looper playbackLooper, @Nullable q.a eventDispatcher, Format format);

    default b b(Looper playbackLooper, @Nullable q.a eventDispatcher, Format format) {
        return b.f4555a;
    }

    @Nullable
    Class<? extends x> c(Format format);

    /* JADX INFO: compiled from: DrmSessionManager.java */
    public interface b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f4555a = new b() { // from class: com.google.android.exoplayer2.drm.s
            @Override // com.google.android.exoplayer2.drm.r.b
            public final void release() {
                r.b.a();
            }
        };

        void release();

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void a() {
        }
    }

    default void prepare() {
    }

    default void release() {
    }
}
