package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.titlebar.TitleBarView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivitySelectConcatSensorBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RecyclerView f29626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TitleBarView f29627b;

    protected ActivitySelectConcatSensorBinding(Object obj, View view, int i11, RecyclerView recyclerView, TitleBarView titleBarView) {
        super(obj, view, i11);
        this.f29626a = recyclerView;
        this.f29627b = titleBarView;
    }
}
