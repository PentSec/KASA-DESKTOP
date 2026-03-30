package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.widget.cameralive.VideoSurfaceViewLayout;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import org.libpag.PAGView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCameraInstallGuideCommonBinding extends ViewDataBinding {

    @NonNull
    public final TextView A;

    @NonNull
    public final TextView B;

    @NonNull
    public final TextView H;

    @NonNull
    public final TextView I;

    @NonNull
    public final VideoSurfaceViewLayout L;

    @Bindable
    protected View.OnClickListener M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f31724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TPRefreshableButton2 f31725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Button f31726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final Button f31727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final FrameLayout f31728e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f31729f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f31730g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f31731i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ImageView f31732k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ImageView f31733o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final ImageView f31734p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final LinearLayout f31735q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final LinearLayout f31736r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final ImageView f31737s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final PAGView f31738v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final LinearLayout f31739w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f31740x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final TextView f31741y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final TextView f31742z;

    protected FragmentCameraInstallGuideCommonBinding(Object obj, View view, int i11, Button button, TPRefreshableButton2 tPRefreshableButton2, Button button2, Button button3, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, TextView textView, ImageView imageView3, ImageView imageView4, ImageView imageView5, LinearLayout linearLayout, LinearLayout linearLayout2, ImageView imageView6, PAGView pAGView, LinearLayout linearLayout3, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, VideoSurfaceViewLayout videoSurfaceViewLayout) {
        super(obj, view, i11);
        this.f31724a = button;
        this.f31725b = tPRefreshableButton2;
        this.f31726c = button2;
        this.f31727d = button3;
        this.f31728e = frameLayout;
        this.f31729f = imageView;
        this.f31730g = imageView2;
        this.f31731i = textView;
        this.f31732k = imageView3;
        this.f31733o = imageView4;
        this.f31734p = imageView5;
        this.f31735q = linearLayout;
        this.f31736r = linearLayout2;
        this.f31737s = imageView6;
        this.f31738v = pAGView;
        this.f31739w = linearLayout3;
        this.f31740x = textView2;
        this.f31741y = textView3;
        this.f31742z = textView4;
        this.A = textView5;
        this.B = textView6;
        this.H = textView7;
        this.I = textView8;
        this.L = videoSurfaceViewLayout;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
