package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.wifiswitch.viewmodel.WiFiSwitchSettingsViewModel;
import com.tplink.libbaseui.base.widget.FadeOnOffSeekBar;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityWifiSwitchLightSetDurationBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TPRadioButton f30714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final FadeOnOffSeekBar f30715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TPRadioButton f30716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RadioGroup f30717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f30718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final LinearLayout f30719f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f30720g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected WiFiSwitchSettingsViewModel f30721i;

    protected ActivityWifiSwitchLightSetDurationBinding(Object obj, View view, int i11, TPRadioButton tPRadioButton, FadeOnOffSeekBar fadeOnOffSeekBar, TPRadioButton tPRadioButton2, RadioGroup radioGroup, TextView textView, LinearLayout linearLayout, TextView textView2) {
        super(obj, view, i11);
        this.f30714a = tPRadioButton;
        this.f30715b = fadeOnOffSeekBar;
        this.f30716c = tPRadioButton2;
        this.f30717d = radioGroup;
        this.f30718e = textView;
        this.f30719f = linearLayout;
        this.f30720g = textView2;
    }
}
