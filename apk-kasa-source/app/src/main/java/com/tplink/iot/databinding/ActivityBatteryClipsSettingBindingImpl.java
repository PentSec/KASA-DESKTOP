package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.setting.batterycamclips.BatteryClipsSettingsViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityBatteryClipsSettingBindingImpl extends ActivityBatteryClipsSettingBinding {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f25943y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f25944z;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f25945v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    private final LinearLayout f25946w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f25947x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f25944z = sparseIntArray;
        sparseIntArray.put(R.id.img_more_power_save_mode, 5);
        sparseIntArray.put(R.id.tv_current_retrigger_time, 6);
        sparseIntArray.put(R.id.seekbar_retrigger, 7);
        sparseIntArray.put(R.id.tv_current_record_buffer, 8);
        sparseIntArray.put(R.id.seekbar_record_buffer, 9);
        sparseIntArray.put(R.id.nv_clips_length_config_title, 10);
        sparseIntArray.put(R.id.iv_nv_battery_setting_config, 11);
        sparseIntArray.put(R.id.npv_duration_sec, 12);
        sparseIntArray.put(R.id.tv_description, 13);
    }

    public ActivityBatteryClipsSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 14, f25943y, f25944z));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25947x |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityBatteryClipsSettingBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f25942s = onClickListener;
        synchronized (this) {
            this.f25947x |= 2;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityBatteryClipsSettingBinding
    public void e(@Nullable BatteryClipsSettingsViewModel batteryClipsSettingsViewModel) {
        this.f25941r = batteryClipsSettingsViewModel;
        synchronized (this) {
            this.f25947x |= 4;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f25947x;
            this.f25947x = 0L;
        }
        View.OnClickListener onClickListener = this.f25942s;
        BatteryClipsSettingsViewModel batteryClipsSettingsViewModel = this.f25941r;
        long j12 = 10 & j11;
        long j13 = j11 & 13;
        if (j13 != 0) {
            ObservableBoolean observableBoolean = batteryClipsSettingsViewModel != null ? batteryClipsSettingsViewModel.f60827e : null;
            updateRegistration(0, observableBoolean);
            zSafeUnbox = ViewDataBinding.safeUnbox(Boolean.valueOf(observableBoolean != null ? observableBoolean.get() : false));
        }
        if (j13 != 0) {
            b.V(this.f25931c, Boolean.valueOf(zSafeUnbox));
        }
        if (j12 != 0) {
            this.f25933e.setOnClickListener(onClickListener);
            this.f25935g.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f25947x != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f25947x = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return f((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((BatteryClipsSettingsViewModel) obj);
        }
        return true;
    }

    private ActivityBatteryClipsSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (ImageView) objArr[5], (TextView) objArr[11], (CameraLoadingView) objArr[4], (NumberPickerView) objArr[12], (RelativeLayout) objArr[3], (TextView) objArr[10], (RelativeLayout) objArr[2], (SeekBar) objArr[9], (SeekBar) objArr[7], (TextView) objArr[8], (TextView) objArr[6], (TextView) objArr[13]);
        this.f25947x = -1L;
        this.f25931c.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f25945v = relativeLayout;
        relativeLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.f25946w = linearLayout;
        linearLayout.setTag(null);
        this.f25933e.setTag(null);
        this.f25935g.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
