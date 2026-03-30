package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.wifiswitch.viewmodel.WiFiSwitchSettingsViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.FadeOnOffSeekBar;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityWifiSwitchLightSetDurationBindingImpl extends ActivityWifiSwitchLightSetDurationBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30722p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30723q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final LinearLayout f30724k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f30725o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f30723q = sparseIntArray;
        sparseIntArray.put(R.id.tv_hint, 1);
        sparseIntArray.put(R.id.rg_duration_set, 2);
        sparseIntArray.put(R.id.instant_rb, 3);
        sparseIntArray.put(R.id.duration_rb, 4);
        sparseIntArray.put(R.id.tv_duration_seekbar, 5);
        sparseIntArray.put(R.id.tv_duration_sec, 6);
        sparseIntArray.put(R.id.fade_on_off_seek_bar, 7);
    }

    public ActivityWifiSwitchLightSetDurationBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f30722p, f30723q));
    }

    public void d(@Nullable WiFiSwitchSettingsViewModel wiFiSwitchSettingsViewModel) {
        this.f30721i = wiFiSwitchSettingsViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f30725o = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30725o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30725o = 2L;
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

    private ActivityWifiSwitchLightSetDurationBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TPRadioButton) objArr[4], (FadeOnOffSeekBar) objArr[7], (TPRadioButton) objArr[3], (RadioGroup) objArr[2], (TextView) objArr[6], (LinearLayout) objArr[5], (TextView) objArr[1]);
        this.f30725o = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f30724k = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
