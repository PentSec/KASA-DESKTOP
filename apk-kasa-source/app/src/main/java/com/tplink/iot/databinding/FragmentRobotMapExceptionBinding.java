package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.PointTextView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentRobotMapExceptionBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f34324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f34325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f34326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final PointTextView f34327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final PointTextView f34328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f34329f;

    protected FragmentRobotMapExceptionBinding(Object obj, View view, int i11, AppCompatImageView appCompatImageView, TextView textView, TextView textView2, PointTextView pointTextView, PointTextView pointTextView2, TextView textView3) {
        super(obj, view, i11);
        this.f34324a = appCompatImageView;
        this.f34325b = textView;
        this.f34326c = textView2;
        this.f34327d = pointTextView;
        this.f34328e = pointTextView2;
        this.f34329f = textView3;
    }
}
