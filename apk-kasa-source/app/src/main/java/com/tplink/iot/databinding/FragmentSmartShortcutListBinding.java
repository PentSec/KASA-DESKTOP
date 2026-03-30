package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.smart.SmartActionViewModel;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentSmartShortcutListBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f34836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CardView f34837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f34838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RecyclerView f34839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final PullToRefreshContainer f34840e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f34841f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f34842g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected SmartActionViewModel f34843i;

    protected FragmentSmartShortcutListBinding(Object obj, View view, int i11, TextView textView, CardView cardView, ConstraintLayout constraintLayout, RecyclerView recyclerView, PullToRefreshContainer pullToRefreshContainer, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f34836a = textView;
        this.f34837b = cardView;
        this.f34838c = constraintLayout;
        this.f34839d = recyclerView;
        this.f34840e = pullToRefreshContainer;
        this.f34841f = textView2;
        this.f34842g = textView3;
    }

    public abstract void d(@Nullable SmartActionViewModel smartActionViewModel);
}
