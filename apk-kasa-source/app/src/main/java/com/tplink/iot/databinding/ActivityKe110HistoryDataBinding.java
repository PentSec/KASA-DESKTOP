package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityKe110HistoryDataBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f27940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f27941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f27942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f27943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f27944e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TabLayout f27945f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ToastTipBarView f27946g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f27947i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27948k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ViewPager2 f27949o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f27950p;

    protected ActivityKe110HistoryDataBinding(Object obj, View view, int i11, Button button, ImageView imageView, ImageView imageView2, ImageView imageView3, RelativeLayout relativeLayout, TabLayout tabLayout, ToastTipBarView toastTipBarView, TextView textView, TextViewPlus textViewPlus, ViewPager2 viewPager2) {
        super(obj, view, i11);
        this.f27940a = button;
        this.f27941b = imageView;
        this.f27942c = imageView2;
        this.f27943d = imageView3;
        this.f27944e = relativeLayout;
        this.f27945f = tabLayout;
        this.f27946g = toastTipBarView;
        this.f27947i = textView;
        this.f27948k = textViewPlus;
        this.f27949o = viewPager2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
