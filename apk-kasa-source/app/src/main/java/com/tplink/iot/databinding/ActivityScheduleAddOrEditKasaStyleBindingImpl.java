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
import com.tplink.iot.widget.trv.TemperatureSeekBarLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.BulbBrightnessView;
import com.tplink.libbaseui.base.widget.BulbBrightnessView2;
import com.tplink.libbaseui.base.widget.WeekdayPickerView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityScheduleAddOrEditKasaStyleBindingImpl extends ActivityScheduleAddOrEditKasaStyleBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts H = null;

    @Nullable
    private static final SparseIntArray I;

    @NonNull
    private final LinearLayout A;
    private long B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.selected_time_option_display, 2);
        sparseIntArray.put(R.id.selected_time_display, 3);
        sparseIntArray.put(R.id.rg_turn_radio, 4);
        sparseIntArray.put(R.id.turn_on_rb, 5);
        sparseIntArray.put(R.id.fl_desire, 6);
        sparseIntArray.put(R.id.brightness_setting_view, 7);
        sparseIntArray.put(R.id.temperature_seekbar_layout, 8);
        sparseIntArray.put(R.id.brightness_setting_kasa_view, 9);
        sparseIntArray.put(R.id.lighting_effect_preset_view, 10);
        sparseIntArray.put(R.id.divider_rb_off_above, 11);
        sparseIntArray.put(R.id.turn_off_rb, 12);
        sparseIntArray.put(R.id.item_light_settings, 13);
        sparseIntArray.put(R.id.tv_light_settings_title, 14);
        sparseIntArray.put(R.id.right_arrow, 15);
        sparseIntArray.put(R.id.weekday_picker_view, 16);
        sparseIntArray.put(R.id.btn_delete, 17);
        sparseIntArray.put(R.id.iv_delete_loading, 18);
        sparseIntArray.put(R.id.view_delete_cover, 19);
    }

    public ActivityScheduleAddOrEditKasaStyleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 20, H, I));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.B = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.B != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.B = 1L;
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

    private ActivityScheduleAddOrEditKasaStyleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (BulbBrightnessView2) objArr[9], (BulbBrightnessView) objArr[7], (Button) objArr[17], (View) objArr[11], (FrameLayout) objArr[6], (LinearLayout) objArr[13], (ImageView) objArr[18], (LightingEffectPresetStatusView) objArr[10], (RadioGroup) objArr[4], (ImageView) objArr[15], (TextView) objArr[3], (TextView) objArr[2], (TemperatureSeekBarLayout) objArr[8], (TimePickerSlidingPanelTapoStyle) objArr[1], (RadioButton) objArr[12], (RadioButton) objArr[5], (TextView) objArr[14], (View) objArr[19], (WeekdayPickerView) objArr[16]);
        this.B = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.A = linearLayout;
        linearLayout.setTag(null);
        this.f29531s.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
