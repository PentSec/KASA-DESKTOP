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
public abstract class DialogSelectDeviceBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f30994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RecyclerView f30995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f30996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f30997d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final View f30998e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected SelectDeviceViewModel f30999f;

    protected DialogSelectDeviceBinding(Object obj, View view, int i11, TextView textView, RecyclerView recyclerView, TextView textView2, TextView textView3, View view2) {
        super(obj, view, i11);
        this.f30994a = textView;
        this.f30995b = recyclerView;
        this.f30996c = textView2;
        this.f30997d = textView3;
        this.f30998e = view2;
    }

    public abstract void d(@Nullable SelectDeviceViewModel selectDeviceViewModel);
}
