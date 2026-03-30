package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.ths.viewmodel.THSSettingsViewModel;
import com.tplink.iot.widget.viewgroup.ItemInfoLayout;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutThsSettingsFeatureExtBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f38246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ItemInfoLayout f38247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ItemInfoLayout f38248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ItemInfoLayout f38249d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f38250e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f38251f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ItemInfoLayout f38252g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected THSSettingsViewModel f38253i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f38254k;

    protected LayoutThsSettingsFeatureExtBinding(Object obj, View view, int i11, View view2, ItemInfoLayout itemInfoLayout, ItemInfoLayout itemInfoLayout2, ItemInfoLayout itemInfoLayout3, ItemSettingLayout itemSettingLayout, ItemSettingLayout itemSettingLayout2, ItemInfoLayout itemInfoLayout4) {
        super(obj, view, i11);
        this.f38246a = view2;
        this.f38247b = itemInfoLayout;
        this.f38248c = itemInfoLayout2;
        this.f38249d = itemInfoLayout3;
        this.f38250e = itemSettingLayout;
        this.f38251f = itemSettingLayout2;
        this.f38252g = itemInfoLayout4;
    }
}
