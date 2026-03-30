package com.tplink.hellotp.features.setup.installguide.installguideitems;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.VideoView;

/* JADX INFO: loaded from: classes3.dex */
public class InstallGuideAnimationView extends AbstractInstallItemView<com.tplink.hellotp.features.setup.installguide.installguideitems.b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    VideoView f20702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    TextView f20703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    TextView f20704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ImageView f20705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Button f20706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    View f20707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MediaPlayer.OnInfoListener f20708g;

    class a implements MediaPlayer.OnPreparedListener {
        a() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            mediaPlayer.setLooping(true);
            mediaPlayer.setOnInfoListener(InstallGuideAnimationView.this.f20708g);
            InstallGuideAnimationView.this.f20702a.start();
        }
    }

    class b implements MediaPlayer.OnInfoListener {
        b() {
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i11, int i12) {
            if (i11 != 3 && i11 != 702) {
                return false;
            }
            InstallGuideAnimationView.this.f20707f.setVisibility(0);
            InstallGuideAnimationView.this.f20705d.setVisibility(4);
            return true;
        }
    }

    public InstallGuideAnimationView(Context context) {
        super(context);
        this.f20708g = new b();
    }

    private void setupVideoView(com.tplink.hellotp.features.setup.installguide.installguideitems.b bVar) {
        if (TextUtils.isEmpty(bVar.g())) {
            return;
        }
        this.f20702a.setVideoURI(Uri.parse(bVar.g()));
        this.f20707f.setVisibility(4);
        this.f20702a.setOnPreparedListener(new a());
    }

    @Override // com.tplink.hellotp.features.setup.installguide.installguideitems.AbstractInstallItemView
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void a(com.tplink.hellotp.features.setup.installguide.installguideitems.b bVar) {
        if (bVar != null) {
            this.f20703b.setText(bVar.a());
            this.f20704c.setText(bVar.f());
            Drawable drawable = getContext().getResources().getDrawable(bVar.b());
            this.f20705d.setImageDrawable(drawable);
            if (drawable instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) drawable;
                animationDrawable.setOneShot(false);
                animationDrawable.start();
            }
            if (bVar.e() != 0) {
                this.f20706e.setText(bVar.e());
            }
            setupVideoView(bVar);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f20702a = (VideoView) findViewById(u7.i.animation_view);
        this.f20703b = (TextView) findViewById(u7.i.guide_title);
        this.f20704c = (TextView) findViewById(u7.i.guide_text);
        this.f20705d = (ImageView) findViewById(u7.i.guide_image);
        this.f20706e = (Button) findViewById(u7.i.install_guide_next_button);
        this.f20707f = findViewById(u7.i.video_view_container);
    }

    public InstallGuideAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20708g = new b();
    }

    public InstallGuideAnimationView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f20708g = new b();
    }
}
