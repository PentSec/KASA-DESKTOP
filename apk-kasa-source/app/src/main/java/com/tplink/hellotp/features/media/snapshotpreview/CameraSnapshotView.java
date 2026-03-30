package com.tplink.hellotp.features.media.snapshotpreview;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.tplink.hellotp.ui.blur.CameraSnapshotBlurImageView;
import li.a;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class CameraSnapshotView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CameraSnapshotBlurImageView f18577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CircularProgressView f18578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageView f18579c;

    public CameraSnapshotView(Context context) {
        super(context);
    }

    private void a(String str) {
        CameraSnapshotBlurImageView cameraSnapshotBlurImageView;
        if (TextUtils.isEmpty(str) || (cameraSnapshotBlurImageView = this.f18577a) == null) {
            e();
            return;
        }
        cameraSnapshotBlurImageView.a(str);
        this.f18578b.setVisibility(0);
        requestLayout();
    }

    private void e() {
        g(true);
        CameraSnapshotBlurImageView cameraSnapshotBlurImageView = this.f18577a;
        if (cameraSnapshotBlurImageView != null) {
            cameraSnapshotBlurImageView.d();
        }
    }

    public void b(String str, long j11) {
        CameraSnapshotBlurImageView cameraSnapshotBlurImageView;
        if (str == null || (cameraSnapshotBlurImageView = this.f18577a) == null) {
            e();
            return;
        }
        cameraSnapshotBlurImageView.b(str, j11);
        this.f18578b.setVisibility(8);
        requestLayout();
    }

    public void c(String str, boolean z11) {
        d(str, z11, false);
    }

    public void d(String str, boolean z11, boolean z12) {
        if (getContext() instanceof Activity) {
            a aVarJ = i.u().p().a().j(str);
            if (z11) {
                if (aVarJ == null || aVarJ.d() <= 0 || aVarJ.c() == null || (System.currentTimeMillis() - aVarJ.d()) / 1000 > 10) {
                    a(str);
                } else {
                    b(aVarJ.c(), aVarJ.d());
                }
            } else if (aVarJ == null || aVarJ.c() == null) {
                e();
            } else {
                b(aVarJ.c(), aVarJ.d());
            }
            f(z12);
        }
    }

    public void f(boolean z11) {
        if (this.f18579c == null || getResources().getConfiguration().orientation != 2) {
            return;
        }
        this.f18579c.setVisibility(z11 ? 0 : 8);
    }

    public void g(boolean z11) {
        CircularProgressView circularProgressView = this.f18578b;
        if (circularProgressView != null) {
            circularProgressView.setVisibility(z11 ? 0 : 8);
        }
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
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        this.f18577a = (CameraSnapshotBlurImageView) findViewById(u7.i.blur_overlay_view);
        this.f18578b = (CircularProgressView) findViewById(u7.i.progress_indicator);
        this.f18579c = (ImageView) findViewById(u7.i.iv_close_full_screen);
    }

    public CameraSnapshotView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CameraSnapshotView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
