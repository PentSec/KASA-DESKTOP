package com.tplink.iot.databinding;

import android.view.View;
import android.webkit.WebView;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityWeeklyReportWebBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageButton f30584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f30585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f30586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final WebView f30587d;

    protected ActivityWeeklyReportWebBinding(Object obj, View view, int i11, ImageButton imageButton, ImageView imageView, ConstraintLayout constraintLayout, WebView webView) {
        super(obj, view, i11);
        this.f30584a = imageButton;
        this.f30585b = imageView;
        this.f30586c = constraintLayout;
        this.f30587d = webView;
    }
}
