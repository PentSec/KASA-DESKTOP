package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.smart.taskdevice.camera.CameraControlViewModel;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCameraLightingControlBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f31767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f31768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f31769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f31770d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RadioGroup f31771e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final RadioButton f31772f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final RadioButton f31773g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final RadioButton f31774i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final RadioButton f31775k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final RadioButton f31776o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f31777p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected CameraControlViewModel f31778q;

    protected FragmentCameraLightingControlBinding(Object obj, View view, int i11, ItemSettingLayout itemSettingLayout, ItemSettingLayout itemSettingLayout2, LinearLayout linearLayout, LinearLayout linearLayout2, RadioGroup radioGroup, RadioButton radioButton, RadioButton radioButton2, RadioButton radioButton3, RadioButton radioButton4, RadioButton radioButton5) {
        super(obj, view, i11);
        this.f31767a = itemSettingLayout;
        this.f31768b = itemSettingLayout2;
        this.f31769c = linearLayout;
        this.f31770d = linearLayout2;
        this.f31771e = radioGroup;
        this.f31772f = radioButton;
        this.f31773g = radioButton2;
        this.f31774i = radioButton3;
        this.f31775k = radioButton4;
        this.f31776o = radioButton5;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable CameraControlViewModel cameraControlViewModel);
}
