package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.ViewStubProxy;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.iot.robot.widget.CircleIndicatorView;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentRobotBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CircleIndicatorView f34014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f34015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f34016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final PullToRefreshContainer f34017d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final FrameLayout f34018e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ViewPager2 f34019f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ViewStubProxy f34020g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f34021i;

    protected FragmentRobotBinding(Object obj, View view, int i11, CircleIndicatorView circleIndicatorView, AppCompatImageView appCompatImageView, LinearLayout linearLayout, PullToRefreshContainer pullToRefreshContainer, FrameLayout frameLayout, ViewPager2 viewPager2, ViewStubProxy viewStubProxy) {
        super(obj, view, i11);
        this.f34014a = circleIndicatorView;
        this.f34015b = appCompatImageView;
        this.f34016c = linearLayout;
        this.f34017d = pullToRefreshContainer;
        this.f34018e = frameLayout;
        this.f34019f = viewPager2;
        this.f34020g = viewStubProxy;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
