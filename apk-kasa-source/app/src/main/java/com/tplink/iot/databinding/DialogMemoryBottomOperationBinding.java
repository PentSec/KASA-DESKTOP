package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.memories.MemoriesViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class DialogMemoryBottomOperationBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LinearLayout f30897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f30898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f30899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f30900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f30901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected f f30902f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected MemoriesViewModel f30903g;

    protected DialogMemoryBottomOperationBinding(Object obj, View view, int i11, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i11);
        this.f30897a = linearLayout;
        this.f30898b = textView;
        this.f30899c = textView2;
        this.f30900d = textView3;
        this.f30901e = textView4;
    }

    public abstract void d(@Nullable MemoriesViewModel memoriesViewModel);

    public abstract void e(@Nullable f fVar);
}
