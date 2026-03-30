package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.features.device.schedule.builder.ui.timepicker.TimePickerSlidingPanelTapoStyle;
import com.tplink.iot.devices.lightstrip.widget.LightingEffectPresetStatusView;
import com.tplink.iot.widget.trv.TemperatureSeekBarLayout;
import com.tplink.libbaseui.base.widget.BulbBrightnessView;
import com.tplink.libbaseui.base.widget.BulbBrightnessView2;
import com.tplink.libbaseui.base.widget.WeekdayPickerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityScheduleAddOrEditKasaStyleBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final BulbBrightnessView2 f29518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final BulbBrightnessView f29519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Button f29520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final View f29521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final FrameLayout f29522e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final LinearLayout f29523f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f29524g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final LightingEffectPresetStatusView f29525i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final RadioGroup f29526k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ImageView f29527o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f29528p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f29529q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TemperatureSeekBarLayout f29530r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TimePickerSlidingPanelTapoStyle f29531s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final RadioButton f29532v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final RadioButton f29533w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f29534x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final View f29535y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final WeekdayPickerView f29536z;

    protected ActivityScheduleAddOrEditKasaStyleBinding(Object obj, View view, int i11, BulbBrightnessView2 bulbBrightnessView2, BulbBrightnessView bulbBrightnessView, Button button, View view2, FrameLayout frameLayout, LinearLayout linearLayout, ImageView imageView, LightingEffectPresetStatusView lightingEffectPresetStatusView, RadioGroup radioGroup, ImageView imageView2, TextView textView, TextView textView2, TemperatureSeekBarLayout temperatureSeekBarLayout, TimePickerSlidingPanelTapoStyle timePickerSlidingPanelTapoStyle, RadioButton radioButton, RadioButton radioButton2, TextView textView3, View view3, WeekdayPickerView weekdayPickerView) {
        super(obj, view, i11);
        this.f29518a = bulbBrightnessView2;
        this.f29519b = bulbBrightnessView;
        this.f29520c = button;
        this.f29521d = view2;
        this.f29522e = frameLayout;
        this.f29523f = linearLayout;
        this.f29524g = imageView;
        this.f29525i = lightingEffectPresetStatusView;
        this.f29526k = radioGroup;
        this.f29527o = imageView2;
        this.f29528p = textView;
        this.f29529q = textView2;
        this.f29530r = temperatureSeekBarLayout;
        this.f29531s = timePickerSlidingPanelTapoStyle;
        this.f29532v = radioButton;
        this.f29533w = radioButton2;
        this.f29534x = textView3;
        this.f29535y = view3;
        this.f29536z = weekdayPickerView;
    }
}
