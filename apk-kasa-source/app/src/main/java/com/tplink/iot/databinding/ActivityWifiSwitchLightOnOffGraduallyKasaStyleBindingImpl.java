package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.devices.wifiswitch.viewmodel.WiFiSwitchSettingsViewModel;
import com.tplink.iot.widget.trv.ItemSettingLayout2;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityWifiSwitchLightOnOffGraduallyKasaStyleBindingImpl extends ActivityWifiSwitchLightOnOffGraduallyKasaStyleBinding {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30710g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30711i = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final LinearLayout f30712e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f30713f;

    public ActivityWifiSwitchLightOnOffGraduallyKasaStyleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f30710g, f30711i));
    }

    @Override // com.tplink.iot.databinding.ActivityWifiSwitchLightOnOffGraduallyKasaStyleBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f30708c = onClickListener;
        synchronized (this) {
            this.f30713f |= 2;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityWifiSwitchLightOnOffGraduallyKasaStyleBinding
    public void e(@Nullable WiFiSwitchSettingsViewModel wiFiSwitchSettingsViewModel) {
        this.f30709d = wiFiSwitchSettingsViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f30713f;
            this.f30713f = 0L;
        }
        View.OnClickListener onClickListener = this.f30708c;
        if ((j11 & 6) != 0) {
            this.f30706a.setOnClickListener(onClickListener);
            this.f30707b.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30713f != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30713f = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (227 == i11) {
            e((WiFiSwitchSettingsViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            d((View.OnClickListener) obj);
        }
        return true;
    }

    private ActivityWifiSwitchLightOnOffGraduallyKasaStyleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ItemSettingLayout2) objArr[2], (ItemSettingLayout2) objArr[1]);
        this.f30713f = -1L;
        this.f30706a.setTag(null);
        this.f30707b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f30712e = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
