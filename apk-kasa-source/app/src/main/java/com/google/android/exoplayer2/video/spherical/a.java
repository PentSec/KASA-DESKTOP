package com.google.android.exoplayer2.video.spherical;

import android.opengl.Matrix;
import com.google.android.exoplayer2.util.n0;

/* JADX INFO: compiled from: FrameRotationQueue.java */
/* JADX INFO: loaded from: classes.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f6784a = new float[16];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f6785b = new float[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n0<float[]> f6786c = new n0<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f6787d;

    public static void a(float[] recenterMatrix, float[] rotationMatrix) {
        Matrix.setIdentityM(recenterMatrix, 0);
        float f11 = rotationMatrix[10];
        float f12 = rotationMatrix[8];
        float fSqrt = (float) Math.sqrt((f11 * f11) + (f12 * f12));
        float f13 = rotationMatrix[10];
        recenterMatrix[0] = f13 / fSqrt;
        float f14 = rotationMatrix[8];
        recenterMatrix[2] = f14 / fSqrt;
        recenterMatrix[8] = (-f14) / fSqrt;
        recenterMatrix[10] = f13 / fSqrt;
    }

    private static void b(float[] matrix, float[] angleAxis) {
        float f11 = angleAxis[0];
        float f12 = -angleAxis[1];
        float f13 = -angleAxis[2];
        float length = Matrix.length(f11, f12, f13);
        if (length != 0.0f) {
            Matrix.setRotateM(matrix, 0, (float) Math.toDegrees(length), f11 / length, f12 / length, f13 / length);
        } else {
            Matrix.setIdentityM(matrix, 0);
        }
    }

    public boolean c(float[] matrix, long timestampUs) {
        float[] fArrJ = this.f6786c.j(timestampUs);
        if (fArrJ == null) {
            return false;
        }
        b(this.f6785b, fArrJ);
        if (!this.f6787d) {
            a(this.f6784a, this.f6785b);
            this.f6787d = true;
        }
        Matrix.multiplyMM(matrix, 0, this.f6784a, 0, this.f6785b, 0);
        return true;
    }

    public void d() {
        this.f6786c.c();
        this.f6787d = false;
    }

    public void e(long timestampUs, float[] angleAxis) {
        this.f6786c.a(timestampUs, angleAxis);
    }
}
