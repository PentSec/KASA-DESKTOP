package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentRobotErrorStatusBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f34210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RecyclerView f34211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f34212c;

    protected FragmentRobotErrorStatusBinding(Object obj, View view, int i11, ImageView imageView, RecyclerView recyclerView, TextView textView) {
        super(obj, view, i11);
        this.f34210a = imageView;
        this.f34211b = recyclerView;
        this.f34212c = textView;
    }
}
