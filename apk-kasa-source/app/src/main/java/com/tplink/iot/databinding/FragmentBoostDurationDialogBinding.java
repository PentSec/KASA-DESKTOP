package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.kasadevices.kasatrv.widget.DiscreteSeekBar;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentBoostDurationDialogBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final DiscreteSeekBar f31466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f31467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f31468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f31469d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f31470e;

    protected FragmentBoostDurationDialogBinding(Object obj, View view, int i11, DiscreteSeekBar discreteSeekBar, TextViewPlus textViewPlus, TextViewPlus textViewPlus2, TextViewPlus textViewPlus3, TextViewPlus textViewPlus4) {
        super(obj, view, i11);
        this.f31466a = discreteSeekBar;
        this.f31467b = textViewPlus;
        this.f31468c = textViewPlus2;
        this.f31469d = textViewPlus3;
        this.f31470e = textViewPlus4;
    }
}
