package com.tplink.iot.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.iothub.viewmodel.HubSettingsViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutHubSettingsOtherExtBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f37257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f37258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f37259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected HubSettingsViewModel f37260d;

    protected LayoutHubSettingsOtherExtBinding(Object obj, View view, int i11, ItemSettingLayout itemSettingLayout, TextView textView) {
        super(obj, view, i11);
        this.f37257a = itemSettingLayout;
        this.f37258b = textView;
    }

    @NonNull
    public static LayoutHubSettingsOtherExtBinding d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11) {
        return e(layoutInflater, viewGroup, z11, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static LayoutHubSettingsOtherExtBinding e(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11, @Nullable Object obj) {
        return (LayoutHubSettingsOtherExtBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_hub_settings_other_ext, viewGroup, z11, obj);
    }
}
