package com.tplink.iot.databinding;

import android.view.View;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutDefaultStatesSettingKasaStyleBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TPRadioButton f37066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TPRadioButton f37067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RadioGroup f37068c;

    protected LayoutDefaultStatesSettingKasaStyleBinding(Object obj, View view, int i11, TPRadioButton tPRadioButton, TPRadioButton tPRadioButton2, RadioGroup radioGroup) {
        super(obj, view, i11);
        this.f37066a = tPRadioButton;
        this.f37067b = tPRadioButton2;
        this.f37068c = radioGroup;
    }
}
