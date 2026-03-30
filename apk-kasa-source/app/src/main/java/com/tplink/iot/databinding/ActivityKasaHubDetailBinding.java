package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.svg.AppSVGImageView;
import com.tplink.iot.devices.iothub.viewmodel.HubDetailViewModel;
import com.tplink.iot.kasadevices.kasahub.widget.RippleDiffuseView;
import org.libpag.PAGView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityKasaHubDetailBinding extends ViewDataBinding {

    @NonNull
    public final ImageView A;

    @NonNull
    public final ImageView B;

    @NonNull
    public final ImageView H;

    @NonNull
    public final PAGView I;

    @NonNull
    public final LinearLayout L;

    @NonNull
    public final TextView M;

    @NonNull
    public final TextView P;

    @NonNull
    public final TextView Q;

    @NonNull
    public final TextView W;

    @NonNull
    public final TextView X;

    @Bindable
    protected HubDetailViewModel Y;

    @Bindable
    protected View.OnClickListener Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CardView f27284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CardView f27285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f27286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final NestedScrollView f27287d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RippleDiffuseView f27288e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final FrameLayout f27289f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final FrameLayout f27290g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final FrameLayout f27291i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final FrameLayout f27292k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final FrameLayout f27293o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f27294p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final ImageView f27295q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final LinearLayout f27296r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f27297s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final View f27298v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final ImageView f27299w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final ImageView f27300x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final AppSVGImageView f27301y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final ImageView f27302z;

    protected ActivityKasaHubDetailBinding(Object obj, View view, int i11, CardView cardView, CardView cardView2, TextView textView, NestedScrollView nestedScrollView, RippleDiffuseView rippleDiffuseView, FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, FrameLayout frameLayout4, FrameLayout frameLayout5, ConstraintLayout constraintLayout, ImageView imageView, LinearLayout linearLayout, ConstraintLayout constraintLayout2, View view2, ImageView imageView2, ImageView imageView3, AppSVGImageView appSVGImageView, ImageView imageView4, ImageView imageView5, ImageView imageView6, ImageView imageView7, PAGView pAGView, LinearLayout linearLayout2, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        super(obj, view, i11);
        this.f27284a = cardView;
        this.f27285b = cardView2;
        this.f27286c = textView;
        this.f27287d = nestedScrollView;
        this.f27288e = rippleDiffuseView;
        this.f27289f = frameLayout;
        this.f27290g = frameLayout2;
        this.f27291i = frameLayout3;
        this.f27292k = frameLayout4;
        this.f27293o = frameLayout5;
        this.f27294p = constraintLayout;
        this.f27295q = imageView;
        this.f27296r = linearLayout;
        this.f27297s = constraintLayout2;
        this.f27298v = view2;
        this.f27299w = imageView2;
        this.f27300x = imageView3;
        this.f27301y = appSVGImageView;
        this.f27302z = imageView4;
        this.A = imageView5;
        this.B = imageView6;
        this.H = imageView7;
        this.I = pAGView;
        this.L = linearLayout2;
        this.M = textView2;
        this.P = textView3;
        this.Q = textView4;
        this.W = textView5;
        this.X = textView6;
    }

    public abstract void d(@Nullable HubDetailViewModel hubDetailViewModel);

    public abstract void e(@Nullable View.OnClickListener onClickListener);
}
