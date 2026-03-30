package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.TextViewPlus;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityKasaSoftapDeviceSsidListBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f27601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RecyclerView f27602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f27603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27605e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f27606f;

    protected ActivityKasaSoftapDeviceSsidListBinding(Object obj, View view, int i11, ImageView imageView, RecyclerView recyclerView, TextView textView, TextViewPlus textViewPlus, TextViewPlus textViewPlus2) {
        super(obj, view, i11);
        this.f27601a = imageView;
        this.f27602b = recyclerView;
        this.f27603c = textView;
        this.f27604d = textViewPlus;
        this.f27605e = textViewPlus2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
