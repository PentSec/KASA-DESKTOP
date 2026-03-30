package com.tplink.iot.databinding;

import android.view.View;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityLedBrightnessTypeBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TPRadioButton f27976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TPRadioButton f27977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RadioGroup f27978c;

    protected ActivityLedBrightnessTypeBinding(Object obj, View view, int i11, TPRadioButton tPRadioButton, TPRadioButton tPRadioButton2, RadioGroup radioGroup) {
        super(obj, view, i11);
        this.f27976a = tPRadioButton;
        this.f27977b = tPRadioButton2;
        this.f27978c = radioGroup;
    }
}
