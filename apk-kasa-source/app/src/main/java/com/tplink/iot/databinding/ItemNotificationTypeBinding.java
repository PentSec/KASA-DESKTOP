package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemNotificationTypeBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f36461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f36462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f36463c;

    protected ItemNotificationTypeBinding(Object obj, View view, int i11, View view2, ImageView imageView, TextView textView) {
        super(obj, view, i11);
        this.f36461a = view2;
        this.f36462b = imageView;
        this.f36463c = textView;
    }
}
