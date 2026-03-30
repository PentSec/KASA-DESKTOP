package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityAutoLightControlBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f25604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f25605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f25606c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f25607d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f25608e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f25609f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f25610g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f25611i;

    protected ActivityAutoLightControlBinding(Object obj, View view, int i11, View view2, ItemSettingLayout itemSettingLayout, TextView textView, ItemSettingLayout itemSettingLayout2, TextView textView2, TPSwitchCompat tPSwitchCompat, TextView textView3, TextView textView4) {
        super(obj, view, i11);
        this.f25604a = view2;
        this.f25605b = itemSettingLayout;
        this.f25606c = textView;
        this.f25607d = itemSettingLayout2;
        this.f25608e = textView2;
        this.f25609f = tPSwitchCompat;
        this.f25610g = textView3;
        this.f25611i = textView4;
    }
}
