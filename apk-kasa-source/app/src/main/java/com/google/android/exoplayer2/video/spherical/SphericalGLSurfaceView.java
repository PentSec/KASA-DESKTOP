package com.google.android.exoplayer2.video.spherical;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.WindowManager;
import androidx.annotation.AnyThread;
import androidx.annotation.BinderThread;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.video.spherical.b;
import com.google.android.exoplayer2.video.spherical.h;
import com.tplinkra.iot.devices.sensor.AbstractSensor;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import u3.i;

/* JADX INFO: loaded from: classes.dex */
public final class SphericalGLSurfaceView extends GLSurfaceView {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f6760r = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CopyOnWriteArrayList<b> f6761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SensorManager f6762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final Sensor f6763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.exoplayer2.video.spherical.b f6764d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f6765e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final h f6766f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final g f6767g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private SurfaceTexture f6768i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private Surface f6769k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f6770o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f6771p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f6772q;

    @VisibleForTesting
    final class a implements GLSurfaceView.Renderer, h.a, b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g f6773a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float[] f6776d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float[] f6777e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float[] f6778f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f6779g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private float f6780i;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float[] f6774b = new float[16];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float[] f6775c = new float[16];

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final float[] f6781k = new float[16];

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final float[] f6782o = new float[16];

        public a(g scene) {
            float[] fArr = new float[16];
            this.f6776d = fArr;
            float[] fArr2 = new float[16];
            this.f6777e = fArr2;
            float[] fArr3 = new float[16];
            this.f6778f = fArr3;
            this.f6773a = scene;
            Matrix.setIdentityM(fArr, 0);
            Matrix.setIdentityM(fArr2, 0);
            Matrix.setIdentityM(fArr3, 0);
            this.f6780i = 3.1415927f;
        }

        private float c(float aspect) {
            if (aspect > 1.0f) {
                return (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / ((double) aspect))) * 2.0d);
            }
            return 90.0f;
        }

        @AnyThread
        private void d() {
            Matrix.setRotateM(this.f6777e, 0, -this.f6779g, (float) Math.cos(this.f6780i), (float) Math.sin(this.f6780i), 0.0f);
        }

        @Override // com.google.android.exoplayer2.video.spherical.b.a
        @BinderThread
        public synchronized void a(float[] matrix, float deviceRoll) {
            float[] fArr = this.f6776d;
            System.arraycopy(matrix, 0, fArr, 0, fArr.length);
            this.f6780i = -deviceRoll;
            d();
        }

        @Override // com.google.android.exoplayer2.video.spherical.h.a
        @UiThread
        public synchronized void b(PointF scrollOffsetDegrees) {
            this.f6779g = scrollOffsetDegrees.y;
            d();
            Matrix.setRotateM(this.f6778f, 0, -scrollOffsetDegrees.x, 0.0f, 1.0f, 0.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl2) {
            synchronized (this) {
                Matrix.multiplyMM(this.f6782o, 0, this.f6776d, 0, this.f6778f, 0);
                Matrix.multiplyMM(this.f6781k, 0, this.f6777e, 0, this.f6782o, 0);
            }
            Matrix.multiplyMM(this.f6775c, 0, this.f6774b, 0, this.f6781k, 0);
            this.f6773a.c(this.f6775c, false);
        }

        @Override // com.google.android.exoplayer2.video.spherical.h.a
        @UiThread
        public boolean onSingleTapUp(MotionEvent event) {
            return SphericalGLSurfaceView.this.performClick();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl2, int width, int height) {
            GLES20.glViewport(0, 0, width, height);
            float f11 = width / height;
            Matrix.perspectiveM(this.f6774b, 0, c(f11), f11, 0.1f, 100.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public synchronized void onSurfaceCreated(GL10 gl2, EGLConfig config) {
            SphericalGLSurfaceView.this.g(this.f6773a.f());
        }
    }

    public interface b {
        void H(Surface surface);

        void I(Surface surface);
    }

    public SphericalGLSurfaceView(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        Surface surface = this.f6769k;
        if (surface != null) {
            Iterator<b> it = this.f6761a.iterator();
            while (it.hasNext()) {
                it.next().H(surface);
            }
        }
        h(this.f6768i, surface);
        this.f6768i = null;
        this.f6769k = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2 = this.f6768i;
        Surface surface = this.f6769k;
        Surface surface2 = new Surface(surfaceTexture);
        this.f6768i = surfaceTexture;
        this.f6769k = surface2;
        Iterator<b> it = this.f6761a.iterator();
        while (it.hasNext()) {
            it.next().I(surface2);
        }
        h(surfaceTexture2, surface);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(final SurfaceTexture newSurfaceTexture) {
        this.f6765e.post(new Runnable() { // from class: v3.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f91140a.f(newSurfaceTexture);
            }
        });
    }

    private static void h(@Nullable SurfaceTexture oldSurfaceTexture, @Nullable Surface oldSurface) {
        if (oldSurfaceTexture != null) {
            oldSurfaceTexture.release();
        }
        if (oldSurface != null) {
            oldSurface.release();
        }
    }

    private void j() {
        boolean z11 = this.f6770o && this.f6771p;
        Sensor sensor = this.f6763c;
        if (sensor == null || z11 == this.f6772q) {
            return;
        }
        if (z11) {
            this.f6762b.registerListener(this.f6764d, sensor, 0);
        } else {
            this.f6762b.unregisterListener(this.f6764d);
        }
        this.f6772q = z11;
    }

    public void d(b listener) {
        this.f6761a.add(listener);
    }

    public v3.a getCameraMotionListener() {
        return this.f6767g;
    }

    public i getVideoFrameMetadataListener() {
        return this.f6767g;
    }

    @Nullable
    public Surface getVideoSurface() {
        return this.f6769k;
    }

    public void i(b listener) {
        this.f6761a.remove(listener);
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f6765e.post(new Runnable() { // from class: v3.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f91142a.e();
            }
        });
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        this.f6771p = false;
        j();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        this.f6771p = true;
        j();
    }

    public void setDefaultStereoMode(int stereoMode) {
        this.f6767g.h(stereoMode);
    }

    public void setUseSensorRotation(boolean useSensorRotation) {
        this.f6770o = useSensorRotation;
        j();
    }

    public SphericalGLSurfaceView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6761a = new CopyOnWriteArrayList<>();
        this.f6765e = new Handler(Looper.getMainLooper());
        SensorManager sensorManager = (SensorManager) com.google.android.exoplayer2.util.a.e(context.getSystemService(AbstractSensor.MODULE));
        this.f6762b = sensorManager;
        Sensor defaultSensor = s0.f6669a >= 18 ? sensorManager.getDefaultSensor(15) : null;
        this.f6763c = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        g gVar = new g();
        this.f6767g = gVar;
        a aVar = new a(gVar);
        h hVar = new h(context, aVar, 25.0f);
        this.f6766f = hVar;
        this.f6764d = new com.google.android.exoplayer2.video.spherical.b(((WindowManager) com.google.android.exoplayer2.util.a.e((WindowManager) context.getSystemService("window"))).getDefaultDisplay(), hVar, aVar);
        this.f6770o = true;
        setEGLContextClientVersion(2);
        setRenderer(aVar);
        setOnTouchListener(hVar);
    }
}
