package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.features.device.schedule.builder.ui.timepicker.TimePickerSlidingPanelTapoStyle;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivitySelectAwayModeKasaStyleBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f29607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f29608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TimePickerSlidingPanelTapoStyle f29609c;

    protected ActivitySelectAwayModeKasaStyleBinding(Object obj, View view, int i11, TextView textView, TextView textView2, TimePickerSlidingPanelTapoStyle timePickerSlidingPanelTapoStyle) {
        super(obj, view, i11);
        this.f29607a = textView;
        this.f29608b = textView2;
        this.f29609c = timePickerSlidingPanelTapoStyle;
    }
}
