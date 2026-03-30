package com.tplink.iot.databinding;

import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.SeekBarBindingAdapter;
import com.tplink.iot.view.ipcamera.setting.aidetection.TPSeekbar;
import com.tplink.iot.viewmodel.ipcamera.setting.aidetection.GlassDetectionViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityGlassDetectionBinding extends ViewDataBinding {

    @Bindable
    protected View.OnClickListener A;

    @Bindable
    protected SeekBarBindingAdapter.OnStopTrackingTouch B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f26969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f26970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final View f26971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final FrameLayout f26972d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f26973e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f26974f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final LinearLayout f26975g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f26976i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f26977k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f26978o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final CheckBox f26979p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f26980q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f26981r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f26982s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final Toolbar f26983v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final LinearLayout f26984w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final TPSeekbar f26985x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final TextView f26986y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Bindable
    protected GlassDetectionViewModel f26987z;

    protected ActivityGlassDetectionBinding(Object obj, View view, int i11, View view2, View view3, View view4, FrameLayout frameLayout, ConstraintLayout constraintLayout, ImageView imageView, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, CheckBox checkBox, TextView textView4, ConstraintLayout constraintLayout2, TextView textView5, Toolbar toolbar, LinearLayout linearLayout2, TPSeekbar tPSeekbar, TextView textView6) {
        super(obj, view, i11);
        this.f26969a = view2;
        this.f26970b = view3;
        this.f26971c = view4;
        this.f26972d = frameLayout;
        this.f26973e = constraintLayout;
        this.f26974f = imageView;
        this.f26975g = linearLayout;
        this.f26976i = textView;
        this.f26977k = textView2;
        this.f26978o = textView3;
        this.f26979p = checkBox;
        this.f26980q = textView4;
        this.f26981r = constraintLayout2;
        this.f26982s = textView5;
        this.f26983v = toolbar;
        this.f26984w = linearLayout2;
        this.f26985x = tPSeekbar;
        this.f26986y = textView6;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable GlassDetectionViewModel glassDetectionViewModel);
}
