package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentTssChooseNetworkBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RecyclerView f35932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f35933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f35934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final View f35935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f35936e;

    protected FragmentTssChooseNetworkBinding(Object obj, View view, int i11, RecyclerView recyclerView, TextView textView, TextView textView2, View view2) {
        super(obj, view, i11);
        this.f35932a = recyclerView;
        this.f35933b = textView;
        this.f35934c = textView2;
        this.f35935d = view2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
