package com.tplink.hellotp.features.media;

import android.content.Context;
import android.media.MediaPlayer;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.VideoView;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class TPVideoView extends FrameLayout implements MediaPlayer.OnPreparedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private VideoView f18453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f18454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f18455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MediaPlayer.OnInfoListener f18456d;

    class a implements MediaPlayer.OnInfoListener {
        a() {
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i11, int i12) {
            if (i11 != 3 && i11 != 702) {
                return false;
            }
            TPVideoView.this.f18454b.setVisibility(8);
            return true;
        }
    }

    public TPVideoView(@NonNull Context context) {
        super(context);
        this.f18456d = new a();
    }

    public void b() {
        int i11;
        ImageView imageView = this.f18454b;
        if (imageView != null && (i11 = this.f18455c) > 0) {
            imageView.setImageResource(i11);
        }
        this.f18453a.setVisibility(0);
        this.f18453a.setOnPreparedListener(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        if (isInEditMode()) {
            return;
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f18453a = (VideoView) findViewById(i.video_view);
        this.f18454b = (ImageView) findViewById(i.iv_default_image);
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        mediaPlayer.setLooping(true);
        mediaPlayer.setOnInfoListener(this.f18456d);
        mediaPlayer.start();
    }

    public void setDefaultImageResId(int i11) {
        this.f18455c = i11;
    }

    public void setVideoPath(String str) {
        this.f18453a.setVideoPath(str);
        this.f18453a.setZOrderOnTop(true);
    }

    public TPVideoView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18456d = new a();
    }

    public TPVideoView(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i11) {
        super(context, attributeSet, i11);
        this.f18456d = new a();
    }
}
