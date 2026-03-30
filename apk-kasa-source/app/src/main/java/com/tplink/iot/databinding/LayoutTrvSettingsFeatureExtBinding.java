package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel;
import com.tplink.iot.widget.viewgroup.ItemInfoLayout;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutTrvSettingsFeatureExtBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f38399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f38400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f38401c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f38402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ItemInfoLayout f38403e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ItemInfoLayout f38404f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f38405g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f38406i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f38407k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f38408o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f38409p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f38410q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected TRVSettingsViewModel f38411r;

    protected LayoutTrvSettingsFeatureExtBinding(Object obj, View view, int i11, ItemSettingLayout itemSettingLayout, ItemSettingLayout itemSettingLayout2, ItemSettingLayout itemSettingLayout3, ItemSettingLayout itemSettingLayout4, ItemInfoLayout itemInfoLayout, ItemInfoLayout itemInfoLayout2, ItemSettingLayout itemSettingLayout5, ItemSettingLayout itemSettingLayout6, ItemSettingLayout itemSettingLayout7, ItemSettingLayout itemSettingLayout8, ItemSettingLayout itemSettingLayout9) {
        super(obj, view, i11);
        this.f38399a = itemSettingLayout;
        this.f38400b = itemSettingLayout2;
        this.f38401c = itemSettingLayout3;
        this.f38402d = itemSettingLayout4;
        this.f38403e = itemInfoLayout;
        this.f38404f = itemInfoLayout2;
        this.f38405g = itemSettingLayout5;
        this.f38406i = itemSettingLayout6;
        this.f38407k = itemSettingLayout7;
        this.f38408o = itemSettingLayout8;
        this.f38409p = itemSettingLayout9;
    }
}
