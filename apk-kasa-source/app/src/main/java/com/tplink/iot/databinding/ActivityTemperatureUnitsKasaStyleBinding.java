package com.tplink.iot.databinding;

import android.view.View;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devicecommon.widget.VariousImageViewLayout;
import com.tplink.iot.devices.ths.viewmodel.TemperatureUnitsViewModel;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityTemperatureUnitsKasaStyleBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TPRadioButton f30172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TPRadioButton f30173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final VariousImageViewLayout f30174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RadioGroup f30175d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected TemperatureUnitsViewModel f30176e;

    protected ActivityTemperatureUnitsKasaStyleBinding(Object obj, View view, int i11, TPRadioButton tPRadioButton, TPRadioButton tPRadioButton2, VariousImageViewLayout variousImageViewLayout, RadioGroup radioGroup) {
        super(obj, view, i11);
        this.f30172a = tPRadioButton;
        this.f30173b = tPRadioButton2;
        this.f30174c = variousImageViewLayout;
        this.f30175d = radioGroup;
    }

    public abstract void d(@Nullable TemperatureUnitsViewModel temperatureUnitsViewModel);
}
