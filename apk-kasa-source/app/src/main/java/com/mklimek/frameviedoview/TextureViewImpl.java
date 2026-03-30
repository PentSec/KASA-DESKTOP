package com.mklimek.frameviedoview;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import q6.b;

/* JADX INFO: loaded from: classes3.dex */
@TargetApi(14)
public class TextureViewImpl extends TextureView implements a, MediaPlayer.OnPreparedListener, TextureView.SurfaceTextureListener, MediaPlayer.OnBufferingUpdateListener {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Logger f10256g = LoggerFactory.getLogger(TextureViewImpl.class.getSimpleName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f10257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Uri f10258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Surface f10259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MediaPlayer f10260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f10261e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f10262f;

    public TextureViewImpl(Context context) {
        super(context);
        setSurfaceTextureListener(this);
    }

    private void b() {
        try {
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.f10260d = mediaPlayer;
            mediaPlayer.setDataSource(getContext(), this.f10258b);
            this.f10260d.setSurface(this.f10259c);
            this.f10260d.setOnPreparedListener(this);
            this.f10260d.setOnInfoListener(new b(this.f10257a));
            this.f10260d.setOnBufferingUpdateListener(this);
            this.f10260d.prepare();
        } catch (Exception unused) {
            d();
        }
    }

    private void c() {
        MediaPlayer mediaPlayer = this.f10260d;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.f10260d.release();
        }
        this.f10260d = null;
        this.f10261e = false;
        this.f10262f = false;
    }

    private void d() {
        View view = this.f10257a;
        if (view != null) {
            view.setVisibility(0);
        }
        c();
    }

    @Override // com.mklimek.frameviedoview.a
    public void a(View view, Uri uri) {
        this.f10257a = view;
        this.f10258b = uri;
        if (this.f10261e) {
            c();
        }
        if (this.f10259c != null) {
            b();
        }
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(MediaPlayer mediaPlayer, int i11) {
        f10256g.trace("onBufferingUpdate percent {}", Integer.valueOf(i11));
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        f10256g.trace("onPrepared isPlaying={}", Boolean.valueOf(mediaPlayer.isPlaying()));
        mediaPlayer.setLooping(true);
        if (this.f10262f) {
            mediaPlayer.start();
            this.f10262f = false;
        }
        this.f10261e = true;
    }

    @Override // com.mklimek.frameviedoview.a
    public void onResume() {
        if (this.f10261e) {
            f10256g.trace("start video");
            this.f10260d.start();
        } else {
            this.f10262f = true;
        }
        if (isAvailable()) {
            onSurfaceTextureAvailable(getSurfaceTexture(), 0, 0);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i11, int i12) {
        f10256g.trace("onSurfaceTextureAvailable");
        this.f10259c = new Surface(surfaceTexture);
        if (this.f10261e || this.f10258b == null) {
            return;
        }
        b();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        f10256g.trace("onSurfaceTextureDestroyed");
        d();
        return false;
    }

    public TextureViewImpl(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setSurfaceTextureListener(this);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // com.mklimek.frameviedoview.a
    public void setFrameVideoViewListener(q6.a aVar) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i11, int i12) {
    }
}
