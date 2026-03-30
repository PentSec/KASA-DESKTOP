package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutDeviceOverheatTipsKasaStyleBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CardView f37079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f37080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f37081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f37082d;

    protected LayoutDeviceOverheatTipsKasaStyleBinding(Object obj, View view, int i11, CardView cardView, ImageView imageView, ImageView imageView2, TextView textView) {
        super(obj, view, i11);
        this.f37079a = cardView;
        this.f37080b = imageView;
        this.f37081c = imageView2;
        this.f37082d = textView;
    }
}
