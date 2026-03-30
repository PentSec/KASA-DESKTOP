package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.switches.widget.FanSpeedLevelView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentFanDefaultStatesBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final FanSpeedLevelView f32831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LinearLayout f32832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RadioButton f32833c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RadioButton f32834d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RadioButton f32835e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final RadioGroup f32836f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f32837g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f32838i;

    protected FragmentFanDefaultStatesBinding(Object obj, View view, int i11, FanSpeedLevelView fanSpeedLevelView, LinearLayout linearLayout, RadioButton radioButton, RadioButton radioButton2, RadioButton radioButton3, RadioGroup radioGroup, TextView textView) {
        super(obj, view, i11);
        this.f32831a = fanSpeedLevelView;
        this.f32832b = linearLayout;
        this.f32833c = radioButton;
        this.f32834d = radioButton2;
        this.f32835e = radioButton3;
        this.f32836f = radioGroup;
        this.f32837g = textView;
    }
}
