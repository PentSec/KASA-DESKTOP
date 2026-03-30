package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.switches.viewmodel.SwitchSetDelayOffViewModel;
import com.tplink.iot.widget.trv.ItemSettingLayout2;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivitySwitchSetDelayOffKasaStyleBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LinearLayout f29995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TPRadioButton f29996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f29997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TPRadioButton f29998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RadioGroup f29999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout2 f30000f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f30001g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected SwitchSetDelayOffViewModel f30002i;

    protected ActivitySwitchSetDelayOffKasaStyleBinding(Object obj, View view, int i11, LinearLayout linearLayout, TPRadioButton tPRadioButton, LinearLayout linearLayout2, TPRadioButton tPRadioButton2, RadioGroup radioGroup, ItemSettingLayout2 itemSettingLayout2, TPSwitchCompat tPSwitchCompat) {
        super(obj, view, i11);
        this.f29995a = linearLayout;
        this.f29996b = tPRadioButton;
        this.f29997c = linearLayout2;
        this.f29998d = tPRadioButton2;
        this.f29999e = radioGroup;
        this.f30000f = itemSettingLayout2;
        this.f30001g = tPSwitchCompat;
    }

    public abstract void d(@Nullable SwitchSetDelayOffViewModel switchSetDelayOffViewModel);
}
