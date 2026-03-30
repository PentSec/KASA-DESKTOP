package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.setting.batterycamalarm.BatteryCamAlarmSettingsViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityBatteryCamAlarmDurationSettingBindingImpl extends ActivityBatteryCamAlarmDurationSettingBinding {

    @Nullable
    private static final SparseIntArray A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f25861z = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f25862w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    private final LinearLayout f25863x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f25864y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.tv_five_sec, 7);
        sparseIntArray.put(R.id.bat_cam_alarm_duration_setting_five_sec_check, 8);
        sparseIntArray.put(R.id.tv_ten_sec, 9);
        sparseIntArray.put(R.id.bat_cam_alarm_duration_setting_ten_sec_check, 10);
        sparseIntArray.put(R.id.tv_thirty_sec, 11);
        sparseIntArray.put(R.id.bat_cam_alarm_duration_setting_thirty_sec_check, 12);
        sparseIntArray.put(R.id.bat_cam_alarm_duration_setting_custom_check, 13);
        sparseIntArray.put(R.id.npv_duration_sec, 14);
    }

    public ActivityBatteryCamAlarmDurationSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 15, f25861z, A));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25864y |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityBatteryCamAlarmDurationSettingBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f25860v = onClickListener;
        synchronized (this) {
            this.f25864y |= 2;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityBatteryCamAlarmDurationSettingBinding
    public void e(@Nullable BatteryCamAlarmSettingsViewModel batteryCamAlarmSettingsViewModel) {
        this.f25859s = batteryCamAlarmSettingsViewModel;
        synchronized (this) {
            this.f25864y |= 4;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f25864y;
            this.f25864y = 0L;
        }
        View.OnClickListener onClickListener = this.f25860v;
        BatteryCamAlarmSettingsViewModel batteryCamAlarmSettingsViewModel = this.f25859s;
        long j12 = 10 & j11;
        long j13 = j11 & 13;
        if (j13 != 0) {
            ObservableBoolean observableBoolean = batteryCamAlarmSettingsViewModel != null ? batteryCamAlarmSettingsViewModel.f60765f : null;
            updateRegistration(0, observableBoolean);
            zSafeUnbox = ViewDataBinding.safeUnbox(Boolean.valueOf(observableBoolean != null ? observableBoolean.get() : false));
        }
        if (j12 != 0) {
            this.f25846a.setOnClickListener(onClickListener);
            this.f25848c.setOnClickListener(onClickListener);
            this.f25850e.setOnClickListener(onClickListener);
            this.f25852g.setOnClickListener(onClickListener);
        }
        if (j13 != 0) {
            b.V(this.f25854k, Boolean.valueOf(zSafeUnbox));
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f25864y != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f25864y = 8L;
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
            e((BatteryCamAlarmSettingsViewModel) obj);
        }
        return true;
    }

    private ActivityBatteryCamAlarmDurationSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (RelativeLayout) objArr[5], (ImageView) objArr[13], (RelativeLayout) objArr[2], (ImageView) objArr[8], (RelativeLayout) objArr[3], (ImageView) objArr[10], (RelativeLayout) objArr[4], (ImageView) objArr[12], (CameraLoadingView) objArr[6], (NumberPickerView) objArr[14], (TextView) objArr[7], (TextView) objArr[9], (TextView) objArr[11]);
        this.f25864y = -1L;
        this.f25846a.setTag(null);
        this.f25848c.setTag(null);
        this.f25850e.setTag(null);
        this.f25852g.setTag(null);
        this.f25854k.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f25862w = relativeLayout;
        relativeLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.f25863x = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
