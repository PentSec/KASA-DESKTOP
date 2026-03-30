package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.TRVSmartControlScheduleViewModel;
import com.tplink.iot.widget.WrapContentHeightViewPager;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.viewpagerindicator.CirclePageIndicator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityKasaTrvSmartControlScheduleBinding extends ViewDataBinding {

    @NonNull
    public final ConstraintLayout A;

    @Bindable
    protected View.OnClickListener B;

    @Bindable
    protected TRVSmartControlScheduleViewModel H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final WrapContentHeightViewPager f27846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final FrameLayout f27847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FrameLayout f27848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final CirclePageIndicator f27849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f27850e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f27851f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f27852g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ImageView f27853i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final LinearLayout f27854k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ImageView f27855o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final ImageView f27856p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f27857q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final LayoutItemTrvLeftTextRightTextArrowBinding f27858r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f27859s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f27860v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27861w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27862x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27863y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27864z;

    protected ActivityKasaTrvSmartControlScheduleBinding(Object obj, View view, int i11, WrapContentHeightViewPager wrapContentHeightViewPager, FrameLayout frameLayout, FrameLayout frameLayout2, CirclePageIndicator circlePageIndicator, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, LinearLayout linearLayout, ImageView imageView5, ImageView imageView6, RelativeLayout relativeLayout, LayoutItemTrvLeftTextRightTextArrowBinding layoutItemTrvLeftTextRightTextArrowBinding, ConstraintLayout constraintLayout, TPSwitchCompat tPSwitchCompat, TextViewPlus textViewPlus, TextViewPlus textViewPlus2, TextViewPlus textViewPlus3, TextViewPlus textViewPlus4, ConstraintLayout constraintLayout2) {
        super(obj, view, i11);
        this.f27846a = wrapContentHeightViewPager;
        this.f27847b = frameLayout;
        this.f27848c = frameLayout2;
        this.f27849d = circlePageIndicator;
        this.f27850e = imageView;
        this.f27851f = imageView2;
        this.f27852g = imageView3;
        this.f27853i = imageView4;
        this.f27854k = linearLayout;
        this.f27855o = imageView5;
        this.f27856p = imageView6;
        this.f27857q = relativeLayout;
        this.f27858r = layoutItemTrvLeftTextRightTextArrowBinding;
        this.f27859s = constraintLayout;
        this.f27860v = tPSwitchCompat;
        this.f27861w = textViewPlus;
        this.f27862x = textViewPlus2;
        this.f27863y = textViewPlus3;
        this.f27864z = textViewPlus4;
        this.A = constraintLayout2;
    }
}
