package com.tplink.libwidgetui.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.ViewStubProxy;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public abstract class KasaActivitySingleShortcutAppwidgetConfigureBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f71503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f71504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f71505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f71506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RecyclerView f71507e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ViewStubProxy f71508f;

    protected KasaActivitySingleShortcutAppwidgetConfigureBinding(Object obj, View view, int i11, Button button, View view2, LinearLayout linearLayout, LinearLayout linearLayout2, RecyclerView recyclerView, ViewStubProxy viewStubProxy) {
        super(obj, view, i11);
        this.f71503a = button;
        this.f71504b = view2;
        this.f71505c = linearLayout;
        this.f71506d = linearLayout2;
        this.f71507e = recyclerView;
        this.f71508f = viewStubProxy;
    }
}
