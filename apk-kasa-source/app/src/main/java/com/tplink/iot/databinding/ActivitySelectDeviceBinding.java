package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.play.SelectDeviceViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivitySelectDeviceBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f29632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RecyclerView f29633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Bindable
    protected SelectDeviceViewModel f29634c;

    protected ActivitySelectDeviceBinding(Object obj, View view, int i11, TextView textView, RecyclerView recyclerView) {
        super(obj, view, i11);
        this.f29632a = textView;
        this.f29633b = recyclerView;
    }

    public abstract void d(@Nullable SelectDeviceViewModel selectDeviceViewModel);
}
