package com.tplink.iot.databinding;

import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.setting.LightFrequencyViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityLightAdjustBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RadioButton f28009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RadioButton f28010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RadioButton f28011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f28012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RadioGroup f28013e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final Toolbar f28014f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected LightFrequencyViewModel f28015g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f28016i;

    protected ActivityLightAdjustBinding(Object obj, View view, int i11, RadioButton radioButton, RadioButton radioButton2, RadioButton radioButton3, CameraLoadingView cameraLoadingView, RadioGroup radioGroup, Toolbar toolbar) {
        super(obj, view, i11);
        this.f28009a = radioButton;
        this.f28010b = radioButton2;
        this.f28011c = radioButton3;
        this.f28012d = cameraLoadingView;
        this.f28013e = radioGroup;
        this.f28014f = toolbar;
    }

    public abstract void d(@Nullable LightFrequencyViewModel lightFrequencyViewModel);
}
