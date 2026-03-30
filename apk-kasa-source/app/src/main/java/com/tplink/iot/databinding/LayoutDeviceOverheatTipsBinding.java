package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutDeviceOverheatTipsBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CardView f37072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f37073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f37074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f37075d;

    protected LayoutDeviceOverheatTipsBinding(Object obj, View view, int i11, CardView cardView, ImageView imageView, ImageView imageView2, TextView textView) {
        super(obj, view, i11);
        this.f37072a = cardView;
        this.f37073b = imageView;
        this.f37074c = imageView2;
        this.f37075d = textView;
    }
}
