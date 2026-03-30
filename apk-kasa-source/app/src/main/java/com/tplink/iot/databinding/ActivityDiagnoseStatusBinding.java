package com.tplink.iot.databinding;

import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import com.tplink.iot.viewmodel.ipcamera.setting.DiagnoseSettingViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityDiagnoseStatusBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f26506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CheckBox f26507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f26508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f26509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f26510e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f26511f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected DiagnoseSettingViewModel f26512g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected LiveData<Boolean> f26513i;

    protected ActivityDiagnoseStatusBinding(Object obj, View view, int i11, View view2, CheckBox checkBox, CameraLoadingView cameraLoadingView, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f26506a = view2;
        this.f26507b = checkBox;
        this.f26508c = cameraLoadingView;
        this.f26509d = textView;
        this.f26510e = textView2;
        this.f26511f = textView3;
    }

    public abstract void d(@Nullable DiagnoseSettingViewModel diagnoseSettingViewModel);
}
