package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.setting.AlarmSettingViewModel;
import com.tplink.libbaseui.base.widget.WeekdayPickerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityScheduleEditBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f29556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f29557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f29558c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final WeekdayPickerView f29559d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final Button f29560e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f29561f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final Toolbar f29562g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected AlarmSettingViewModel f29563i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f29564k;

    protected ActivityScheduleEditBinding(Object obj, View view, int i11, TextView textView, TextView textView2, TextView textView3, WeekdayPickerView weekdayPickerView, Button button, TextView textView4, Toolbar toolbar) {
        super(obj, view, i11);
        this.f29556a = textView;
        this.f29557b = textView2;
        this.f29558c = textView3;
        this.f29559d = weekdayPickerView;
        this.f29560e = button;
        this.f29561f = textView4;
        this.f29562g = toolbar;
    }

    public abstract void d(@Nullable AlarmSettingViewModel alarmSettingViewModel);
}
