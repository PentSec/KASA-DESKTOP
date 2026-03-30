package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.setting.DeviceNameEditorViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.DrawableEditText;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityDeviceNameEditorBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f26442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f26443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f26444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f26445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final DrawableEditText f26446e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final Button f26447f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final Toolbar f26448g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected DeviceNameEditorViewModel f26449i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f26450k;

    protected ActivityDeviceNameEditorBinding(Object obj, View view, int i11, TextView textView, TextView textView2, TextView textView3, CameraLoadingView cameraLoadingView, DrawableEditText drawableEditText, Button button, Toolbar toolbar) {
        super(obj, view, i11);
        this.f26442a = textView;
        this.f26443b = textView2;
        this.f26444c = textView3;
        this.f26445d = cameraLoadingView;
        this.f26446e = drawableEditText;
        this.f26447f = button;
        this.f26448g = toolbar;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable DeviceNameEditorViewModel deviceNameEditorViewModel);
}
