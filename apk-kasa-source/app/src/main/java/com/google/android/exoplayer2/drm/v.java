package com.google.android.exoplayer2.drm;

import android.media.MediaDrmException;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.y;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DummyExoMediaDrm.java */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi(18)
public final class v implements y {
    @Override // com.google.android.exoplayer2.drm.y
    public Class<f0> a() {
        return f0.class;
    }

    @Override // com.google.android.exoplayer2.drm.y
    public Map<String, String> b(byte[] sessionId) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.y
    public y.d c() {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.y
    public byte[] d() throws MediaDrmException {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // com.google.android.exoplayer2.drm.y
    public void e(byte[] sessionId, byte[] keySetId) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.y
    @Nullable
    public byte[] g(byte[] scope, byte[] response) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.y
    public x h(byte[] sessionId) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.y
    public void i(byte[] response) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.y
    public y.a k(byte[] scope, @Nullable List<DrmInitData.SchemeData> schemeDatas, int keyType, @Nullable HashMap<String, String> optionalParameters) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.y
    public void release() {
    }

    @Override // com.google.android.exoplayer2.drm.y
    public void f(@Nullable y.b listener) {
    }

    @Override // com.google.android.exoplayer2.drm.y
    public void j(byte[] sessionId) {
    }
}
