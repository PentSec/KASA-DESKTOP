package com.tplink.libtpvideorender.view;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import com.tplink.libtpappcommonmedia.bean.renderer.YUVBuffer;
import pc0.a;
import v70.d;

/* JADX INFO: loaded from: classes6.dex */
public class GLSurfaceViewGPU extends GLSurfaceView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f71386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected a f71387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected String f71388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f71389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f71390e;

    public GLSurfaceViewGPU(Context context) {
        super(context);
        this.f71386a = GLSurfaceViewGPU.class.getSimpleName();
    }

    public void a() {
        SurfaceHolder holder = getHolder();
        holder.addCallback(this);
        holder.setFormat(-3);
    }

    public void setDeviceIdMD5(String deviceIdMD5) {
        this.f71388c = deviceIdMD5;
    }

    public void setGlRenderer(a glRenderer) {
        if (this.f71387b == null) {
            this.f71387b = glRenderer;
            setEGLContextClientVersion(2);
            getHolder().removeCallback(this);
            setRenderer(glRenderer);
            setPreserveEGLContextOnPause(true);
            setRenderMode(0);
            d.c(this.f71386a, "GLSurfaceViewGPU 调用 setRenderer()");
        }
    }

    public void setOutputBuffer(YUVBuffer outputBuffer) {
        this.f71387b.l(outputBuffer);
        requestRender();
    }

    public void setVideoSize(int width, int height) {
        this.f71389d = width;
        this.f71390e = height;
    }

    public GLSurfaceViewGPU(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f71386a = GLSurfaceViewGPU.class.getSimpleName();
    }
}
