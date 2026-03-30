package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.kasadevices.kasatrv.widget.DiscreteSeekBar;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentHoldOnDurationDialogBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final DiscreteSeekBar f32910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f32911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f32912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f32913d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f32914e;

    protected FragmentHoldOnDurationDialogBinding(Object obj, View view, int i11, DiscreteSeekBar discreteSeekBar, TextViewPlus textViewPlus, TextViewPlus textViewPlus2, TextViewPlus textViewPlus3, TextViewPlus textViewPlus4) {
        super(obj, view, i11);
        this.f32910a = discreteSeekBar;
        this.f32911b = textViewPlus;
        this.f32912c = textViewPlus2;
        this.f32913d = textViewPlus3;
        this.f32914e = textViewPlus4;
    }
}
