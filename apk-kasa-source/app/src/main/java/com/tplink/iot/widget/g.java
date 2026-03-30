package com.tplink.iot.widget;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.m;

/* JADX INFO: compiled from: PullToRefreshHeader.java */
/* JADX INFO: loaded from: classes6.dex */
public class g extends mz.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LinearLayout f63324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f63325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LottieAnimationView f63326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Animation f63327d;

    @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.e
    public void a(View view) {
        if (m.i()) {
            if (this.f63325b.getVisibility() == 8) {
                this.f63324a.setVisibility(0);
            }
        } else if (this.f63326c.getVisibility() == 8) {
            this.f63324a.setVisibility(0);
        }
    }

    @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.e
    public View d(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_pull_to_refresh_header, viewGroup, true);
        this.f63324a = (LinearLayout) viewInflate.findViewById(R.id.ll_pull_down_view);
        this.f63325b = (ImageView) viewInflate.findViewById(R.id.iv_home_loading);
        this.f63327d = AnimationUtils.loadAnimation(viewGroup.getContext(), R.anim.anim_common_roate);
        this.f63326c = (LottieAnimationView) viewInflate.findViewById(R.id.la_loading);
        return viewInflate;
    }

    @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.e
    public void e() {
        this.f63324a.setVisibility(8);
        if (!m.i()) {
            this.f63326c.setVisibility(0);
        } else {
            this.f63325b.setVisibility(0);
            this.f63325b.startAnimation(this.f63327d);
        }
    }

    @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.e
    public void h() {
        if (!m.i()) {
            LottieAnimationView lottieAnimationView = this.f63326c;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(8);
                return;
            }
            return;
        }
        ImageView imageView = this.f63325b;
        if (imageView != null) {
            imageView.clearAnimation();
            this.f63325b.setVisibility(8);
        }
    }

    @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.e
    public void g(View view, int i11) {
    }

    @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.e
    public void l(View view, boolean z11) {
    }
}
