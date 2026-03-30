package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.memories.MemoriesViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class DialogMemorySlideOperationBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f30911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f30912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f30913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f30914d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected f f30915e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected MemoriesViewModel f30916f;

    protected DialogMemorySlideOperationBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4) {
        super(obj, view, i11);
        this.f30911a = imageView;
        this.f30912b = imageView2;
        this.f30913c = imageView3;
        this.f30914d = imageView4;
    }

    public abstract void d(@Nullable MemoriesViewModel memoriesViewModel);

    public abstract void e(@Nullable f fVar);
}
