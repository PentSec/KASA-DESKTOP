package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.titlebar.TitleBarView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentSelectTrvToBindBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f34689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LinearLayout f34690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final NestedScrollView f34691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f34692d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RecyclerView f34693e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final RecyclerView f34694f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TitleBarView f34695g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f34696i;

    protected FragmentSelectTrvToBindBinding(Object obj, View view, int i11, Button button, LinearLayout linearLayout, NestedScrollView nestedScrollView, LinearLayout linearLayout2, RecyclerView recyclerView, RecyclerView recyclerView2, TitleBarView titleBarView, TextView textView) {
        super(obj, view, i11);
        this.f34689a = button;
        this.f34690b = linearLayout;
        this.f34691c = nestedScrollView;
        this.f34692d = linearLayout2;
        this.f34693e = recyclerView;
        this.f34694f = recyclerView2;
        this.f34695g = titleBarView;
        this.f34696i = textView;
    }
}
