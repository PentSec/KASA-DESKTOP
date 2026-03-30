package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.setting.PasswordSettingViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libtpcontrols.materialnormalcompat.edittext.MaterialEditText;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentDevicePasswordSettingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f32582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final MaterialEditText f32583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Button f32584c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f32585d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final Toolbar f32586e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final MaterialEditText f32587f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected PasswordSettingViewModel f32588g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f32589i;

    protected FragmentDevicePasswordSettingBinding(Object obj, View view, int i11, CameraLoadingView cameraLoadingView, MaterialEditText materialEditText, Button button, TextView textView, Toolbar toolbar, MaterialEditText materialEditText2) {
        super(obj, view, i11);
        this.f32582a = cameraLoadingView;
        this.f32583b = materialEditText;
        this.f32584c = button;
        this.f32585d = textView;
        this.f32586e = toolbar;
        this.f32587f = materialEditText2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable PasswordSettingViewModel passwordSettingViewModel);
}
