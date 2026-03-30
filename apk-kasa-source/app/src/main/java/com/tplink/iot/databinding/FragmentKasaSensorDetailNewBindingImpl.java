package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusView;
import com.tplink.iot.widget.LowBatteryView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.refreshlayout.TPSmartRefreshLayout;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentKasaSensorDetailNewBindingImpl extends FragmentKasaSensorDetailNewBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts P = null;

    @Nullable
    private static final SparseIntArray Q;

    @NonNull
    private final ConstraintLayout L;
    private long M;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Q = sparseIntArray;
        sparseIntArray.put(R.id.pos_view, 4);
        sparseIntArray.put(R.id.cv_filter_tips, 5);
        sparseIntArray.put(R.id.tv_filter_tips, 6);
        sparseIntArray.put(R.id.ll_sensor_warning, 7);
        sparseIntArray.put(R.id.fl_device_image, 8);
        sparseIntArray.put(R.id.iv_device_image_bg, 9);
        sparseIntArray.put(R.id.iv_device_image, 10);
        sparseIntArray.put(R.id.low_Battery_view, 11);
        sparseIntArray.put(R.id.ll_water_leak_warning, 12);
        sparseIntArray.put(R.id.tv_water_leak_detected, 13);
        sparseIntArray.put(R.id.firmware_error_status_view, 14);
        sparseIntArray.put(R.id.ll_event_log, 15);
        sparseIntArray.put(R.id.rl_log_control, 16);
        sparseIntArray.put(R.id.tv_log_title, 17);
        sparseIntArray.put(R.id.tv_no_events, 18);
        sparseIntArray.put(R.id.refresh_layout, 19);
        sparseIntArray.put(R.id.rv_trigger_logs, 20);
        sparseIntArray.put(R.id.ll_smart_action, 21);
        sparseIntArray.put(R.id.tv_smart_action, 22);
    }

    public FragmentKasaSensorDetailNewBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 23, P, Q));
    }

    public void d(@Nullable View.OnClickListener onClickListener) {
        this.I = onClickListener;
        synchronized (this) {
            this.M |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.M;
            this.M = 0L;
        }
        View.OnClickListener onClickListener = this.I;
        if ((j11 & 3) != 0) {
            this.f33068a.setOnClickListener(onClickListener);
            this.f33070c.setOnClickListener(onClickListener);
            this.f33075i.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.M != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.M = 2L;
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

    private FragmentKasaSensorDetailNewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (CardView) objArr[1], (CardView) objArr[5], (CardView) objArr[3], (FirmwareErrorStatusView) objArr[14], (FrameLayout) objArr[8], (ImageView) objArr[10], (ImageView) objArr[9], (ImageView) objArr[2], (LinearLayout) objArr[15], (LinearLayout) objArr[7], (LinearLayout) objArr[21], (LinearLayout) objArr[12], (LowBatteryView) objArr[11], (View) objArr[4], (TPSmartRefreshLayout) objArr[19], (RelativeLayout) objArr[16], (RecyclerView) objArr[20], (TextView) objArr[6], (TextView) objArr[17], (TextView) objArr[18], (TextView) objArr[22], (TextView) objArr[13]);
        this.M = -1L;
        this.f33068a.setTag(null);
        this.f33070c.setTag(null);
        this.f33075i.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.L = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
