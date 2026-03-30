package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import androidx.cardview.widget.CardView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.notification.NotDisturbViewModel;
import com.tplink.libbaseui.base.widget.WeekdayPickerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityNotDisturbSettingBinding extends ViewDataBinding {

    @NonNull
    public final WeekdayPickerView A;

    @Bindable
    protected NotDisturbViewModel B;

    @Bindable
    protected View.OnClickListener H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CardView f28470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CardView f28471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CardView f28472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f28473d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f28474e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f28475f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28476g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28477i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28478k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28479o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final CardView f28480p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final SwitchCompat f28481q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f28482r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f28483s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f28484v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final TextView f28485w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f28486x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final TextView f28487y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final View f28488z;

    protected ActivityNotDisturbSettingBinding(Object obj, View view, int i11, CardView cardView, CardView cardView2, CardView cardView3, ImageView imageView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, CardView cardView4, SwitchCompat switchCompat, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, View view2, WeekdayPickerView weekdayPickerView) {
        super(obj, view, i11);
        this.f28470a = cardView;
        this.f28471b = cardView2;
        this.f28472c = cardView3;
        this.f28473d = imageView;
        this.f28474e = imageView2;
        this.f28475f = imageView3;
        this.f28476g = linearLayout;
        this.f28477i = linearLayout2;
        this.f28478k = linearLayout3;
        this.f28479o = linearLayout4;
        this.f28480p = cardView4;
        this.f28481q = switchCompat;
        this.f28482r = textView;
        this.f28483s = textView2;
        this.f28484v = textView3;
        this.f28485w = textView4;
        this.f28486x = textView5;
        this.f28487y = textView6;
        this.f28488z = view2;
        this.A = weekdayPickerView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable NotDisturbViewModel notDisturbViewModel);
}
