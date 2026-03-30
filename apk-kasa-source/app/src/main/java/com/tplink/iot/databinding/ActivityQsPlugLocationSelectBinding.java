package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityQsPlugLocationSelectBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f28929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RecyclerView f28930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f28931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f28932d;

    protected ActivityQsPlugLocationSelectBinding(Object obj, View view, int i11, Button button, RecyclerView recyclerView, ImageView imageView, TextView textView) {
        super(obj, view, i11);
        this.f28929a = button;
        this.f28930b = recyclerView;
        this.f28931c = imageView;
        this.f28932d = textView;
    }
}
