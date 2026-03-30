package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel;
import com.tplink.iot.widget.SmoothSeekbar;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityNightVisionModeBinding extends ViewDataBinding {

    @NonNull
    public final ImageView A;

    @NonNull
    public final CameraLoadingView B;

    @NonNull
    public final TextView H;

    @NonNull
    public final LinearLayout I;

    @NonNull
    public final LinearLayout L;

    @NonNull
    public final LinearLayout M;

    @NonNull
    public final View M1;

    @NonNull
    public final LinearLayout P;

    @NonNull
    public final LinearLayout Q;

    @NonNull
    public final TextView V1;

    @NonNull
    public final TextView V2;

    @NonNull
    public final LinearLayout W;

    @NonNull
    public final LinearLayout X;

    @NonNull
    public final RelativeLayout Y;

    @NonNull
    public final RelativeLayout Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final MaterialCardView f28403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final MaterialCardView f28404b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28405b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    @NonNull
    public final TextView f28406b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CardView f28407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f28408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28409e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final Group f28410f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final Guideline f28411g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final Guideline f28412i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    @NonNull
    public final TextView f28413i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    @NonNull
    public final TextView f28414i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ImageView f28415k;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    @Bindable
    protected NightVisionModeViewModel f28416m4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ImageView f28417o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f28418p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @NonNull
    public final ImageView f28419p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f28420p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    @NonNull
    public final TextView f28421p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    @NonNull
    public final TextView f28422p3;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f28423q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f28424r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final ImageView f28425s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final ImageView f28426v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f28427v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    @NonNull
    public final TextView f28428v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    @NonNull
    public final TextView f28429v3;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final ImageView f28430w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final ImageView f28431x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    @NonNull
    public final RecyclerView f28432x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    @NonNull
    public final TextView f28433x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final ImageView f28434y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    @NonNull
    public final SmoothSeekbar f28435y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    @NonNull
    public final TextView f28436y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final ImageView f28437z;

    protected ActivityNightVisionModeBinding(Object obj, View view, int i11, MaterialCardView materialCardView, MaterialCardView materialCardView2, CardView cardView, ImageView imageView, LinearLayout linearLayout, Group group, Guideline guideline, Guideline guideline2, ImageView imageView2, ImageView imageView3, TextView textView, TextView textView2, TextView textView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, ImageView imageView7, ImageView imageView8, ImageView imageView9, ImageView imageView10, CameraLoadingView cameraLoadingView, TextView textView4, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, LinearLayout linearLayout6, LinearLayout linearLayout7, LinearLayout linearLayout8, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, ImageView imageView11, LinearLayout linearLayout9, TextView textView5, RelativeLayout relativeLayout3, RelativeLayout relativeLayout4, RecyclerView recyclerView, SmoothSeekbar smoothSeekbar, View view2, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, TextView textView15) {
        super(obj, view, i11);
        this.f28403a = materialCardView;
        this.f28404b = materialCardView2;
        this.f28407c = cardView;
        this.f28408d = imageView;
        this.f28409e = linearLayout;
        this.f28410f = group;
        this.f28411g = guideline;
        this.f28412i = guideline2;
        this.f28415k = imageView2;
        this.f28417o = imageView3;
        this.f28418p = textView;
        this.f28423q = textView2;
        this.f28424r = textView3;
        this.f28425s = imageView4;
        this.f28426v = imageView5;
        this.f28430w = imageView6;
        this.f28431x = imageView7;
        this.f28434y = imageView8;
        this.f28437z = imageView9;
        this.A = imageView10;
        this.B = cameraLoadingView;
        this.H = textView4;
        this.I = linearLayout2;
        this.L = linearLayout3;
        this.M = linearLayout4;
        this.P = linearLayout5;
        this.Q = linearLayout6;
        this.W = linearLayout7;
        this.X = linearLayout8;
        this.Y = relativeLayout;
        this.Z = relativeLayout2;
        this.f28419p0 = imageView11;
        this.f28405b1 = linearLayout9;
        this.f28413i1 = textView5;
        this.f28420p1 = relativeLayout3;
        this.f28427v1 = relativeLayout4;
        this.f28432x1 = recyclerView;
        this.f28435y1 = smoothSeekbar;
        this.M1 = view2;
        this.V1 = textView6;
        this.f28406b2 = textView7;
        this.f28414i2 = textView8;
        this.f28421p2 = textView9;
        this.f28428v2 = textView10;
        this.f28433x2 = textView11;
        this.f28436y2 = textView12;
        this.V2 = textView13;
        this.f28422p3 = textView14;
        this.f28429v3 = textView15;
    }

    public abstract void d(@Nullable NightVisionModeViewModel nightVisionModeViewModel);
}
