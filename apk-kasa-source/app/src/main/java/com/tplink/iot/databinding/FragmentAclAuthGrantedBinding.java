package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentAclAuthGrantedBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f31127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f31128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f31129c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f31130d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected LiveData<String> f31131e;

    protected FragmentAclAuthGrantedBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, TextView textView) {
        super(obj, view, i11);
        this.f31127a = imageView;
        this.f31128b = imageView2;
        this.f31129c = textView;
    }

    public abstract void d(@Nullable LiveData<String> liveData);
}
