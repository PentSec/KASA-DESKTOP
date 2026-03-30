package com.google.android.exoplayer2.video.spherical;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;
import androidx.annotation.BinderThread;
import androidx.databinding.library.baseAdapters.BR;

/* JADX INFO: compiled from: OrientationListener.java */
/* JADX INFO: loaded from: classes.dex */
final class b implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f6788a = new float[16];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f6789b = new float[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float[] f6790c = new float[16];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float[] f6791d = new float[3];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Display f6792e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a[] f6793f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f6794g;

    /* JADX INFO: compiled from: OrientationListener.java */
    public interface a {
        void a(float[] deviceOrientationMatrix, float deviceRoll);
    }

    public b(Display display, a... listeners) {
        this.f6792e = display;
        this.f6793f = listeners;
    }

    private float a(float[] matrix) {
        SensorManager.remapCoordinateSystem(matrix, 1, BR.macAddress, this.f6789b);
        SensorManager.getOrientation(this.f6789b, this.f6791d);
        return this.f6791d[2];
    }

    private void b(float[] deviceOrientationMatrix, float roll) {
        for (a aVar : this.f6793f) {
            aVar.a(deviceOrientationMatrix, roll);
        }
    }

    private void c(float[] matrix) {
        if (!this.f6794g) {
            com.google.android.exoplayer2.video.spherical.a.a(this.f6790c, matrix);
            this.f6794g = true;
        }
        float[] fArr = this.f6789b;
        System.arraycopy(matrix, 0, fArr, 0, fArr.length);
        Matrix.multiplyMM(matrix, 0, this.f6789b, 0, this.f6790c, 0);
    }

    private void d(float[] matrix, int rotation) {
        if (rotation != 0) {
            int i11 = BR.location;
            int i12 = 1;
            if (rotation == 1) {
                i12 = 129;
                i11 = 2;
            } else if (rotation == 2) {
                i12 = 130;
            } else {
                if (rotation != 3) {
                    throw new IllegalStateException();
                }
                i11 = 130;
            }
            float[] fArr = this.f6789b;
            System.arraycopy(matrix, 0, fArr, 0, fArr.length);
            SensorManager.remapCoordinateSystem(this.f6789b, i11, i12, matrix);
        }
    }

    private static void e(float[] matrix) {
        Matrix.rotateM(matrix, 0, 90.0f, 1.0f, 0.0f, 0.0f);
    }

    @Override // android.hardware.SensorEventListener
    @BinderThread
    public void onSensorChanged(SensorEvent event) {
        SensorManager.getRotationMatrixFromVector(this.f6788a, event.values);
        d(this.f6788a, this.f6792e.getRotation());
        float fA = a(this.f6788a);
        e(this.f6788a);
        c(this.f6788a);
        b(this.f6788a, fA);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }
}
