package com.tplink.pulltorefresh.internal;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import u7.h;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes6.dex */
public class LoadingLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImageView f71613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ImageView f71614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TextView f71615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f71616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f71617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f71618f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Animation f71619g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Animation f71620i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Animation f71621k;

    public LoadingLayout(Context context, int i11, String str, String str2, String str3) {
        super(context);
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(j.pull_to_refresh_header, this);
        this.f71615c = (TextView) viewGroup.findViewById(i.pull_to_refresh_text);
        ImageView imageView = (ImageView) viewGroup.findViewById(i.pull_to_refresh_image);
        this.f71613a = imageView;
        this.f71614b = (ImageView) viewGroup.findViewById(i.pull_to_refresh_progress_image);
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, -180.0f, 1, 0.5f, 1, 0.5f);
        this.f71619g = rotateAnimation;
        rotateAnimation.setInterpolator(linearInterpolator);
        rotateAnimation.setDuration(150L);
        rotateAnimation.setFillAfter(true);
        RotateAnimation rotateAnimation2 = new RotateAnimation(-180.0f, 0.0f, 1, 0.5f, 1, 0.5f);
        this.f71620i = rotateAnimation2;
        rotateAnimation2.setInterpolator(linearInterpolator);
        rotateAnimation2.setDuration(150L);
        rotateAnimation2.setFillAfter(true);
        RotateAnimation rotateAnimation3 = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        this.f71621k = rotateAnimation3;
        rotateAnimation3.setInterpolator(linearInterpolator);
        rotateAnimation3.setDuration(700L);
        rotateAnimation3.setRepeatCount(-1);
        rotateAnimation3.setRepeatMode(1);
        this.f71618f = str;
        this.f71616d = str2;
        this.f71617e = str3;
        if (i11 != 2) {
            imageView.setImageResource(h.pulltorefresh_down_arrow);
        } else {
            imageView.setImageResource(h.pulltorefresh_up_arrow);
        }
    }

    public void a() {
        this.f71615c.setText(this.f71616d);
        this.f71613a.clearAnimation();
        this.f71613a.startAnimation(this.f71620i);
    }

    public void b() {
        this.f71615c.setText(this.f71617e);
        this.f71613a.clearAnimation();
        this.f71613a.setVisibility(4);
        this.f71614b.startAnimation(this.f71621k);
        this.f71614b.setVisibility(0);
    }

    public void c() {
        this.f71615c.setText(this.f71618f);
        this.f71613a.clearAnimation();
        this.f71613a.startAnimation(this.f71619g);
    }

    public void setPullLabel(String str) {
        this.f71616d = str;
    }

    public void setRefreshingLabel(String str) {
        this.f71617e = str;
    }

    public void setReleaseLabel(String str) {
        this.f71618f = str;
    }

    public void setTextColor(int i11) {
        this.f71615c.setTextColor(i11);
    }
}
