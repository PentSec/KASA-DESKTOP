package com.tplink.libwidgetui.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.ViewStubProxy;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ActivitySingleShortcutAppwidgetConfigureBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f71485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f71486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f71487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f71488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RecyclerView f71489e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ViewStubProxy f71490f;

    protected ActivitySingleShortcutAppwidgetConfigureBinding(Object obj, View view, int i11, Button button, View view2, LinearLayout linearLayout, LinearLayout linearLayout2, RecyclerView recyclerView, ViewStubProxy viewStubProxy) {
        super(obj, view, i11);
        this.f71485a = button;
        this.f71486b = view2;
        this.f71487c = linearLayout;
        this.f71488d = linearLayout2;
        this.f71489e = recyclerView;
        this.f71490f = viewStubProxy;
    }
}
