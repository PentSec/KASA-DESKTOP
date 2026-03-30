package com.tplink.iot.databinding;

import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.setting.AlarmTypeViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityAlarmTypeBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RadioButton f25527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RadioGroup f25528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RadioButton f25529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RadioButton f25530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final Toolbar f25531e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f25532f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected AlarmTypeViewModel f25533g;

    protected ActivityAlarmTypeBinding(Object obj, View view, int i11, RadioButton radioButton, RadioGroup radioGroup, RadioButton radioButton2, RadioButton radioButton3, Toolbar toolbar) {
        super(obj, view, i11);
        this.f25527a = radioButton;
        this.f25528b = radioGroup;
        this.f25529c = radioButton2;
        this.f25530d = radioButton3;
        this.f25531e = toolbar;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable AlarmTypeViewModel alarmTypeViewModel);
}
