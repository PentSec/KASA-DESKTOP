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
import com.tplink.iot.devices.switches.widget.FanSpeedLevelView;
import com.tplink.iot.widget.trv.TemperatureSeekBarLayout;
import com.tplink.libbaseui.base.widget.BulbBrightnessView;
import com.tplink.libbaseui.base.widget.BulbBrightnessView2;
import com.tplink.libbaseui.base.widget.WeekdayPickerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityScheduleAddOrEditOldKasaStyleBinding extends ViewDataBinding {

    @NonNull
    public final RadioButton A;

    @NonNull
    public final RadioButton B;

    @NonNull
    public final TextView H;

    @NonNull
    public final View I;

    @NonNull
    public final WeekdayPickerView L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final BulbBrightnessView2 f29537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final BulbBrightnessView f29538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Button f29539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final View f29540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final View f29541e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final View f29542f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final FanSpeedLevelView f29543g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final FrameLayout f29544i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final LinearLayout f29545k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ImageView f29546o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final LightingEffectPresetStatusView f29547p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final RadioGroup f29548q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final ImageView f29549r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f29550s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f29551v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final RadioButton f29552w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final RadioButton f29553x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final TemperatureSeekBarLayout f29554y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final TimePickerSlidingPanelTapoStyle f29555z;

    protected ActivityScheduleAddOrEditOldKasaStyleBinding(Object obj, View view, int i11, BulbBrightnessView2 bulbBrightnessView2, BulbBrightnessView bulbBrightnessView, Button button, View view2, View view3, View view4, FanSpeedLevelView fanSpeedLevelView, FrameLayout frameLayout, LinearLayout linearLayout, ImageView imageView, LightingEffectPresetStatusView lightingEffectPresetStatusView, RadioGroup radioGroup, ImageView imageView2, TextView textView, TextView textView2, RadioButton radioButton, RadioButton radioButton2, TemperatureSeekBarLayout temperatureSeekBarLayout, TimePickerSlidingPanelTapoStyle timePickerSlidingPanelTapoStyle, RadioButton radioButton3, RadioButton radioButton4, TextView textView3, View view5, WeekdayPickerView weekdayPickerView) {
        super(obj, view, i11);
        this.f29537a = bulbBrightnessView2;
        this.f29538b = bulbBrightnessView;
        this.f29539c = button;
        this.f29540d = view2;
        this.f29541e = view3;
        this.f29542f = view4;
        this.f29543g = fanSpeedLevelView;
        this.f29544i = frameLayout;
        this.f29545k = linearLayout;
        this.f29546o = imageView;
        this.f29547p = lightingEffectPresetStatusView;
        this.f29548q = radioGroup;
        this.f29549r = imageView2;
        this.f29550s = textView;
        this.f29551v = textView2;
        this.f29552w = radioButton;
        this.f29553x = radioButton2;
        this.f29554y = temperatureSeekBarLayout;
        this.f29555z = timePickerSlidingPanelTapoStyle;
        this.A = radioButton3;
        this.B = radioButton4;
        this.H = textView3;
        this.I = view5;
        this.L = weekdayPickerView;
    }
}
