package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityIotDeviceInfoBindingImpl extends ActivityIotDeviceInfoBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27192o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27193p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final LinearLayout f27194i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f27195k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27193p = sparseIntArray;
        sparseIntArray.put(R.id.item_timezone, 1);
        sparseIntArray.put(R.id.item_wifi_network, 2);
        sparseIntArray.put(R.id.item_model, 3);
        sparseIntArray.put(R.id.item_ip_address, 4);
        sparseIntArray.put(R.id.item_mac_address, 5);
        sparseIntArray.put(R.id.item_hardware, 6);
        sparseIntArray.put(R.id.item_fw_version, 7);
    }

    public ActivityIotDeviceInfoBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f27192o, f27193p));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f27195k = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f27195k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27195k = 1L;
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

    private ActivityIotDeviceInfoBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ItemSettingLayout) objArr[7], (ItemSettingLayout) objArr[6], (ItemSettingLayout) objArr[4], (ItemSettingLayout) objArr[5], (ItemSettingLayout) objArr[3], (ItemSettingLayout) objArr[1], (ItemSettingLayout) objArr[2]);
        this.f27195k = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f27194i = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
