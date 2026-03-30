package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.devices.switches.viewmodel.SwitchSetDelayOffViewModel;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivitySwitchSetDelayOffBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LinearLayout f29985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RecyclerView f29986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f29987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected SwitchSetDelayOffViewModel f29988d;

    protected ActivitySwitchSetDelayOffBinding(Object obj, View view, int i11, LinearLayout linearLayout, RecyclerView recyclerView, TPSwitchCompat tPSwitchCompat) {
        super(obj, view, i11);
        this.f29985a = linearLayout;
        this.f29986b = recyclerView;
        this.f29987c = tPSwitchCompat;
    }

    public abstract void d(@Nullable SwitchSetDelayOffViewModel switchSetDelayOffViewModel);
}
