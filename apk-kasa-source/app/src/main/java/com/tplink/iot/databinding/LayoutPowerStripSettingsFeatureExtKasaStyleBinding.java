package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.devices.powerstrip.viewmodel.PowerStripSettingsViewModel;
import com.tplink.iot.widget.trv.ItemSettingLayout2;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutPowerStripSettingsFeatureExtKasaStyleBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout2 f37763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout2 f37764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout2 f37765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RecyclerView f37766d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f37767e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f37768f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected PowerStripSettingsViewModel f37769g;

    protected LayoutPowerStripSettingsFeatureExtKasaStyleBinding(Object obj, View view, int i11, ItemSettingLayout2 itemSettingLayout2, ItemSettingLayout2 itemSettingLayout22, ItemSettingLayout2 itemSettingLayout23, RecyclerView recyclerView, TextViewPlus textViewPlus) {
        super(obj, view, i11);
        this.f37763a = itemSettingLayout2;
        this.f37764b = itemSettingLayout22;
        this.f37765c = itemSettingLayout23;
        this.f37766d = recyclerView;
        this.f37767e = textViewPlus;
    }
}
