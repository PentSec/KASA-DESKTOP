package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import com.tplink.iot.devices.iothub.viewmodel.HubSettingsViewModel;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityKasaHubSettingsBinding extends ViewDataBinding {

    @NonNull
    public final TitleBarView A;

    @NonNull
    public final TextView B;

    @Bindable
    protected View.OnClickListener H;

    @Bindable
    protected HubSettingsViewModel I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ButtonWithProgress f27307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final View f27309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f27310d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f27311e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final View f27312f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final View f27313g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f27314i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27315k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final View f27316o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final View f27317p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f27318q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final View f27319r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final View f27320s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final LinearLayout f27321v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final ImageView f27322w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final CircularProgressView f27323x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final ImageView f27324y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final TextView f27325z;

    protected ActivityKasaHubSettingsBinding(Object obj, View view, int i11, ButtonWithProgress buttonWithProgress, TextViewPlus textViewPlus, View view2, ImageView imageView, ConstraintLayout constraintLayout, View view3, View view4, ItemSettingLayout itemSettingLayout, TextViewPlus textViewPlus2, View view5, View view6, ConstraintLayout constraintLayout2, View view7, View view8, LinearLayout linearLayout, ImageView imageView2, CircularProgressView circularProgressView, ImageView imageView3, TextView textView, TitleBarView titleBarView, TextView textView2) {
        super(obj, view, i11);
        this.f27307a = buttonWithProgress;
        this.f27308b = textViewPlus;
        this.f27309c = view2;
        this.f27310d = imageView;
        this.f27311e = constraintLayout;
        this.f27312f = view3;
        this.f27313g = view4;
        this.f27314i = itemSettingLayout;
        this.f27315k = textViewPlus2;
        this.f27316o = view5;
        this.f27317p = view6;
        this.f27318q = constraintLayout2;
        this.f27319r = view7;
        this.f27320s = view8;
        this.f27321v = linearLayout;
        this.f27322w = imageView2;
        this.f27323x = circularProgressView;
        this.f27324y = imageView3;
        this.f27325z = textView;
        this.A = titleBarView;
        this.B = textView2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable HubSettingsViewModel hubSettingsViewModel);
}
