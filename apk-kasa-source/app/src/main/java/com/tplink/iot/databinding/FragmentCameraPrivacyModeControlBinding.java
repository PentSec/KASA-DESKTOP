package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCameraPrivacyModeControlBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LinearLayout f31827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RadioGroup f31828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RadioButton f31829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RadioButton f31830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RadioButton f31831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f31832f;

    protected FragmentCameraPrivacyModeControlBinding(Object obj, View view, int i11, LinearLayout linearLayout, RadioGroup radioGroup, RadioButton radioButton, RadioButton radioButton2, RadioButton radioButton3) {
        super(obj, view, i11);
        this.f31827a = linearLayout;
        this.f31828b = radioGroup;
        this.f31829c = radioButton;
        this.f31830d = radioButton2;
        this.f31831e = radioButton3;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
