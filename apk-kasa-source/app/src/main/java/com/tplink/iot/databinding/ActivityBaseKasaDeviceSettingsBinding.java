package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel;
import com.tplink.iot.widget.trv.ItemSettingLayout2;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityBaseKasaDeviceSettingsBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f25822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final FrameLayout f25823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FrameLayout f25824c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f25825d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout2 f25826e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f25827f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout2 f25828g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final View f25829i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final View f25830k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout2 f25831o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final LinearLayout f25832p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final ImageView f25833q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final ImageView f25834r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final ToastTipBarView f25835s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f25836v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Bindable
    protected IoTSettingsBaseViewModel f25837w;

    protected ActivityBaseKasaDeviceSettingsBinding(Object obj, View view, int i11, TextViewPlus textViewPlus, FrameLayout frameLayout, FrameLayout frameLayout2, ConstraintLayout constraintLayout, ItemSettingLayout2 itemSettingLayout2, TextViewPlus textViewPlus2, ItemSettingLayout2 itemSettingLayout22, View view2, View view3, ItemSettingLayout2 itemSettingLayout23, LinearLayout linearLayout, ImageView imageView, ImageView imageView2, ToastTipBarView toastTipBarView) {
        super(obj, view, i11);
        this.f25822a = textViewPlus;
        this.f25823b = frameLayout;
        this.f25824c = frameLayout2;
        this.f25825d = constraintLayout;
        this.f25826e = itemSettingLayout2;
        this.f25827f = textViewPlus2;
        this.f25828g = itemSettingLayout22;
        this.f25829i = view2;
        this.f25830k = view3;
        this.f25831o = itemSettingLayout23;
        this.f25832p = linearLayout;
        this.f25833q = imageView;
        this.f25834r = imageView2;
        this.f25835s = toastTipBarView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable IoTSettingsBaseViewModel ioTSettingsBaseViewModel);
}
