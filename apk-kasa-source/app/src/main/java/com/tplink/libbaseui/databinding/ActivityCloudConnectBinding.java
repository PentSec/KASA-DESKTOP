package com.tplink.libbaseui.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.PointTextView;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ActivityCloudConnectBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TPRefreshableButton2 f65257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f65258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f65259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f65260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f65261e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final PointTextView f65262f;

    protected ActivityCloudConnectBinding(Object obj, View view, int i11, TPRefreshableButton2 tPRefreshableButton2, ImageView imageView, LinearLayout linearLayout, TextView textView, TextView textView2, PointTextView pointTextView) {
        super(obj, view, i11);
        this.f65257a = tPRefreshableButton2;
        this.f65258b = imageView;
        this.f65259c = linearLayout;
        this.f65260d = textView;
        this.f65261e = textView2;
        this.f65262f = pointTextView;
    }
}
