package com.tplink.hellotp.features.device.detail.camera.videorecording;

import android.content.Context;
import android.util.AttributeSet;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;
import r6.g;

/* JADX INFO: loaded from: classes3.dex */
public class VideoRecordingPulsingView extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g f13345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Interpolator f13346b;

    public VideoRecordingPulsingView(Context context) {
        super(context);
    }

    public void a() {
        setVisibility(0);
        if (this.f13345a == null) {
            g gVarT = g.T(this, AppEnvironment.ALPHA, 1.0f, 0.5f, 0.1f, 0.5f, 1.0f);
            this.f13345a = gVarT;
            gVarT.H(2000L);
            this.f13345a.K(this.f13346b);
            this.f13345a.L(-1);
        }
        if (this.f13345a.E()) {
            return;
        }
        this.f13345a.O();
    }

    public void b() {
        setVisibility(4);
        g gVar = this.f13345a;
        if (gVar != null) {
            gVar.cancel();
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        this.f13346b = new DecelerateInterpolator();
    }

    public VideoRecordingPulsingView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public VideoRecordingPulsingView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
