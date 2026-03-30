package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusView;
import com.tplink.iot.widget.LowBatteryView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.refreshlayout.TPSmartRefreshLayout;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutSensorDetailContentExtBindingImpl extends LayoutSensorDetailContentExtBinding {

    @Nullable
    private static final SparseIntArray A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f38089z = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    private final FrameLayout f38090x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f38091y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.cv_filter_tips, 3);
        sparseIntArray.put(R.id.tv_filter_tips, 4);
        sparseIntArray.put(R.id.fl_device_image, 5);
        sparseIntArray.put(R.id.iv_device_image_bg, 6);
        sparseIntArray.put(R.id.iv_device_image, 7);
        sparseIntArray.put(R.id.low_Battery_view, 8);
        sparseIntArray.put(R.id.tv_water_leak_detected, 9);
        sparseIntArray.put(R.id.firmware_error_status_view, 10);
        sparseIntArray.put(R.id.rl_log_control, 11);
        sparseIntArray.put(R.id.tv_log_title, 12);
        sparseIntArray.put(R.id.tv_no_events, 13);
        sparseIntArray.put(R.id.refresh_layout, 14);
        sparseIntArray.put(R.id.rv_trigger_logs, 15);
    }

    public LayoutSensorDetailContentExtBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 16, f38089z, A));
    }

    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f38088w = onClickListener;
        synchronized (this) {
            this.f38091y |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f38091y;
            this.f38091y = 0L;
        }
        View.OnClickListener onClickListener = this.f38088w;
        if ((j11 & 3) != 0) {
            this.f38073a.setOnClickListener(onClickListener);
            this.f38079g.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f38091y != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f38091y = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 != i11) {
            return false;
        }
        d((View.OnClickListener) obj);
        return true;
    }

    private LayoutSensorDetailContentExtBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (CardView) objArr[1], (CardView) objArr[3], (FirmwareErrorStatusView) objArr[10], (FrameLayout) objArr[5], (ImageView) objArr[7], (ImageView) objArr[6], (ImageView) objArr[2], (LowBatteryView) objArr[8], (TPSmartRefreshLayout) objArr[14], (RelativeLayout) objArr[11], (RecyclerView) objArr[15], (TextView) objArr[4], (TextView) objArr[12], (TextView) objArr[13], (TextView) objArr[9]);
        this.f38091y = -1L;
        this.f38073a.setTag(null);
        this.f38079g.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f38090x = frameLayout;
        frameLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
