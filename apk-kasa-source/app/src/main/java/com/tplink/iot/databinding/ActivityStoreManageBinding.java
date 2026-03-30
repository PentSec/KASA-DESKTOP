package com.tplink.iot.databinding;

import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.setting.StoreManageViewModel;
import com.tplink.iot.widget.camerasetting.SimpleProcessBarNewIpc;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityStoreManageBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f29849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LayoutCameraSdCardHintBinding f29850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f29851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final CheckBox f29852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final SimpleProcessBarNewIpc f29853e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f29854f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final Toolbar f29855g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f29856i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected StoreManageViewModel f29857k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f29858o;

    protected ActivityStoreManageBinding(Object obj, View view, int i11, TextView textView, LayoutCameraSdCardHintBinding layoutCameraSdCardHintBinding, CameraLoadingView cameraLoadingView, CheckBox checkBox, SimpleProcessBarNewIpc simpleProcessBarNewIpc, TextView textView2, Toolbar toolbar, TextView textView3) {
        super(obj, view, i11);
        this.f29849a = textView;
        this.f29850b = layoutCameraSdCardHintBinding;
        this.f29851c = cameraLoadingView;
        this.f29852d = checkBox;
        this.f29853e = simpleProcessBarNewIpc;
        this.f29854f = textView2;
        this.f29855g = toolbar;
        this.f29856i = textView3;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable StoreManageViewModel storeManageViewModel);
}
