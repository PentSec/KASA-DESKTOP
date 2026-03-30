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
public class ActivityTapoBaseIotDeviceInfoBindingImpl extends ActivityTapoBaseIotDeviceInfoBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts B = null;

    @Nullable
    private static final SparseIntArray H;
    private long A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    private final LinearLayout f30040z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.item_model, 1);
        sparseIntArray.put(R.id.item_timezone, 2);
        sparseIntArray.put(R.id.item_wifi_network, 3);
        sparseIntArray.put(R.id.item_wifi_signal, 4);
        sparseIntArray.put(R.id.item_ip_address, 5);
        sparseIntArray.put(R.id.item_mac_address, 6);
        sparseIntArray.put(R.id.item_matter, 7);
        sparseIntArray.put(R.id.item_homekit, 8);
        sparseIntArray.put(R.id.item_hardware, 9);
        sparseIntArray.put(R.id.item_fw_version, 10);
        sparseIntArray.put(R.id.item_switch_button, 11);
        sparseIntArray.put(R.id.item_signal_strength, 12);
        sparseIntArray.put(R.id.tv_signal_strength_title, 13);
        sparseIntArray.put(R.id.iv_signal_strength_help, 14);
        sparseIntArray.put(R.id.tv_signal_strength, 15);
        sparseIntArray.put(R.id.divider, 16);
        sparseIntArray.put(R.id.item_signal_interference, 17);
        sparseIntArray.put(R.id.divide_line, 18);
    }

    public ActivityTapoBaseIotDeviceInfoBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 19, B, H));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.A = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.A != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.A = 1L;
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

    private ActivityTapoBaseIotDeviceInfoBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[18], (View) objArr[16], (ItemSettingLayout2) objArr[10], (ItemSettingLayout2) objArr[9], (ItemSettingLayout2) objArr[8], (ItemSettingLayout2) objArr[5], (ItemSettingLayout2) objArr[6], (ItemSettingLayout2) objArr[7], (ItemSettingLayout2) objArr[1], (ItemSettingLayout2) objArr[17], (ConstraintLayout) objArr[12], (ImageView) objArr[11], (ItemSettingLayout2) objArr[2], (ItemSettingLayout2) objArr[3], (ItemSettingLayout2) objArr[4], (ImageView) objArr[14], (TextViewPlus) objArr[15], (TextViewPlus) objArr[13]);
        this.A = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f30040z = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
