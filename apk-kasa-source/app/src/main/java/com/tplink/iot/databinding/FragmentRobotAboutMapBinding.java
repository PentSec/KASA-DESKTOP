package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.iot.robot.widget.CircleIndicatorView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentRobotAboutMapBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f33907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CircleIndicatorView f33908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f33909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f33910d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ViewPager2 f33911e;

    protected FragmentRobotAboutMapBinding(Object obj, View view, int i11, Button button, CircleIndicatorView circleIndicatorView, AppCompatImageView appCompatImageView, TextView textView, ViewPager2 viewPager2) {
        super(obj, view, i11);
        this.f33907a = button;
        this.f33908b = circleIndicatorView;
        this.f33909c = appCompatImageView;
        this.f33910d = textView;
        this.f33911e = viewPager2;
    }
}
