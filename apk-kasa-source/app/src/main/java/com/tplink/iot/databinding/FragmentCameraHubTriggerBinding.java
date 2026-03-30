package com.tplink.iot.databinding;

import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCameraHubTriggerBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RadioGroup f31718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RadioButton f31719b;

    protected FragmentCameraHubTriggerBinding(Object obj, View view, int i11, RadioGroup radioGroup, RadioButton radioButton) {
        super(obj, view, i11);
        this.f31718a = radioGroup;
        this.f31719b = radioButton;
    }
}
