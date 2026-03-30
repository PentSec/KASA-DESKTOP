package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.play.DoorbellViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentDoorbellLiveBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Guideline f32682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Guideline f32683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Guideline f32684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final Guideline f32685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f32686e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final View f32687f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final FrameLayout f32688g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f32689i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ImageView f32690k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final FrameLayout f32691o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final ImageView f32692p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f32693q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final ImageView f32694r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final ImageView f32695s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final ImageView f32696v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Bindable
    protected f f32697w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Bindable
    protected DoorbellViewModel f32698x;

    protected FragmentDoorbellLiveBinding(Object obj, View view, int i11, Guideline guideline, Guideline guideline2, Guideline guideline3, Guideline guideline4, ImageView imageView, View view2, FrameLayout frameLayout, ConstraintLayout constraintLayout, ImageView imageView2, FrameLayout frameLayout2, ImageView imageView3, TextView textView, ImageView imageView4, ImageView imageView5, ImageView imageView6) {
        super(obj, view, i11);
        this.f32682a = guideline;
        this.f32683b = guideline2;
        this.f32684c = guideline3;
        this.f32685d = guideline4;
        this.f32686e = imageView;
        this.f32687f = view2;
        this.f32688g = frameLayout;
        this.f32689i = constraintLayout;
        this.f32690k = imageView2;
        this.f32691o = frameLayout2;
        this.f32692p = imageView3;
        this.f32693q = textView;
        this.f32694r = imageView4;
        this.f32695s = imageView5;
        this.f32696v = imageView6;
    }

    public abstract void d(@Nullable f fVar);

    public abstract void e(@Nullable DoorbellViewModel doorbellViewModel);
}
