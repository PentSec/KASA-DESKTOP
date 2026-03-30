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
import com.tplink.iot.devicefeature.matter.viewmodel.MatterSetupCodeViewModel;
import com.tplink.iot.devicefeature.matter.widget.RectLoadingView;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentMatterSetupCodeBinding extends ViewDataBinding {

    @Bindable
    protected View.OnClickListener A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Barrier f33487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CardView f33488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LayoutMatterSetupInfoCardBinding f33489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final View f33490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final Group f33491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f33492f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f33493g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ImageView f33494i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ImageView f33495k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f33496o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final RectLoadingView f33497p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final ToastTipBarView f33498q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f33499r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f33500s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f33501v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final TextView f33502w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f33503x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final TextView f33504y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Bindable
    protected MatterSetupCodeViewModel f33505z;

    protected FragmentMatterSetupCodeBinding(Object obj, View view, int i11, Barrier barrier, CardView cardView, LayoutMatterSetupInfoCardBinding layoutMatterSetupInfoCardBinding, View view2, Group group, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ConstraintLayout constraintLayout, RectLoadingView rectLoadingView, ToastTipBarView toastTipBarView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        super(obj, view, i11);
        this.f33487a = barrier;
        this.f33488b = cardView;
        this.f33489c = layoutMatterSetupInfoCardBinding;
        this.f33490d = view2;
        this.f33491e = group;
        this.f33492f = imageView;
        this.f33493g = imageView2;
        this.f33494i = imageView3;
        this.f33495k = imageView4;
        this.f33496o = constraintLayout;
        this.f33497p = rectLoadingView;
        this.f33498q = toastTipBarView;
        this.f33499r = textView;
        this.f33500s = textView2;
        this.f33501v = textView3;
        this.f33502w = textView4;
        this.f33503x = textView5;
        this.f33504y = textView6;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable MatterSetupCodeViewModel matterSetupCodeViewModel);
}
