package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.devices.switchstrip.viewmodel.SwitchStripSettingsViewModel;
import com.tplink.iot.widget.trv.ItemSettingLayout2;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutSwitchStripSettingsFeatureExtKasaStyleBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout2 f38183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout2 f38184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout2 f38185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout2 f38186d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout2 f38187e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout2 f38188f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout2 f38189g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout2 f38190i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout2 f38191k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final RecyclerView f38192o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f38193p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f38194q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected SwitchStripSettingsViewModel f38195r;

    protected LayoutSwitchStripSettingsFeatureExtKasaStyleBinding(Object obj, View view, int i11, ItemSettingLayout2 itemSettingLayout2, ItemSettingLayout2 itemSettingLayout22, ItemSettingLayout2 itemSettingLayout23, ItemSettingLayout2 itemSettingLayout24, ItemSettingLayout2 itemSettingLayout25, ItemSettingLayout2 itemSettingLayout26, ItemSettingLayout2 itemSettingLayout27, ItemSettingLayout2 itemSettingLayout28, ItemSettingLayout2 itemSettingLayout29, RecyclerView recyclerView, TextViewPlus textViewPlus) {
        super(obj, view, i11);
        this.f38183a = itemSettingLayout2;
        this.f38184b = itemSettingLayout22;
        this.f38185c = itemSettingLayout23;
        this.f38186d = itemSettingLayout24;
        this.f38187e = itemSettingLayout25;
        this.f38188f = itemSettingLayout26;
        this.f38189g = itemSettingLayout27;
        this.f38190i = itemSettingLayout28;
        this.f38191k = itemSettingLayout29;
        this.f38192o = recyclerView;
        this.f38193p = textViewPlus;
    }
}
