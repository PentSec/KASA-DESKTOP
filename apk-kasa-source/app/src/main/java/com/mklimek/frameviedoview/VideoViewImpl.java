package com.mklimek.frameviedoview;

import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.widget.VideoView;
import q6.b;

/* JADX INFO: loaded from: classes3.dex */
public class VideoViewImpl extends VideoView implements a, MediaPlayer.OnPreparedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f10263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Uri f10264b;

    public VideoViewImpl(Context context) {
        super(context);
    }

    @Override // com.mklimek.frameviedoview.a
    public void a(View view, Uri uri) {
        this.f10263a = view;
        this.f10264b = uri;
        setOnPreparedListener(this);
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        mediaPlayer.setLooping(true);
        mediaPlayer.setOnInfoListener(new b(this.f10263a));
    }

    @Override // com.mklimek.frameviedoview.a
    public void onResume() {
        setVideoURI(this.f10264b);
        start();
    }

    public VideoViewImpl(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public VideoViewImpl(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        setOnPreparedListener(this);
    }

    @Override // com.mklimek.frameviedoview.a
    public void setFrameVideoViewListener(q6.a aVar) {
    }
}
