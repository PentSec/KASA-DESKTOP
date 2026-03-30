package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel;
import com.tplink.iot.widget.trv.ItemSettingLayout2;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityKasaTrvSetShutdownModeBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout2 f27827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LinearLayout f27828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f27829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TPRadioButton f27830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TPRadioButton f27831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final RadioGroup f27832f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f27833g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f27834i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f27835k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f27836o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27837p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27838q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27839r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27840s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27841v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Bindable
    protected TRVSettingsViewModel f27842w;

    protected ActivityKasaTrvSetShutdownModeBinding(Object obj, View view, int i11, ItemSettingLayout2 itemSettingLayout2, LinearLayout linearLayout, LinearLayout linearLayout2, TPRadioButton tPRadioButton, TPRadioButton tPRadioButton2, RadioGroup radioGroup, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, TPSwitchCompat tPSwitchCompat, TPSwitchCompat tPSwitchCompat2, TextViewPlus textViewPlus, TextViewPlus textViewPlus2, TextViewPlus textViewPlus3, TextViewPlus textViewPlus4, TextViewPlus textViewPlus5) {
        super(obj, view, i11);
        this.f27827a = itemSettingLayout2;
        this.f27828b = linearLayout;
        this.f27829c = linearLayout2;
        this.f27830d = tPRadioButton;
        this.f27831e = tPRadioButton2;
        this.f27832f = radioGroup;
        this.f27833g = relativeLayout;
        this.f27834i = relativeLayout2;
        this.f27835k = tPSwitchCompat;
        this.f27836o = tPSwitchCompat2;
        this.f27837p = textViewPlus;
        this.f27838q = textViewPlus2;
        this.f27839r = textViewPlus3;
        this.f27840s = textViewPlus4;
        this.f27841v = textViewPlus5;
    }
}
