package com.google.android.exoplayer2.video.spherical;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.Matrix;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.m;
import com.google.android.exoplayer2.util.n0;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import u3.i;

/* JADX INFO: compiled from: SceneRenderer.java */
/* JADX INFO: loaded from: classes.dex */
final class g implements i, v3.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f6833k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private SurfaceTexture f6834o;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private byte[] f6837r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f6825a = new AtomicBoolean();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f6826b = new AtomicBoolean(true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f6827c = new e();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f6828d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final n0<Long> f6829e = new n0<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final n0<c> f6830f = new n0<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float[] f6831g = new float[16];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float[] f6832i = new float[16];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private volatile int f6835p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f6836q = -1;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(SurfaceTexture surfaceTexture) {
        this.f6825a.set(true);
    }

    private void i(@Nullable byte[] projectionData, int stereoMode, long timeNs) {
        byte[] bArr = this.f6837r;
        int i11 = this.f6836q;
        this.f6837r = projectionData;
        if (stereoMode == -1) {
            stereoMode = this.f6835p;
        }
        this.f6836q = stereoMode;
        if (i11 == stereoMode && Arrays.equals(bArr, this.f6837r)) {
            return;
        }
        byte[] bArr2 = this.f6837r;
        c cVarA = bArr2 != null ? d.a(bArr2, this.f6836q) : null;
        if (cVarA == null || !e.c(cVarA)) {
            cVarA = c.b(this.f6836q);
        }
        this.f6830f.a(timeNs, cVarA);
    }

    @Override // u3.i
    public void a(long presentationTimeUs, long releaseTimeNs, Format format, @Nullable MediaFormat mediaFormat) {
        this.f6829e.a(releaseTimeNs, Long.valueOf(presentationTimeUs));
        i(format.H, format.I, releaseTimeNs);
    }

    public void c(float[] viewProjectionMatrix, boolean rightEye) {
        GLES20.glClear(16384);
        m.b();
        if (this.f6825a.compareAndSet(true, false)) {
            ((SurfaceTexture) com.google.android.exoplayer2.util.a.e(this.f6834o)).updateTexImage();
            m.b();
            if (this.f6826b.compareAndSet(true, false)) {
                Matrix.setIdentityM(this.f6831g, 0);
            }
            long timestamp = this.f6834o.getTimestamp();
            Long lG = this.f6829e.g(timestamp);
            if (lG != null) {
                this.f6828d.c(this.f6831g, lG.longValue());
            }
            c cVarJ = this.f6830f.j(timestamp);
            if (cVarJ != null) {
                this.f6827c.d(cVarJ);
            }
        }
        Matrix.multiplyMM(this.f6832i, 0, viewProjectionMatrix, 0, this.f6831g, 0);
        this.f6827c.a(this.f6833k, this.f6832i, rightEye);
    }

    @Override // v3.a
    public void d(long timeUs, float[] rotation) {
        this.f6828d.e(timeUs, rotation);
    }

    @Override // v3.a
    public void e() {
        this.f6829e.c();
        this.f6828d.d();
        this.f6826b.set(true);
    }

    public SurfaceTexture f() {
        GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
        m.b();
        this.f6827c.b();
        m.b();
        this.f6833k = m.g();
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f6833k);
        this.f6834o = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: com.google.android.exoplayer2.video.spherical.f
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                this.f6824a.g(surfaceTexture2);
            }
        });
        return this.f6834o;
    }

    public void h(int stereoMode) {
        this.f6835p = stereoMode;
    }
}
