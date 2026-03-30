package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.view.ipcamera.widget.tipsbar.TipsBar;
import com.tplink.iot.viewmodel.ipcamera.play.VideoPlayViewModel;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityVideoPlayNewIpcBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final FrameLayout f30536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final FrameLayout f30537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FrameLayout f30538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ToastTipBarView f30539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TipsBar f30540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f30541f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f30542g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ImageView f30543i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f30544k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f30545o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final LinearLayout f30546p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final ToastTipBarView f30547q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final ToastTipBarView f30548r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final Toolbar f30549s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f30550v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final TextView f30551w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final View f30552x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final FrameLayout f30553y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Bindable
    protected VideoPlayViewModel f30554z;

    protected ActivityVideoPlayNewIpcBinding(Object obj, View view, int i11, FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, ToastTipBarView toastTipBarView, TipsBar tipsBar, RelativeLayout relativeLayout, ConstraintLayout constraintLayout, ImageView imageView, TextView textView, TextView textView2, LinearLayout linearLayout, ToastTipBarView toastTipBarView2, ToastTipBarView toastTipBarView3, Toolbar toolbar, TextView textView3, TextView textView4, View view2, FrameLayout frameLayout4) {
        super(obj, view, i11);
        this.f30536a = frameLayout;
        this.f30537b = frameLayout2;
        this.f30538c = frameLayout3;
        this.f30539d = toastTipBarView;
        this.f30540e = tipsBar;
        this.f30541f = relativeLayout;
        this.f30542g = constraintLayout;
        this.f30543i = imageView;
        this.f30544k = textView;
        this.f30545o = textView2;
        this.f30546p = linearLayout;
        this.f30547q = toastTipBarView2;
        this.f30548r = toastTipBarView3;
        this.f30549s = toolbar;
        this.f30550v = textView3;
        this.f30551w = textView4;
        this.f30552x = view2;
        this.f30553y = frameLayout4;
    }

    public abstract void d(@Nullable VideoPlayViewModel videoPlayViewModel);
}
