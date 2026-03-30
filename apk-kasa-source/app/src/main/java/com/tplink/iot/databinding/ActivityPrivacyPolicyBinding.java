package com.tplink.iot.databinding;

import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityPrivacyPolicyBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f28892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f28893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f28894c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final WebView f28895d;

    protected ActivityPrivacyPolicyBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, ConstraintLayout constraintLayout, WebView webView) {
        super(obj, view, i11);
        this.f28892a = imageView;
        this.f28893b = imageView2;
        this.f28894c = constraintLayout;
        this.f28895d = webView;
    }
}
