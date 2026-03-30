package com.tplink.iot.view.ipcamera.widget;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;
import java.util.ArrayList;
import wb0.a;

/* JADX INFO: loaded from: classes5.dex */
public class ModeLoadingView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList<ImageView> f54910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f54911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f54912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final float f54913d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final float f54914e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final float f54915f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final float f54916g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final float f54917i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    AnimatorSet f54918k;

    public ModeLoadingView(Context context) {
        super(context);
        this.f54911b = 5;
        this.f54912c = 1200;
        this.f54913d = 0.2f;
        this.f54914e = 0.4f;
        this.f54915f = 0.6f;
        this.f54916g = 0.8f;
        this.f54917i = 1.0f;
        this.f54918k = new AnimatorSet();
        a(context);
    }

    private void a(Context context) {
        this.f54910a = new ArrayList<>();
        setOrientation(0);
        for (int i11 = 0; i11 < 5; i11++) {
            ImageView imageView = new ImageView(context);
            imageView.setImageResource(2131235029);
            this.f54910a.add(imageView);
            addView(imageView);
            if (i11 != 0) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) imageView.getLayoutParams();
                layoutParams.setMargins(a.a(context, 8.0f), 0, 0, 0);
                imageView.setLayoutParams(layoutParams);
            }
        }
        b();
    }

    public void b() {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f54910a.get(0), AppEnvironment.ALPHA, 0.2f, 0.4f, 0.6f, 0.8f, 1.0f).setDuration(1200L);
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.f54910a.get(1), AppEnvironment.ALPHA, 1.0f, 0.2f, 0.4f, 0.6f, 0.8f).setDuration(1200L);
        ObjectAnimator duration3 = ObjectAnimator.ofFloat(this.f54910a.get(2), AppEnvironment.ALPHA, 0.8f, 1.0f, 0.2f, 0.4f, 0.6f).setDuration(1200L);
        ObjectAnimator duration4 = ObjectAnimator.ofFloat(this.f54910a.get(3), AppEnvironment.ALPHA, 0.6f, 0.8f, 1.0f, 0.2f, 0.4f).setDuration(1200L);
        ObjectAnimator duration5 = ObjectAnimator.ofFloat(this.f54910a.get(4), AppEnvironment.ALPHA, 0.4f, 0.6f, 0.8f, 1.0f, 0.2f).setDuration(1200L);
        duration.setRepeatCount(-1);
        duration.setRepeatMode(1);
        duration2.setRepeatCount(-1);
        duration2.setRepeatMode(1);
        duration3.setRepeatCount(-1);
        duration3.setRepeatMode(1);
        duration4.setRepeatCount(-1);
        duration4.setRepeatMode(1);
        duration5.setRepeatCount(-1);
        duration5.setRepeatMode(1);
        this.f54918k.playTogether(duration, duration2, duration3, duration4, duration5);
        this.f54918k.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f54918k.cancel();
    }

    public ModeLoadingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f54911b = 5;
        this.f54912c = 1200;
        this.f54913d = 0.2f;
        this.f54914e = 0.4f;
        this.f54915f = 0.6f;
        this.f54916g = 0.8f;
        this.f54917i = 1.0f;
        this.f54918k = new AnimatorSet();
        a(context);
    }

    public ModeLoadingView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f54911b = 5;
        this.f54912c = 1200;
        this.f54913d = 0.2f;
        this.f54914e = 0.4f;
        this.f54915f = 0.6f;
        this.f54916g = 0.8f;
        this.f54917i = 1.0f;
        this.f54918k = new AnimatorSet();
    }
}
