package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.widget.FlowTagLayout;
import com.tplink.libbaseui.base.widget.DrawableEditText;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentRobotEditRoomInfoBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final DrawableEditText f34195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final FlowTagLayout f34196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RecyclerView f34197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RecyclerView f34198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f34199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f34200f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f34201g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f34202i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f34203k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f34204o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f34205p;

    protected FragmentRobotEditRoomInfoBinding(Object obj, View view, int i11, DrawableEditText drawableEditText, FlowTagLayout flowTagLayout, RecyclerView recyclerView, RecyclerView recyclerView2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        super(obj, view, i11);
        this.f34195a = drawableEditText;
        this.f34196b = flowTagLayout;
        this.f34197c = recyclerView;
        this.f34198d = recyclerView2;
        this.f34199e = textView;
        this.f34200f = textView2;
        this.f34201g = textView3;
        this.f34202i = textView4;
        this.f34203k = textView5;
        this.f34204o = textView6;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
