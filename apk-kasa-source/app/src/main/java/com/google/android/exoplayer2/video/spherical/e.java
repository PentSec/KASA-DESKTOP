package com.google.android.exoplayer2.video.spherical;

import android.opengl.GLES20;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.m;
import com.google.android.exoplayer2.video.spherical.c;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* JADX INFO: compiled from: ProjectionRenderer.java */
/* JADX INFO: loaded from: classes.dex */
final class e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String[] f6804j = {"uniform mat4 uMvpMatrix;", "uniform mat3 uTexMatrix;", "attribute vec4 aPosition;", "attribute vec2 aTexCoords;", "varying vec2 vTexCoords;", "void main() {", "  gl_Position = uMvpMatrix * aPosition;", "  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;", "}"};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String[] f6805k = {"#extension GL_OES_EGL_image_external : require", "precision mediump float;", "uniform samplerExternalOES uTexture;", "varying vec2 vTexCoords;", "void main() {", "  gl_FragColor = texture2D(uTexture, vTexCoords);", "}"};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float[] f6806l = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float[] f6807m = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final float[] f6808n = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final float[] f6809o = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final float[] f6810p = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.5f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private a f6812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private a f6813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6814d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6815e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6816f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f6817g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6818h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f6819i;

    /* JADX INFO: compiled from: ProjectionRenderer.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f6820a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final FloatBuffer f6821b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final FloatBuffer f6822c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f6823d;

        public a(c.b subMesh) {
            this.f6820a = subMesh.a();
            this.f6821b = m.f(subMesh.f6802c);
            this.f6822c = m.f(subMesh.f6803d);
            int i11 = subMesh.f6801b;
            if (i11 == 1) {
                this.f6823d = 5;
            } else if (i11 != 2) {
                this.f6823d = 4;
            } else {
                this.f6823d = 6;
            }
        }
    }

    e() {
    }

    public static boolean c(c projection) {
        c.a aVar = projection.f6795a;
        c.a aVar2 = projection.f6796b;
        return aVar.b() == 1 && aVar.a(0).f6800a == 0 && aVar2.b() == 1 && aVar2.a(0).f6800a == 0;
    }

    void a(int textureId, float[] mvpMatrix, boolean rightEye) {
        a aVar = rightEye ? this.f6813c : this.f6812b;
        if (aVar == null) {
            return;
        }
        GLES20.glUseProgram(this.f6814d);
        m.b();
        GLES20.glEnableVertexAttribArray(this.f6817g);
        GLES20.glEnableVertexAttribArray(this.f6818h);
        m.b();
        int i11 = this.f6811a;
        GLES20.glUniformMatrix3fv(this.f6816f, 1, false, i11 == 1 ? rightEye ? f6808n : f6807m : i11 == 2 ? rightEye ? f6810p : f6809o : f6806l, 0);
        GLES20.glUniformMatrix4fv(this.f6815e, 1, false, mvpMatrix, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, textureId);
        GLES20.glUniform1i(this.f6819i, 0);
        m.b();
        GLES20.glVertexAttribPointer(this.f6817g, 3, 5126, false, 12, (Buffer) aVar.f6821b);
        m.b();
        GLES20.glVertexAttribPointer(this.f6818h, 2, 5126, false, 8, (Buffer) aVar.f6822c);
        m.b();
        GLES20.glDrawArrays(aVar.f6823d, 0, aVar.f6820a);
        m.b();
        GLES20.glDisableVertexAttribArray(this.f6817g);
        GLES20.glDisableVertexAttribArray(this.f6818h);
    }

    void b() {
        int iD = m.d(f6804j, f6805k);
        this.f6814d = iD;
        this.f6815e = GLES20.glGetUniformLocation(iD, "uMvpMatrix");
        this.f6816f = GLES20.glGetUniformLocation(this.f6814d, "uTexMatrix");
        this.f6817g = GLES20.glGetAttribLocation(this.f6814d, "aPosition");
        this.f6818h = GLES20.glGetAttribLocation(this.f6814d, "aTexCoords");
        this.f6819i = GLES20.glGetUniformLocation(this.f6814d, "uTexture");
    }

    public void d(c projection) {
        if (c(projection)) {
            this.f6811a = projection.f6797c;
            a aVar = new a(projection.f6795a.a(0));
            this.f6812b = aVar;
            if (!projection.f6798d) {
                aVar = new a(projection.f6796b.a(0));
            }
            this.f6813c = aVar;
        }
    }
}
