package com.tplink.iot.databinding;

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
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.CheckableImageView;
import com.tplink.iot.devicefeature.autooff.CountdownRingwithGuidePointView;
import com.tplink.iot.devices.lightstrip.widget.LightingEffectPresetStatusView;
import com.tplink.iot.devices.switches.widget.FanSpeedLevelView;
import com.tplink.iot.widget.trv.TemperatureSeekBarLayout;
import com.tplink.libbaseui.base.widget.BulbBrightnessView;
import com.tplink.libbaseui.base.widget.BulbBrightnessView2;
import com.tplink.libbaseui.base.widget.InnerTimeSelectView;
import com.tplink.libtpcontrols.tprefreshablebutton.TPRefreshableButton;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityTimerKasaStyleBinding extends ViewDataBinding {

    @NonNull
    public final RadioButton A;

    @NonNull
    public final RadioButton B;

    @NonNull
    public final TextView H;

    @NonNull
    public final TemperatureSeekBarLayout I;

    @NonNull
    public final RadioButton L;

    @NonNull
    public final RadioButton M;

    @NonNull
    public final TextView P;

    @NonNull
    public final TextView Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final BulbBrightnessView2 f30290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final BulbBrightnessView f30291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TPRefreshableButton f30292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final Button f30293d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final CountdownRingwithGuidePointView f30294e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f30295f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final View f30296g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final View f30297i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final View f30298k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final FanSpeedLevelView f30299o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final FrameLayout f30300p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final CheckableImageView f30301q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final InnerTimeSelectView f30302r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final LinearLayout f30303s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f30304v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final LightingEffectPresetStatusView f30305w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final RadioGroup f30306x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final LinearLayout f30307y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final ImageView f30308z;

    protected ActivityTimerKasaStyleBinding(Object obj, View view, int i11, BulbBrightnessView2 bulbBrightnessView2, BulbBrightnessView bulbBrightnessView, TPRefreshableButton tPRefreshableButton, Button button, CountdownRingwithGuidePointView countdownRingwithGuidePointView, TextView textView, View view2, View view3, View view4, FanSpeedLevelView fanSpeedLevelView, FrameLayout frameLayout, CheckableImageView checkableImageView, InnerTimeSelectView innerTimeSelectView, LinearLayout linearLayout, RelativeLayout relativeLayout, LightingEffectPresetStatusView lightingEffectPresetStatusView, RadioGroup radioGroup, LinearLayout linearLayout2, ImageView imageView, RadioButton radioButton, RadioButton radioButton2, TextView textView2, TemperatureSeekBarLayout temperatureSeekBarLayout, RadioButton radioButton3, RadioButton radioButton4, TextView textView3, TextView textView4) {
        super(obj, view, i11);
        this.f30290a = bulbBrightnessView2;
        this.f30291b = bulbBrightnessView;
        this.f30292c = tPRefreshableButton;
        this.f30293d = button;
        this.f30294e = countdownRingwithGuidePointView;
        this.f30295f = textView;
        this.f30296g = view2;
        this.f30297i = view3;
        this.f30298k = view4;
        this.f30299o = fanSpeedLevelView;
        this.f30300p = frameLayout;
        this.f30301q = checkableImageView;
        this.f30302r = innerTimeSelectView;
        this.f30303s = linearLayout;
        this.f30304v = relativeLayout;
        this.f30305w = lightingEffectPresetStatusView;
        this.f30306x = radioGroup;
        this.f30307y = linearLayout2;
        this.f30308z = imageView;
        this.A = radioButton;
        this.B = radioButton2;
        this.H = textView2;
        this.I = temperatureSeekBarLayout;
        this.L = radioButton3;
        this.M = radioButton4;
        this.P = textView3;
        this.Q = textView4;
    }
}
