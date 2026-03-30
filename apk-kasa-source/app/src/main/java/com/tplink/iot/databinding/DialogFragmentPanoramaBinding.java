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
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class DialogFragmentPanoramaBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f30810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f30811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f30812c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final CardView f30813d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final CardView f30814e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final CardView f30815f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f30816g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final Button f30817i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f30818k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected f f30819o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected PanoramaViewModel f30820p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected VideoPlayViewModel f30821q;

    protected DialogFragmentPanoramaBinding(Object obj, View view, int i11, TextView textView, TextView textView2, ImageView imageView, CardView cardView, CardView cardView2, CardView cardView3, ConstraintLayout constraintLayout, Button button, TextView textView3) {
        super(obj, view, i11);
        this.f30810a = textView;
        this.f30811b = textView2;
        this.f30812c = imageView;
        this.f30813d = cardView;
        this.f30814e = cardView2;
        this.f30815f = cardView3;
        this.f30816g = constraintLayout;
        this.f30817i = button;
        this.f30818k = textView3;
    }

    public abstract void d(@Nullable VideoPlayViewModel videoPlayViewModel);

    public abstract void e(@Nullable f fVar);

    public abstract void f(@Nullable PanoramaViewModel panoramaViewModel);
}
