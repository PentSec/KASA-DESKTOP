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
public abstract class FragmentDevicePasswordCheckBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f32569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f32570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final MaterialEditText f32571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final Button f32572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final Toolbar f32573e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f32574f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected PasswordSettingViewModel f32575g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f32576i;

    protected FragmentDevicePasswordCheckBinding(Object obj, View view, int i11, TextView textView, CameraLoadingView cameraLoadingView, MaterialEditText materialEditText, Button button, Toolbar toolbar, TextView textView2) {
        super(obj, view, i11);
        this.f32569a = textView;
        this.f32570b = cameraLoadingView;
        this.f32571c = materialEditText;
        this.f32572d = button;
        this.f32573e = toolbar;
        this.f32574f = textView2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable PasswordSettingViewModel passwordSettingViewModel);
}
