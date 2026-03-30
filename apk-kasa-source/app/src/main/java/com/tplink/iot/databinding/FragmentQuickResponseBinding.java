package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentQuickResponseBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f33887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RecyclerView f33888b;

    protected FragmentQuickResponseBinding(Object obj, View view, int i11, CameraLoadingView cameraLoadingView, RecyclerView recyclerView) {
        super(obj, view, i11);
        this.f33887a = cameraLoadingView;
        this.f33888b = recyclerView;
    }
}
