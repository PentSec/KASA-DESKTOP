package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.CheckableImageView;
import com.tplink.iot.devicefeature.autooff.CountdownRingwithGuidePointView;
import com.tplink.iot.devices.lightstrip.widget.LightingEffectPresetStatusView;
import com.tplink.iot.devices.switches.widget.FanSpeedLevelView;
import com.tplink.iot.widget.trv.TemperatureSeekBarLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.BulbBrightnessView;
import com.tplink.libbaseui.base.widget.BulbBrightnessView2;
import com.tplink.libbaseui.base.widget.InnerTimeSelectView;
import com.tplink.libtpcontrols.tprefreshablebutton.TPRefreshableButton;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityTimerKasaStyleBindingImpl extends ActivityTimerKasaStyleBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts Y = null;

    @Nullable
    private static final SparseIntArray Z;

    @NonNull
    private final LinearLayout W;
    private long X;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Z = sparseIntArray;
        sparseIntArray.put(R.id.inner_time_select_view, 1);
        sparseIntArray.put(R.id.layout_timer_active, 2);
        sparseIntArray.put(R.id.countdown_ring_view, 3);
        sparseIntArray.put(R.id.tv_remain_time, 4);
        sparseIntArray.put(R.id.rg_turn_tx, 5);
        sparseIntArray.put(R.id.device_status_tv, 6);
        sparseIntArray.put(R.id.icon_preset, 7);
        sparseIntArray.put(R.id.target_status_tv, 8);
        sparseIntArray.put(R.id.rg_turn_radio, 9);
        sparseIntArray.put(R.id.turn_on_rb, 10);
        sparseIntArray.put(R.id.fl_desire, 11);
        sparseIntArray.put(R.id.brightness_setting_view, 12);
        sparseIntArray.put(R.id.brightness_setting_kasa_view, 13);
        sparseIntArray.put(R.id.lighting_effect_preset_view, 14);
        sparseIntArray.put(R.id.temperature_seekbar_layout, 15);
        sparseIntArray.put(R.id.divider_rb_on, 16);
        sparseIntArray.put(R.id.turn_off_rb, 17);
        sparseIntArray.put(R.id.divider_speed, 18);
        sparseIntArray.put(R.id.speed_level_rb, 19);
        sparseIntArray.put(R.id.fan_speed_level_view, 20);
        sparseIntArray.put(R.id.divider_sleep, 21);
        sparseIntArray.put(R.id.sleep_mode_rb, 22);
        sparseIntArray.put(R.id.item_light_settings, 23);
        sparseIntArray.put(R.id.tv_light_settings_title, 24);
        sparseIntArray.put(R.id.right_arrow, 25);
        sparseIntArray.put(R.id.btn_start, 26);
        sparseIntArray.put(R.id.btn_stop, 27);
    }

    public ActivityTimerKasaStyleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 28, Y, Z));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.X = 0L;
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
            this.X = 1L;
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

    private ActivityTimerKasaStyleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (BulbBrightnessView2) objArr[13], (BulbBrightnessView) objArr[12], (TPRefreshableButton) objArr[26], (Button) objArr[27], (CountdownRingwithGuidePointView) objArr[3], (TextView) objArr[6], (View) objArr[16], (View) objArr[21], (View) objArr[18], (FanSpeedLevelView) objArr[20], (FrameLayout) objArr[11], (CheckableImageView) objArr[7], (InnerTimeSelectView) objArr[1], (LinearLayout) objArr[23], (RelativeLayout) objArr[2], (LightingEffectPresetStatusView) objArr[14], (RadioGroup) objArr[9], (LinearLayout) objArr[5], (ImageView) objArr[25], (RadioButton) objArr[22], (RadioButton) objArr[19], (TextView) objArr[8], (TemperatureSeekBarLayout) objArr[15], (RadioButton) objArr[17], (RadioButton) objArr[10], (TextView) objArr[24], (TextView) objArr[4]);
        this.X = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.W = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
