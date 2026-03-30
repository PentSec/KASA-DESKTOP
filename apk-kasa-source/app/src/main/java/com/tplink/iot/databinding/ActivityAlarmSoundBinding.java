package com.tplink.iot.databinding;

import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.setting.AlarmSoundViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityAlarmSoundBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RadioButton f25499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RadioButton f25500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RadioGroup f25501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final Toolbar f25502d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected AlarmSoundViewModel f25503e;

    protected ActivityAlarmSoundBinding(Object obj, View view, int i11, RadioButton radioButton, RadioButton radioButton2, RadioGroup radioGroup, Toolbar toolbar) {
        super(obj, view, i11);
        this.f25499a = radioButton;
        this.f25500b = radioButton2;
        this.f25501c = radioGroup;
        this.f25502d = toolbar;
    }

    public abstract void d(@Nullable AlarmSoundViewModel alarmSoundViewModel);
}
