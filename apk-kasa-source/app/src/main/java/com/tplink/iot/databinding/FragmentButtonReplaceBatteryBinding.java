package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import org.libpag.PAGView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentButtonReplaceBatteryBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f31526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f31527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f31528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f31529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f31530e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final PAGView f31531f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f31532g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f31533i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f31534k;

    protected FragmentButtonReplaceBatteryBinding(Object obj, View view, int i11, View view2, View view3, ImageView imageView, ImageView imageView2, ImageView imageView3, PAGView pAGView, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f31526a = view2;
        this.f31527b = view3;
        this.f31528c = imageView;
        this.f31529d = imageView2;
        this.f31530e = imageView3;
        this.f31531f = pAGView;
        this.f31532g = textView;
        this.f31533i = textView2;
        this.f31534k = textView3;
    }
}
