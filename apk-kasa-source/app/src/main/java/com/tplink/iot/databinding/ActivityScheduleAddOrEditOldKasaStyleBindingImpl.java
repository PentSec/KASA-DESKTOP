package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.features.device.schedule.builder.ui.timepicker.TimePickerSlidingPanelTapoStyle;
import com.tplink.iot.devices.lightstrip.widget.LightingEffectPresetStatusView;
import com.tplink.iot.devices.switches.widget.FanSpeedLevelView;
import com.tplink.iot.widget.trv.TemperatureSeekBarLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.BulbBrightnessView;
import com.tplink.libbaseui.base.widget.BulbBrightnessView2;
import com.tplink.libbaseui.base.widget.WeekdayPickerView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityScheduleAddOrEditOldKasaStyleBindingImpl extends ActivityScheduleAddOrEditOldKasaStyleBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts Q = null;

    @Nullable
    private static final SparseIntArray W;

    @NonNull
    private final LinearLayout M;
    private long P;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        W = sparseIntArray;
        sparseIntArray.put(R.id.rg_turn_radio, 2);
        sparseIntArray.put(R.id.turn_off_rb, 3);
        sparseIntArray.put(R.id.divider_rb_off_above, 4);
        sparseIntArray.put(R.id.turn_on_rb, 5);
        sparseIntArray.put(R.id.fl_desire, 6);
        sparseIntArray.put(R.id.brightness_setting_view, 7);
        sparseIntArray.put(R.id.temperature_seekbar_layout, 8);
        sparseIntArray.put(R.id.brightness_setting_kasa_view, 9);
        sparseIntArray.put(R.id.lighting_effect_preset_view, 10);
        sparseIntArray.put(R.id.speed_level_rb, 11);
        sparseIntArray.put(R.id.fan_speed_level_view, 12);
        sparseIntArray.put(R.id.divider_speed, 13);
        sparseIntArray.put(R.id.sleep_mode_rb, 14);
        sparseIntArray.put(R.id.divider_sleep, 15);
        sparseIntArray.put(R.id.item_light_settings, 16);
        sparseIntArray.put(R.id.tv_light_settings_title, 17);
        sparseIntArray.put(R.id.right_arrow, 18);
        sparseIntArray.put(R.id.selected_time_option_display, 19);
        sparseIntArray.put(R.id.selected_time_display, 20);
        sparseIntArray.put(R.id.weekday_picker_view, 21);
        sparseIntArray.put(R.id.btn_delete, 22);
        sparseIntArray.put(R.id.iv_delete_loading, 23);
        sparseIntArray.put(R.id.view_delete_cover, 24);
    }

    public ActivityScheduleAddOrEditOldKasaStyleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 25, Q, W));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.P = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.P != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.P = 1L;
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

    private ActivityScheduleAddOrEditOldKasaStyleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (BulbBrightnessView2) objArr[9], (BulbBrightnessView) objArr[7], (Button) objArr[22], (View) objArr[4], (View) objArr[15], (View) objArr[13], (FanSpeedLevelView) objArr[12], (FrameLayout) objArr[6], (LinearLayout) objArr[16], (ImageView) objArr[23], (LightingEffectPresetStatusView) objArr[10], (RadioGroup) objArr[2], (ImageView) objArr[18], (TextView) objArr[20], (TextView) objArr[19], (RadioButton) objArr[14], (RadioButton) objArr[11], (TemperatureSeekBarLayout) objArr[8], (TimePickerSlidingPanelTapoStyle) objArr[1], (RadioButton) objArr[3], (RadioButton) objArr[5], (TextView) objArr[17], (View) objArr[24], (WeekdayPickerView) objArr[21]);
        this.P = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.M = linearLayout;
        linearLayout.setTag(null);
        this.f29555z.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
