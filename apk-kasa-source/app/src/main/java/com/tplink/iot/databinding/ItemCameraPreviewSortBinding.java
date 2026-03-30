package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import gp.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemCameraPreviewSortBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f36197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f36198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f36199c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f36200d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected Integer f36201e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected String f36202f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected String f36203g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected String f36204i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected RecyclerView.ViewHolder f36205k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected f f36206o;

    protected ItemCameraPreviewSortBinding(Object obj, View view, int i11, ImageView imageView, TextView textView, TextView textView2, ImageView imageView2) {
        super(obj, view, i11);
        this.f36197a = imageView;
        this.f36198b = textView;
        this.f36199c = textView2;
        this.f36200d = imageView2;
    }
}
