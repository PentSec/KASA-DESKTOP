package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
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
import com.airbnb.lottie.LottieAnimationView;
import com.tplink.iot.viewmodel.ipcamera.setting.batterycamalarm.BatteryCamAlarmSettingsViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityBatteryCamAlarmSirenSettingBindingImpl extends ActivityBatteryCamAlarmSirenSettingBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts Y = null;

    @Nullable
    private static final SparseIntArray Z;

    @NonNull
    private final RelativeLayout Q;

    @NonNull
    private final LinearLayout W;
    private long X;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Z = sparseIntArray;
        sparseIntArray.put(R.id.text_percents, 9);
        sparseIntArray.put(R.id.percent_10, 10);
        sparseIntArray.put(R.id.percent_30, 11);
        sparseIntArray.put(R.id.percent_50, 12);
        sparseIntArray.put(R.id.seekbar_sound_volume_percent, 13);
        sparseIntArray.put(R.id.rl_bat_cam_alarm_siren, 14);
        sparseIntArray.put(R.id.iv_siren_play, 15);
        sparseIntArray.put(R.id.lav_siren_play_anim, 16);
        sparseIntArray.put(R.id.bat_cam_alarm_siren_check, 17);
        sparseIntArray.put(R.id.rl_bat_cam_alarm_tone, 18);
        sparseIntArray.put(R.id.iv_tone_play, 19);
        sparseIntArray.put(R.id.lav_tone_play_anim, 20);
        sparseIntArray.put(R.id.bat_cam_alarm_tone_check, 21);
        sparseIntArray.put(R.id.rl_bat_cam_alarm_dog, 22);
        sparseIntArray.put(R.id.iv_dog_play, 23);
        sparseIntArray.put(R.id.lav_dog_play_anim, 24);
        sparseIntArray.put(R.id.bat_cam_alarm_siren_dog_check, 25);
    }

    public ActivityBatteryCamAlarmSirenSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 26, Y, Z));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.X |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityBatteryCamAlarmSirenSettingBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.P = onClickListener;
        synchronized (this) {
            this.X |= 2;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityBatteryCamAlarmSirenSettingBinding
    public void e(@Nullable BatteryCamAlarmSettingsViewModel batteryCamAlarmSettingsViewModel) {
        this.M = batteryCamAlarmSettingsViewModel;
        synchronized (this) {
            this.X |= 4;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.X;
            this.X = 0L;
        }
        View.OnClickListener onClickListener = this.P;
        BatteryCamAlarmSettingsViewModel batteryCamAlarmSettingsViewModel = this.M;
        long j12 = 10 & j11;
        long j13 = j11 & 13;
        if (j13 != 0) {
            ObservableBoolean observableBoolean = batteryCamAlarmSettingsViewModel != null ? batteryCamAlarmSettingsViewModel.f60765f : null;
            updateRegistration(0, observableBoolean);
            zSafeUnbox = ViewDataBinding.safeUnbox(Boolean.valueOf(observableBoolean != null ? observableBoolean.get() : false));
        }
        if (j12 != 0) {
            this.f25896a.setOnClickListener(onClickListener);
            this.f25897b.setOnClickListener(onClickListener);
            this.f25900e.setOnClickListener(onClickListener);
            this.f25901f.setOnClickListener(onClickListener);
            this.f25902g.setOnClickListener(onClickListener);
            this.f25904k.setOnClickListener(onClickListener);
        }
        if (j13 != 0) {
            b.V(this.f25911w, Boolean.valueOf(zSafeUnbox));
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.X != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.X = 8L;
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

    private ActivityBatteryCamAlarmSirenSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (FrameLayout) objArr[6], (FrameLayout) objArr[2], (ImageView) objArr[17], (ImageView) objArr[25], (FrameLayout) objArr[7], (FrameLayout) objArr[3], (FrameLayout) objArr[4], (ImageView) objArr[21], (FrameLayout) objArr[5], (ImageView) objArr[23], (ImageView) objArr[15], (ImageView) objArr[19], (LottieAnimationView) objArr[24], (LottieAnimationView) objArr[16], (LottieAnimationView) objArr[20], (CameraLoadingView) objArr[8], (TextView) objArr[10], (TextView) objArr[11], (TextView) objArr[12], (RelativeLayout) objArr[22], (RelativeLayout) objArr[14], (RelativeLayout) objArr[18], (SeekBar) objArr[13], (RelativeLayout) objArr[9]);
        this.X = -1L;
        this.f25896a.setTag(null);
        this.f25897b.setTag(null);
        this.f25900e.setTag(null);
        this.f25901f.setTag(null);
        this.f25902g.setTag(null);
        this.f25904k.setTag(null);
        this.f25911w.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.Q = relativeLayout;
        relativeLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.W = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
