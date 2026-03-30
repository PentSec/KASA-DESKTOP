package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.devices.trv.viewmodel.TRVWindowOpenViewModel;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityKasaTrvOpenWindowDetectionBinding extends ViewDataBinding {

    @NonNull
    public final TPSwitchCompat A;

    @NonNull
    public final LayoutItemTrvLeftTextRightCheckmarkBinding B;

    @NonNull
    public final TextViewPlus H;

    @NonNull
    public final TextViewPlus I;

    @NonNull
    public final TextViewPlus L;

    @NonNull
    public final TextViewPlus M;

    @NonNull
    public final ConstraintLayout P;

    @Bindable
    protected View.OnClickListener Q;

    @Bindable
    protected TRVWindowOpenViewModel W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final CardView f27720d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f27721e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f27722f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f27723g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ImageView f27724i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final LinearLayout f27725k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final LinearLayout f27726o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final LinearLayout f27727p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final LinearLayout f27728q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final LinearLayout f27729r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final LayoutItemTrvLeftTextRightCheckmarkBinding f27730s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final LayoutItemTrvLeftTextRightCheckmarkBinding f27731v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final NumberPickerView f27732w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27733x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final ImageView f27734y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f27735z;

    protected ActivityKasaTrvOpenWindowDetectionBinding(Object obj, View view, int i11, TextViewPlus textViewPlus, TextViewPlus textViewPlus2, TextViewPlus textViewPlus3, CardView cardView, ImageView imageView, RelativeLayout relativeLayout, ConstraintLayout constraintLayout, ImageView imageView2, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, LayoutItemTrvLeftTextRightCheckmarkBinding layoutItemTrvLeftTextRightCheckmarkBinding, LayoutItemTrvLeftTextRightCheckmarkBinding layoutItemTrvLeftTextRightCheckmarkBinding2, NumberPickerView numberPickerView, TextViewPlus textViewPlus4, ImageView imageView3, RelativeLayout relativeLayout2, TPSwitchCompat tPSwitchCompat, LayoutItemTrvLeftTextRightCheckmarkBinding layoutItemTrvLeftTextRightCheckmarkBinding3, TextViewPlus textViewPlus5, TextViewPlus textViewPlus6, TextViewPlus textViewPlus7, TextViewPlus textViewPlus8, ConstraintLayout constraintLayout2) {
        super(obj, view, i11);
        this.f27717a = textViewPlus;
        this.f27718b = textViewPlus2;
        this.f27719c = textViewPlus3;
        this.f27720d = cardView;
        this.f27721e = imageView;
        this.f27722f = relativeLayout;
        this.f27723g = constraintLayout;
        this.f27724i = imageView2;
        this.f27725k = linearLayout;
        this.f27726o = linearLayout2;
        this.f27727p = linearLayout3;
        this.f27728q = linearLayout4;
        this.f27729r = linearLayout5;
        this.f27730s = layoutItemTrvLeftTextRightCheckmarkBinding;
        this.f27731v = layoutItemTrvLeftTextRightCheckmarkBinding2;
        this.f27732w = numberPickerView;
        this.f27733x = textViewPlus4;
        this.f27734y = imageView3;
        this.f27735z = relativeLayout2;
        this.A = tPSwitchCompat;
        this.B = layoutItemTrvLeftTextRightCheckmarkBinding3;
        this.H = textViewPlus5;
        this.I = textViewPlus6;
        this.L = textViewPlus7;
        this.M = textViewPlus8;
        this.P = constraintLayout2;
    }

    public abstract void d(@Nullable TRVWindowOpenViewModel tRVWindowOpenViewModel);
}
