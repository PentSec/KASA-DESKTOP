package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.drm.y;
import java.util.UUID;

/* JADX INFO: compiled from: MediaDrmCallback.java */
/* JADX INFO: loaded from: classes.dex */
public interface e0 {
    byte[] a(UUID uuid, y.a request) throws MediaDrmCallbackException;

    byte[] b(UUID uuid, y.d request) throws MediaDrmCallbackException;
}
