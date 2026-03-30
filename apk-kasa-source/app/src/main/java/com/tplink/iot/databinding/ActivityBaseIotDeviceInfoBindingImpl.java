package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.devicecommon.viewmodel.IoTDeviceInfoCommonViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityBaseIotDeviceInfoBindingImpl extends ActivityBaseIotDeviceInfoBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts B = null;

    @Nullable
    private static final SparseIntArray H;
    private long A;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    private final LinearLayout f25782y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    private final CameraLoadingView f25783z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.item_switch_button, 2);
        sparseIntArray.put(R.id.item_timezone, 3);
        sparseIntArray.put(R.id.item_wifi_network, 4);
        sparseIntArray.put(R.id.item_model, 5);
        sparseIntArray.put(R.id.item_ip_address, 6);
        sparseIntArray.put(R.id.item_mac_address, 7);
        sparseIntArray.put(R.id.item_connect_type, 8);
        sparseIntArray.put(R.id.item_signal_strength, 9);
        sparseIntArray.put(R.id.tv_signal_strength_title, 10);
        sparseIntArray.put(R.id.iv_signal_strength_help, 11);
        sparseIntArray.put(R.id.tv_signal_strength, 12);
        sparseIntArray.put(R.id.divider, 13);
        sparseIntArray.put(R.id.item_signal_interference, 14);
        sparseIntArray.put(R.id.divide_line, 15);
        sparseIntArray.put(R.id.item_hardware, 16);
        sparseIntArray.put(R.id.item_fw_version, 17);
    }

    public ActivityBaseIotDeviceInfoBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 18, B, H));
    }

    private boolean e(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityBaseIotDeviceInfoBinding
    public void d(@Nullable IoTDeviceInfoCommonViewModel ioTDeviceInfoCommonViewModel) {
        this.f25781x = ioTDeviceInfoCommonViewModel;
        synchronized (this) {
            this.A |= 2;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.A;
            this.A = 0L;
        }
        IoTDeviceInfoCommonViewModel ioTDeviceInfoCommonViewModel = this.f25781x;
        long j12 = j11 & 7;
        boolean z11 = false;
        if (j12 != 0) {
            ObservableBoolean isLoading = ioTDeviceInfoCommonViewModel != null ? ioTDeviceInfoCommonViewModel.getIsLoading() : null;
            updateRegistration(0, isLoading);
            if (isLoading != null) {
                z11 = isLoading.get();
            }
        }
        if (j12 != 0) {
            b.V(this.f25783z, Boolean.valueOf(z11));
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
            this.A = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return e((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (221 != i11) {
            return false;
        }
        d((IoTDeviceInfoCommonViewModel) obj);
        return true;
    }

    private ActivityBaseIotDeviceInfoBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (View) objArr[15], (View) objArr[13], (ItemSettingLayout) objArr[8], (ItemSettingLayout) objArr[17], (ItemSettingLayout) objArr[16], (ItemSettingLayout) objArr[6], (ItemSettingLayout) objArr[7], (ItemSettingLayout) objArr[5], (ItemSettingLayout) objArr[14], (ConstraintLayout) objArr[9], (ImageView) objArr[2], (ItemSettingLayout) objArr[3], (ItemSettingLayout) objArr[4], (ImageView) objArr[11], (TextView) objArr[12], (TextView) objArr[10]);
        this.A = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f25782y = linearLayout;
        linearLayout.setTag(null);
        CameraLoadingView cameraLoadingView = (CameraLoadingView) objArr[1];
        this.f25783z = cameraLoadingView;
        cameraLoadingView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
