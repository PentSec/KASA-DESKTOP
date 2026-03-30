package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentBillSyncToPlugsKasaStyleBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f31406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Button f31407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f31408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RecyclerView f31409d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f31410e;

    protected FragmentBillSyncToPlugsKasaStyleBinding(Object obj, View view, int i11, Button button, Button button2, ImageView imageView, RecyclerView recyclerView, TextView textView) {
        super(obj, view, i11);
        this.f31406a = button;
        this.f31407b = button2;
        this.f31408c = imageView;
        this.f31409d = recyclerView;
        this.f31410e = textView;
    }
}
