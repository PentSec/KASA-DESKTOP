package com.tplink.iot.databinding;

import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentGroupControlBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RadioButton f32888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RadioButton f32889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RadioGroup f32890c;

    protected FragmentGroupControlBinding(Object obj, View view, int i11, RadioButton radioButton, RadioButton radioButton2, RadioGroup radioGroup) {
        super(obj, view, i11);
        this.f32888a = radioButton;
        this.f32889b = radioButton2;
        this.f32890c = radioGroup;
    }
}
