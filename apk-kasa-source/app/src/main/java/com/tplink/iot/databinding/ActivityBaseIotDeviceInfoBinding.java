package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devicecommon.viewmodel.IoTDeviceInfoCommonViewModel;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityBaseIotDeviceInfoBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f25765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f25766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f25767c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f25768d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f25769e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f25770f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f25771g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f25772i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f25773k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f25774o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final ImageView f25775p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f25776q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f25777r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final ImageView f25778s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f25779v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final TextView f25780w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Bindable
    protected IoTDeviceInfoCommonViewModel f25781x;

    protected ActivityBaseIotDeviceInfoBinding(Object obj, View view, int i11, View view2, View view3, ItemSettingLayout itemSettingLayout, ItemSettingLayout itemSettingLayout2, ItemSettingLayout itemSettingLayout3, ItemSettingLayout itemSettingLayout4, ItemSettingLayout itemSettingLayout5, ItemSettingLayout itemSettingLayout6, ItemSettingLayout itemSettingLayout7, ConstraintLayout constraintLayout, ImageView imageView, ItemSettingLayout itemSettingLayout8, ItemSettingLayout itemSettingLayout9, ImageView imageView2, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f25765a = view2;
        this.f25766b = view3;
        this.f25767c = itemSettingLayout;
        this.f25768d = itemSettingLayout2;
        this.f25769e = itemSettingLayout3;
        this.f25770f = itemSettingLayout4;
        this.f25771g = itemSettingLayout5;
        this.f25772i = itemSettingLayout6;
        this.f25773k = itemSettingLayout7;
        this.f25774o = constraintLayout;
        this.f25775p = imageView;
        this.f25776q = itemSettingLayout8;
        this.f25777r = itemSettingLayout9;
        this.f25778s = imageView2;
        this.f25779v = textView;
        this.f25780w = textView2;
    }

    public abstract void d(@Nullable IoTDeviceInfoCommonViewModel ioTDeviceInfoCommonViewModel);
}
