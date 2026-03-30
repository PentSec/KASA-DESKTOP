package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.wifiswitch.viewmodel.WiFiSwitchSettingsViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityWifiSwitchLightOnOffGraduallyBindingImpl extends ActivityWifiSwitchLightOnOffGraduallyBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30702q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30703r;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final LinearLayout f30704o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f30705p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f30703r = sparseIntArray;
        sparseIntArray.put(R.id.rl_light_on_gradually, 1);
        sparseIntArray.put(R.id.switch_light_on_gradually, 2);
        sparseIntArray.put(R.id.rl_light_on_duration, 3);
        sparseIntArray.put(R.id.tv_light_on_duration, 4);
        sparseIntArray.put(R.id.rl_light_off_gradually, 5);
        sparseIntArray.put(R.id.switch_light_off_gradually, 6);
        sparseIntArray.put(R.id.rl_light_off_duration, 7);
        sparseIntArray.put(R.id.tv_light_off_duration, 8);
    }

    public ActivityWifiSwitchLightOnOffGraduallyBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f30702q, f30703r));
    }

    public void d(@Nullable WiFiSwitchSettingsViewModel wiFiSwitchSettingsViewModel) {
        this.f30701k = wiFiSwitchSettingsViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f30705p = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30705p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30705p = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (227 != i11) {
            return false;
        }
        d((WiFiSwitchSettingsViewModel) obj);
        return true;
    }

    private ActivityWifiSwitchLightOnOffGraduallyBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RelativeLayout) objArr[7], (RelativeLayout) objArr[5], (RelativeLayout) objArr[3], (RelativeLayout) objArr[1], (TPSwitchCompat) objArr[6], (TPSwitchCompat) objArr[2], (TextView) objArr[8], (TextView) objArr[4]);
        this.f30705p = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f30704o = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
