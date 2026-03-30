package com.tplink.iot.databinding;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.widget.timepicker.HourMinuteTimePickerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class DialogHourMinuteTimePickerBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final HourMinuteTimePickerView f30849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f30850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f30851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f30852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f30853e;

    protected DialogHourMinuteTimePickerBinding(Object obj, View view, int i11, HourMinuteTimePickerView hourMinuteTimePickerView, RelativeLayout relativeLayout, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f30849a = hourMinuteTimePickerView;
        this.f30850b = relativeLayout;
        this.f30851c = textView;
        this.f30852d = textView2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
