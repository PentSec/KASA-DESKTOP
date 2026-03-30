package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.devicefeature.matter.viewmodel.MatterSetupCodeViewModel;
import com.tplink.iot.devicefeature.matter.widget.RectLoadingView;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentMatterBindToMatterBinding extends ViewDataBinding {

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

    @NonNull
    public final TextView Y;

    @NonNull
    public final TextView Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Barrier f33461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Barrier f33462b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    @Bindable
    protected MatterSetupCodeViewModel f33463b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Barrier f33464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final CardView f33465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LayoutMatterSetupInfoCardBinding f33466e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final CardView f33467f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final View f33468g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final Group f33469i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f33470i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final Group f33471k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ImageView f33472o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final ImageView f33473p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @NonNull
    public final TextView f33474p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final ImageView f33475q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final ImageView f33476r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f33477s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final RectLoadingView f33478v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final RecyclerView f33479w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final ToastTipBarView f33480x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final TextView f33481y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final TextView f33482z;

    protected FragmentMatterBindToMatterBinding(Object obj, View view, int i11, Barrier barrier, Barrier barrier2, Barrier barrier3, CardView cardView, LayoutMatterSetupInfoCardBinding layoutMatterSetupInfoCardBinding, CardView cardView2, View view2, Group group, Group group2, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ConstraintLayout constraintLayout, RectLoadingView rectLoadingView, RecyclerView recyclerView, ToastTipBarView toastTipBarView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, TextView textView15) {
        super(obj, view, i11);
        this.f33461a = barrier;
        this.f33462b = barrier2;
        this.f33464c = barrier3;
        this.f33465d = cardView;
        this.f33466e = layoutMatterSetupInfoCardBinding;
        this.f33467f = cardView2;
        this.f33468g = view2;
        this.f33469i = group;
        this.f33471k = group2;
        this.f33472o = imageView;
        this.f33473p = imageView2;
        this.f33475q = imageView3;
        this.f33476r = imageView4;
        this.f33477s = constraintLayout;
        this.f33478v = rectLoadingView;
        this.f33479w = recyclerView;
        this.f33480x = toastTipBarView;
        this.f33481y = textView;
        this.f33482z = textView2;
        this.A = textView3;
        this.B = textView4;
        this.H = textView5;
        this.I = textView6;
        this.L = textView7;
        this.M = textView8;
        this.P = textView9;
        this.Q = textView10;
        this.W = textView11;
        this.X = textView12;
        this.Y = textView13;
        this.Z = textView14;
        this.f33474p0 = textView15;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable MatterSetupCodeViewModel matterSetupCodeViewModel);
}
