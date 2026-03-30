package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.play.PanoramaViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.VideoPlayViewModel;
import com.tplink.iot.widget.panoramic.PanoramaLayout;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentPanoramaControlBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f33676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f33677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CardView f33678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final CardView f33679d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final CardView f33680e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final Button f33681f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final PanoramaLayout f33682g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f33683i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final CardView f33684k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f33685o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final ImageView f33686p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final ImageView f33687q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected f f33688r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Bindable
    protected PanoramaViewModel f33689s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Bindable
    protected VideoPlayViewModel f33690v;

    protected FragmentPanoramaControlBinding(Object obj, View view, int i11, TextView textView, CameraLoadingView cameraLoadingView, CardView cardView, CardView cardView2, CardView cardView3, Button button, PanoramaLayout panoramaLayout, ConstraintLayout constraintLayout, CardView cardView4, TextView textView2, ImageView imageView, ImageView imageView2) {
        super(obj, view, i11);
        this.f33676a = textView;
        this.f33677b = cameraLoadingView;
        this.f33678c = cardView;
        this.f33679d = cardView2;
        this.f33680e = cardView3;
        this.f33681f = button;
        this.f33682g = panoramaLayout;
        this.f33683i = constraintLayout;
        this.f33684k = cardView4;
        this.f33685o = textView2;
        this.f33686p = imageView;
        this.f33687q = imageView2;
    }

    public abstract void d(@Nullable VideoPlayViewModel videoPlayViewModel);

    public abstract void e(@Nullable f fVar);

    public abstract void f(@Nullable PanoramaViewModel panoramaViewModel);
}
