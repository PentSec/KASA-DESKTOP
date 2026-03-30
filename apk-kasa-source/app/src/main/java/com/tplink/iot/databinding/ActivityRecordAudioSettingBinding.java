package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import com.tplink.iot.viewmodel.ipcamera.setting.RecordAudioSettingViewModel;
import com.tplink.iot.widget.NoninteractiveCheckBox;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityRecordAudioSettingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final NoninteractiveCheckBox f28937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f28938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final View f28939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f28940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f28941e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected RecordAudioSettingViewModel f28942f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected LiveData<Boolean> f28943g;

    protected ActivityRecordAudioSettingBinding(Object obj, View view, int i11, NoninteractiveCheckBox noninteractiveCheckBox, CameraLoadingView cameraLoadingView, View view2, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f28937a = noninteractiveCheckBox;
        this.f28938b = cameraLoadingView;
        this.f28939c = view2;
        this.f28940d = textView;
        this.f28941e = textView2;
    }

    public abstract void d(@Nullable RecordAudioSettingViewModel recordAudioSettingViewModel);
}
