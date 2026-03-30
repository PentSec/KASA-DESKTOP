package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.memories.MemoryDownloadViewModel;
import com.tplink.iot.widget.camerasetting.SimpleProcessBarNewIpc;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class DialogMemoryBottomDownloadOperationBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f30887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final SimpleProcessBarNewIpc f30888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f30889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f30890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected f f30891e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected MemoryDownloadViewModel f30892f;

    protected DialogMemoryBottomDownloadOperationBinding(Object obj, View view, int i11, ImageView imageView, SimpleProcessBarNewIpc simpleProcessBarNewIpc, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f30887a = imageView;
        this.f30888b = simpleProcessBarNewIpc;
        this.f30889c = textView;
        this.f30890d = textView2;
    }

    public abstract void d(@Nullable MemoryDownloadViewModel memoryDownloadViewModel);

    public abstract void e(@Nullable f fVar);
}
