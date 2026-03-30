package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.setting.batterycamalarm.BatteryCamAlarmSettingsViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityBatteryCamAlarmTypeSettingBindingImpl extends ActivityBatteryCamAlarmTypeSettingBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f25924r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f25925s;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f25926o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final LinearLayout f25927p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f25928q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f25925s = sparseIntArray;
        sparseIntArray.put(R.id.bat_cam_alarm_duration_setting_sound_check, 6);
        sparseIntArray.put(R.id.bat_cam_alarm_duration_setting_light_check, 7);
        sparseIntArray.put(R.id.bat_cam_alarm_duration_setting_both_check, 8);
    }

    public ActivityBatteryCamAlarmTypeSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f25924r, f25925s));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25928q |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityBatteryCamAlarmTypeSettingBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f25923k = onClickListener;
        synchronized (this) {
            this.f25928q |= 2;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityBatteryCamAlarmTypeSettingBinding
    public void e(@Nullable BatteryCamAlarmSettingsViewModel batteryCamAlarmSettingsViewModel) {
        this.f25922i = batteryCamAlarmSettingsViewModel;
        synchronized (this) {
            this.f25928q |= 4;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f25928q;
            this.f25928q = 0L;
        }
        View.OnClickListener onClickListener = this.f25923k;
        BatteryCamAlarmSettingsViewModel batteryCamAlarmSettingsViewModel = this.f25922i;
        long j12 = 10 & j11;
        long j13 = j11 & 13;
        if (j13 != 0) {
            ObservableBoolean observableBoolean = batteryCamAlarmSettingsViewModel != null ? batteryCamAlarmSettingsViewModel.f60765f : null;
            updateRegistration(0, observableBoolean);
            zSafeUnbox = ViewDataBinding.safeUnbox(Boolean.valueOf(observableBoolean != null ? observableBoolean.get() : false));
        }
        if (j12 != 0) {
            this.f25915a.setOnClickListener(onClickListener);
            this.f25917c.setOnClickListener(onClickListener);
            this.f25919e.setOnClickListener(onClickListener);
        }
        if (j13 != 0) {
            b.V(this.f25921g, Boolean.valueOf(zSafeUnbox));
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f25928q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f25928q = 8L;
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

    private ActivityBatteryCamAlarmTypeSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (RelativeLayout) objArr[4], (ImageView) objArr[8], (RelativeLayout) objArr[3], (ImageView) objArr[7], (RelativeLayout) objArr[2], (ImageView) objArr[6], (CameraLoadingView) objArr[5]);
        this.f25928q = -1L;
        this.f25915a.setTag(null);
        this.f25917c.setTag(null);
        this.f25919e.setTag(null);
        this.f25921g.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f25926o = relativeLayout;
        relativeLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.f25927p = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
