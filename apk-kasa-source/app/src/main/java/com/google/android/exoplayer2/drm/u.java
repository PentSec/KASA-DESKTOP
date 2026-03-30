package com.google.android.exoplayer2.drm;

import android.media.DeniedByServerException;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManager;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: compiled from: DrmUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: compiled from: DrmUtil.java */
    @RequiresApi(18)
    private static final class a {
        @DoNotInline
        public static boolean a(@Nullable Throwable throwable) {
            return throwable instanceof DeniedByServerException;
        }

        @DoNotInline
        public static boolean b(@Nullable Throwable throwable) {
            return throwable instanceof NotProvisionedException;
        }
    }

    /* JADX INFO: compiled from: DrmUtil.java */
    @RequiresApi(21)
    private static final class b {
        @DoNotInline
        public static boolean a(@Nullable Throwable throwable) {
            return throwable instanceof MediaDrm.MediaDrmStateException;
        }

        @DoNotInline
        public static int b(Throwable throwable) {
            return com.google.android.exoplayer2.i.b(s0.Q(((MediaDrm.MediaDrmStateException) throwable).getDiagnosticInfo()));
        }
    }

    /* JADX INFO: compiled from: DrmUtil.java */
    @RequiresApi(23)
    private static final class c {
        @DoNotInline
        public static boolean a(@Nullable Throwable throwable) {
            return throwable instanceof MediaDrmResetException;
        }
    }

    public static int a(Exception exception, int errorSource) {
        int i11 = s0.f6669a;
        if (i11 >= 21 && b.a(exception)) {
            return b.b(exception);
        }
        if (i11 >= 23 && c.a(exception)) {
            return PlaybackException.ERROR_CODE_DRM_SYSTEM_ERROR;
        }
        if (i11 >= 18 && a.b(exception)) {
            return PlaybackException.ERROR_CODE_DRM_PROVISIONING_FAILED;
        }
        if (i11 >= 18 && a.a(exception)) {
            return PlaybackException.ERROR_CODE_DRM_DEVICE_REVOKED;
        }
        if (exception instanceof UnsupportedDrmException) {
            return PlaybackException.ERROR_CODE_DRM_SCHEME_UNSUPPORTED;
        }
        if (exception instanceof DefaultDrmSessionManager.MissingSchemeDataException) {
            return PlaybackException.ERROR_CODE_DRM_CONTENT_ERROR;
        }
        if (exception instanceof KeysExpiredException) {
            return PlaybackException.ERROR_CODE_DRM_LICENSE_EXPIRED;
        }
        if (errorSource == 1) {
            return PlaybackException.ERROR_CODE_DRM_SYSTEM_ERROR;
        }
        if (errorSource == 2) {
            return PlaybackException.ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED;
        }
        if (errorSource == 3) {
            return PlaybackException.ERROR_CODE_DRM_PROVISIONING_FAILED;
        }
        throw new IllegalArgumentException();
    }
}
