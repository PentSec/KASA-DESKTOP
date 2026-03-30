package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import org.libpag.PAGView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentRobotMapIntroduceBinding extends ViewDataBinding {

    @NonNull
    public final TextView A;

    @NonNull
    public final TextView B;

    @NonNull
    public final TextView H;

    @NonNull
    public final TextView I;

    @NonNull
    public final TextView L;

    @Bindable
    protected Integer M;

    @Bindable
    protected Boolean P;

    @Bindable
    protected Integer Q;

    @Bindable
    protected String W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CardView f34351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Guideline f34352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f34353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f34354d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f34355e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f34356f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f34357g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ImageView f34358i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f34359k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final LinearLayout f34360o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f34361p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f34362q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f34363r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f34364s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f34365v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final LinearLayout f34366w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final LinearLayout f34367x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final PAGView f34368y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final TextView f34369z;

    protected FragmentRobotMapIntroduceBinding(Object obj, View view, int i11, CardView cardView, Guideline guideline, AppCompatImageView appCompatImageView, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ConstraintLayout constraintLayout, LinearLayout linearLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ConstraintLayout constraintLayout5, ConstraintLayout constraintLayout6, LinearLayout linearLayout2, LinearLayout linearLayout3, PAGView pAGView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        super(obj, view, i11);
        this.f34351a = cardView;
        this.f34352b = guideline;
        this.f34353c = appCompatImageView;
        this.f34354d = imageView;
        this.f34355e = imageView2;
        this.f34356f = imageView3;
        this.f34357g = imageView4;
        this.f34358i = imageView5;
        this.f34359k = constraintLayout;
        this.f34360o = linearLayout;
        this.f34361p = constraintLayout2;
        this.f34362q = constraintLayout3;
        this.f34363r = constraintLayout4;
        this.f34364s = constraintLayout5;
        this.f34365v = constraintLayout6;
        this.f34366w = linearLayout2;
        this.f34367x = linearLayout3;
        this.f34368y = pAGView;
        this.f34369z = textView;
        this.A = textView2;
        this.B = textView3;
        this.H = textView4;
        this.I = textView5;
        this.L = textView6;
    }

    public abstract void d(@Nullable Boolean bool);

    public abstract void e(@Nullable Integer num);

    public abstract void f(@Nullable String str);

    public abstract void h(@Nullable Integer num);
}
