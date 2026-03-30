package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.tplink.iot.debug.device.DebugDeviceLocalRequestViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityDebugDevieLocalRequestBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final MaterialButton f26297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final MaterialButton f26298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final MaterialButton f26299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final MaterialButton f26300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextInputEditText f26301e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextInputEditText f26302f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final Spinner f26303g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f26304i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f26305k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected DebugDeviceLocalRequestViewModel f26306o;

    protected ActivityDebugDevieLocalRequestBinding(Object obj, View view, int i11, MaterialButton materialButton, MaterialButton materialButton2, MaterialButton materialButton3, MaterialButton materialButton4, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, Spinner spinner, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f26297a = materialButton;
        this.f26298b = materialButton2;
        this.f26299c = materialButton3;
        this.f26300d = materialButton4;
        this.f26301e = textInputEditText;
        this.f26302f = textInputEditText2;
        this.f26303g = spinner;
        this.f26304i = textView;
        this.f26305k = textView2;
    }

    public abstract void d(@Nullable DebugDeviceLocalRequestViewModel debugDeviceLocalRequestViewModel);
}
