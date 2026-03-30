package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.iothub.viewmodel.HubDetailViewModel;
import com.tplink.iot.widget.viewgroup.MultiFeaturesGridView;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutHubDetailBottomExtBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f37224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final MultiFeaturesGridView f37225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f37226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected HubDetailViewModel f37227d;

    protected LayoutHubDetailBottomExtBinding(Object obj, View view, int i11, ItemSettingLayout itemSettingLayout, MultiFeaturesGridView multiFeaturesGridView) {
        super(obj, view, i11);
        this.f37224a = itemSettingLayout;
        this.f37225b = multiFeaturesGridView;
    }
}
