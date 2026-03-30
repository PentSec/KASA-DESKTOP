package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.PointTextView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutCameraSdCardHintBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f37006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LinearLayout f37007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f37008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final PointTextView f37009d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final PointTextView f37010e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f37011f;

    protected LayoutCameraSdCardHintBinding(Object obj, View view, int i11, ImageView imageView, LinearLayout linearLayout, TextView textView, PointTextView pointTextView, PointTextView pointTextView2, TextView textView2) {
        super(obj, view, i11);
        this.f37006a = imageView;
        this.f37007b = linearLayout;
        this.f37008c = textView;
        this.f37009d = pointTextView;
        this.f37010e = pointTextView2;
        this.f37011f = textView2;
    }
}
