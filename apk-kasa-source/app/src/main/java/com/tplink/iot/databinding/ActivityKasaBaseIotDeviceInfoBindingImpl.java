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
public class ActivityKasaBaseIotDeviceInfoBindingImpl extends ActivityKasaBaseIotDeviceInfoBinding {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27266y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27267z;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    private final LinearLayout f27268w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f27269x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27267z = sparseIntArray;
        sparseIntArray.put(R.id.item_switch_button, 1);
        sparseIntArray.put(R.id.item_timezone, 2);
        sparseIntArray.put(R.id.item_wifi_network, 3);
        sparseIntArray.put(R.id.item_model, 4);
        sparseIntArray.put(R.id.item_ip_address, 5);
        sparseIntArray.put(R.id.item_mac_address, 6);
        sparseIntArray.put(R.id.item_signal_strength, 7);
        sparseIntArray.put(R.id.tv_signal_strength_title, 8);
        sparseIntArray.put(R.id.iv_signal_strength_help, 9);
        sparseIntArray.put(R.id.tv_signal_strength, 10);
        sparseIntArray.put(R.id.divider, 11);
        sparseIntArray.put(R.id.item_signal_interference, 12);
        sparseIntArray.put(R.id.divide_line, 13);
        sparseIntArray.put(R.id.item_hardware, 14);
        sparseIntArray.put(R.id.item_fw_version, 15);
    }

    public ActivityKasaBaseIotDeviceInfoBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 16, f27266y, f27267z));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f27269x = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f27269x != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27269x = 1L;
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

    private ActivityKasaBaseIotDeviceInfoBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[13], (View) objArr[11], (ItemSettingLayout2) objArr[15], (ItemSettingLayout2) objArr[14], (ItemSettingLayout2) objArr[5], (ItemSettingLayout2) objArr[6], (ItemSettingLayout2) objArr[4], (ItemSettingLayout2) objArr[12], (ConstraintLayout) objArr[7], (ImageView) objArr[1], (ItemSettingLayout2) objArr[2], (ItemSettingLayout2) objArr[3], (ImageView) objArr[9], (TextViewPlus) objArr[10], (TextViewPlus) objArr[8]);
        this.f27269x = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f27268w = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
