package com.tplink.iot.databinding;

import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentIotHubTriggerBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RadioGroup f32931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RadioButton f32932b;

    protected FragmentIotHubTriggerBinding(Object obj, View view, int i11, RadioGroup radioGroup, RadioButton radioButton) {
        super(obj, view, i11);
        this.f32931a = radioGroup;
        this.f32932b = radioButton;
    }
}
