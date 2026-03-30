package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabItem;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentBillSettingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final AppCompatEditText f31360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final FrameLayout f31361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f31362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f31363d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f31364e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TabLayout f31365f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TabItem f31366g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TabItem f31367i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f31368k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f31369o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f31370p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f31371q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f31372r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final ViewPager2 f31373s;

    protected FragmentBillSettingBinding(Object obj, View view, int i11, AppCompatEditText appCompatEditText, FrameLayout frameLayout, ImageView imageView, RelativeLayout relativeLayout, ConstraintLayout constraintLayout, TabLayout tabLayout, TabItem tabItem, TabItem tabItem2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, ViewPager2 viewPager2) {
        super(obj, view, i11);
        this.f31360a = appCompatEditText;
        this.f31361b = frameLayout;
        this.f31362c = imageView;
        this.f31363d = relativeLayout;
        this.f31364e = constraintLayout;
        this.f31365f = tabLayout;
        this.f31366g = tabItem;
        this.f31367i = tabItem2;
        this.f31368k = textView;
        this.f31369o = textView2;
        this.f31370p = textView3;
        this.f31371q = textView4;
        this.f31372r = textView5;
        this.f31373s = viewPager2;
    }
}
