package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.setting.WhitelampConfigV3ViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityWhitelampDurationConfigBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RecyclerView f30636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f30637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f30638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected WhitelampConfigV3ViewModel f30639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f30640e;

    protected ActivityWhitelampDurationConfigBinding(Object obj, View view, int i11, RecyclerView recyclerView, CameraLoadingView cameraLoadingView, TextView textView) {
        super(obj, view, i11);
        this.f30636a = recyclerView;
        this.f30637b = cameraLoadingView;
        this.f30638c = textView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable WhitelampConfigV3ViewModel whitelampConfigV3ViewModel);
}
