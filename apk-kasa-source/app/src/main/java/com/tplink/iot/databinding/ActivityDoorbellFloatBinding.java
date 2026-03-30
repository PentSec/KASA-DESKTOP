package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.play.DoorbellViewModel;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityDoorbellFloatBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f26574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f26575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f26576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final FrameLayout f26577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f26578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final CardView f26579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ToastTipBarView f26580g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f26581i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final FrameLayout f26582k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected f f26583o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected DoorbellViewModel f26584p;

    protected ActivityDoorbellFloatBinding(Object obj, View view, int i11, TextView textView, TextView textView2, ImageView imageView, FrameLayout frameLayout, TextView textView3, CardView cardView, ToastTipBarView toastTipBarView, ConstraintLayout constraintLayout, FrameLayout frameLayout2) {
        super(obj, view, i11);
        this.f26574a = textView;
        this.f26575b = textView2;
        this.f26576c = imageView;
        this.f26577d = frameLayout;
        this.f26578e = textView3;
        this.f26579f = cardView;
        this.f26580g = toastTipBarView;
        this.f26581i = constraintLayout;
        this.f26582k = frameLayout2;
    }

    public abstract void d(@Nullable f fVar);

    public abstract void e(@Nullable DoorbellViewModel doorbellViewModel);
}
