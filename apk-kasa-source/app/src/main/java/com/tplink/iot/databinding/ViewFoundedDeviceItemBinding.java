package com.tplink.iot.databinding;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ViewFoundedDeviceItemBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CheckBox f38695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f38696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f38697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f38698d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f38699e;

    protected ViewFoundedDeviceItemBinding(Object obj, View view, int i11, CheckBox checkBox, ImageView imageView, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f38695a = checkBox;
        this.f38696b = imageView;
        this.f38697c = textView;
        this.f38698d = textView2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
