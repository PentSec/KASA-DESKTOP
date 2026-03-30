package com.tplink.iot.databinding;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devicefeature.autooff.AutoOffViewModel;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityAutoOffBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f25630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f25631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f25632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f25633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f25634e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f25635f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f25636g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected AutoOffViewModel f25637i;

    protected ActivityAutoOffBinding(Object obj, View view, int i11, ItemSettingLayout itemSettingLayout, RelativeLayout relativeLayout, TPSwitchCompat tPSwitchCompat, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f25630a = itemSettingLayout;
        this.f25631b = relativeLayout;
        this.f25632c = tPSwitchCompat;
        this.f25633d = textView;
        this.f25634e = textView2;
        this.f25635f = textView3;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable AutoOffViewModel autoOffViewModel);
}
