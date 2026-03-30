package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ViewMultiFeaturesGridBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RecyclerView f38736a;

    protected ViewMultiFeaturesGridBinding(Object obj, View view, int i11, RecyclerView recyclerView) {
        super(obj, view, i11);
        this.f38736a = recyclerView;
    }
}
