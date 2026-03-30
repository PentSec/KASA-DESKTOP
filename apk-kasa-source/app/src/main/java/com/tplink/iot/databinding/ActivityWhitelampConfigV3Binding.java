package com.tplink.iot.databinding;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.setting.WhitelampConfigV3ViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityWhitelampConfigV3Binding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f30626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f30627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f30628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected WhitelampConfigV3ViewModel f30629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f30630e;

    protected ActivityWhitelampConfigV3Binding(Object obj, View view, int i11, CameraLoadingView cameraLoadingView, RelativeLayout relativeLayout, RelativeLayout relativeLayout2) {
        super(obj, view, i11);
        this.f30626a = cameraLoadingView;
        this.f30627b = relativeLayout;
        this.f30628c = relativeLayout2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable WhitelampConfigV3ViewModel whitelampConfigV3ViewModel);
}
