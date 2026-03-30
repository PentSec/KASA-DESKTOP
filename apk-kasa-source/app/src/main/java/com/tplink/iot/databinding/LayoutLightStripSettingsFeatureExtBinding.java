package com.tplink.iot.databinding;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.lightstrip.viewmodel.LightStripSettingsViewModel;
import com.tplink.iot.widget.viewgroup.ItemInfoLayout;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutLightStripSettingsFeatureExtBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f37479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f37480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f37481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ItemInfoLayout f37482d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f37483e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f37484f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected LightStripSettingsViewModel f37485g;

    protected LayoutLightStripSettingsFeatureExtBinding(Object obj, View view, int i11, ItemSettingLayout itemSettingLayout, TextView textView, RelativeLayout relativeLayout, ItemInfoLayout itemInfoLayout, TPSwitchCompat tPSwitchCompat) {
        super(obj, view, i11);
        this.f37479a = itemSettingLayout;
        this.f37480b = textView;
        this.f37481c = relativeLayout;
        this.f37482d = itemInfoLayout;
        this.f37483e = tPSwitchCompat;
    }
}
