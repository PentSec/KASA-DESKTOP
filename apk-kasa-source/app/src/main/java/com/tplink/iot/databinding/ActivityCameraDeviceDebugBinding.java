package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.tplink.iot.debug.device.CameraDeviceDebugViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityCameraDeviceDebugBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final MaterialButton f26031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextInputEditText f26032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextInputEditText f26033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f26034d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f26035e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected CameraDeviceDebugViewModel f26036f;

    protected ActivityCameraDeviceDebugBinding(Object obj, View view, int i11, MaterialButton materialButton, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, TextView textView) {
        super(obj, view, i11);
        this.f26031a = materialButton;
        this.f26032b = textInputEditText;
        this.f26033c = textInputEditText2;
        this.f26034d = textView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
