package com.tplink.iot.databinding;

import android.view.View;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutDefaultStatesSettingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TPRadioButton f37059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TPRadioButton f37060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RadioGroup f37061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f37062d;

    protected LayoutDefaultStatesSettingBinding(Object obj, View view, int i11, TPRadioButton tPRadioButton, TPRadioButton tPRadioButton2, RadioGroup radioGroup, TextView textView) {
        super(obj, view, i11);
        this.f37059a = tPRadioButton;
        this.f37060b = tPRadioButton2;
        this.f37061c = radioGroup;
        this.f37062d = textView;
    }
}
