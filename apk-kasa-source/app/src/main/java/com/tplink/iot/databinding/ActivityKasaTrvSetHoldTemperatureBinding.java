package com.tplink.iot.databinding;

import android.view.View;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityKasaTrvSetHoldTemperatureBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TPRadioButton f27796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TPRadioButton f27797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final NumberPickerView f27798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RadioGroup f27799d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TPRadioButton f27800e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TitleBarView f27801f;

    protected ActivityKasaTrvSetHoldTemperatureBinding(Object obj, View view, int i11, TPRadioButton tPRadioButton, TPRadioButton tPRadioButton2, NumberPickerView numberPickerView, RadioGroup radioGroup, TPRadioButton tPRadioButton3, TitleBarView titleBarView) {
        super(obj, view, i11);
        this.f27796a = tPRadioButton;
        this.f27797b = tPRadioButton2;
        this.f27798c = numberPickerView;
        this.f27799d = radioGroup;
        this.f27800e = tPRadioButton3;
        this.f27801f = titleBarView;
    }
}
