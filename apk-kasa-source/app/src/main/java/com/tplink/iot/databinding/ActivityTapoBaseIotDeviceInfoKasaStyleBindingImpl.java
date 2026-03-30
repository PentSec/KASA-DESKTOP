package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.widget.trv.ItemSettingLayout2;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityTapoBaseIotDeviceInfoKasaStyleBindingImpl extends ActivityTapoBaseIotDeviceInfoKasaStyleBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts H = null;

    @Nullable
    private static final SparseIntArray I;

    @NonNull
    private final LinearLayout A;
    private long B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.item_timezone, 1);
        sparseIntArray.put(R.id.title_network_info, 2);
        sparseIntArray.put(R.id.item_wifi_network, 3);
        sparseIntArray.put(R.id.item_wifi_signal, 4);
        sparseIntArray.put(R.id.item_ip_address, 5);
        sparseIntArray.put(R.id.item_model, 6);
        sparseIntArray.put(R.id.item_matter, 7);
        sparseIntArray.put(R.id.item_homekit, 8);
        sparseIntArray.put(R.id.item_hardware, 9);
        sparseIntArray.put(R.id.item_fw_version, 10);
        sparseIntArray.put(R.id.item_mac_address, 11);
        sparseIntArray.put(R.id.item_switch_button, 12);
        sparseIntArray.put(R.id.item_signal_strength, 13);
        sparseIntArray.put(R.id.tv_signal_strength_title, 14);
        sparseIntArray.put(R.id.iv_signal_strength_help, 15);
        sparseIntArray.put(R.id.tv_signal_strength, 16);
        sparseIntArray.put(R.id.divider, 17);
        sparseIntArray.put(R.id.item_signal_interference, 18);
        sparseIntArray.put(R.id.divide_line, 19);
    }

    public ActivityTapoBaseIotDeviceInfoKasaStyleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 20, H, I));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.B = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.B != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.B = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        return true;
    }

    private ActivityTapoBaseIotDeviceInfoKasaStyleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[19], (View) objArr[17], (ItemSettingLayout2) objArr[10], (ItemSettingLayout2) objArr[9], (ItemSettingLayout2) objArr[8], (ItemSettingLayout2) objArr[5], (ItemSettingLayout2) objArr[11], (ItemSettingLayout2) objArr[7], (ItemSettingLayout2) objArr[6], (ItemSettingLayout2) objArr[18], (ConstraintLayout) objArr[13], (ImageView) objArr[12], (ItemSettingLayout2) objArr[1], (ItemSettingLayout2) objArr[3], (ItemSettingLayout2) objArr[4], (ImageView) objArr[15], (LinearLayout) objArr[2], (TextViewPlus) objArr[16], (TextViewPlus) objArr[14]);
        this.B = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.A = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
