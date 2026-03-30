package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.iot.widget.PowerStripBottomDots;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentNewFunctionGuidanceDialogBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final PowerStripBottomDots f33613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f33614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f33615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f33616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f33617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ScrollView f33618f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ViewPager2 f33619g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f33620i;

    protected FragmentNewFunctionGuidanceDialogBinding(Object obj, View view, int i11, PowerStripBottomDots powerStripBottomDots, ImageView imageView, ImageView imageView2, RelativeLayout relativeLayout, ConstraintLayout constraintLayout, ScrollView scrollView, ViewPager2 viewPager2) {
        super(obj, view, i11);
        this.f33613a = powerStripBottomDots;
        this.f33614b = imageView;
        this.f33615c = imageView2;
        this.f33616d = relativeLayout;
        this.f33617e = constraintLayout;
        this.f33618f = scrollView;
        this.f33619g = viewPager2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
