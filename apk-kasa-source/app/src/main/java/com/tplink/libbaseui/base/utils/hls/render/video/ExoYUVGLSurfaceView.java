package com.tplink.libbaseui.base.utils.hls.render.video;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import com.google.android.exoplayer2.video.VideoDecoderOutputBuffer;
import k00.f;
import u3.h;

/* JADX INFO: loaded from: classes6.dex */
public class ExoYUVGLSurfaceView extends GLSurfaceView implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f64259a;

    public ExoYUVGLSurfaceView(Context context) {
        this(context, null);
    }

    public f getExoOutputBufferRenderer() {
        return this.f64259a;
    }

    @Override // u3.h
    public void setOutputBuffer(VideoDecoderOutputBuffer videoDecoderOutputBuffer) {
        this.f64259a.a(videoDecoderOutputBuffer);
    }

    public ExoYUVGLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        f fVar = new f(this);
        this.f64259a = fVar;
        setPreserveEGLContextOnPause(true);
        setEGLContextClientVersion(2);
        setRenderer(fVar);
        setRenderMode(0);
    }
}
