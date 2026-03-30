package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.play.QuickRespViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class DialogFragmentQuickRespBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f30829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f30830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f30831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RecyclerView f30832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f30833e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected f f30834f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected QuickRespViewModel f30835g;

    protected DialogFragmentQuickRespBinding(Object obj, View view, int i11, TextView textView, CameraLoadingView cameraLoadingView, ImageView imageView, RecyclerView recyclerView, TextView textView2) {
        super(obj, view, i11);
        this.f30829a = textView;
        this.f30830b = cameraLoadingView;
        this.f30831c = imageView;
        this.f30832d = recyclerView;
        this.f30833e = textView2;
    }

    public abstract void d(@Nullable f fVar);

    public abstract void e(@Nullable QuickRespViewModel quickRespViewModel);
}
