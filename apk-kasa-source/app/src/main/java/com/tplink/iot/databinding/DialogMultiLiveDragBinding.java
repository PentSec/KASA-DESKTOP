package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;

/* JADX INFO: loaded from: classes4.dex */
public abstract class DialogMultiLiveDragBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f30938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f30939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f30940c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final View f30941d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<Boolean> f30942e;

    protected DialogMultiLiveDragBinding(Object obj, View view, int i11, ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, View view2) {
        super(obj, view, i11);
        this.f30938a = constraintLayout;
        this.f30939b = imageView;
        this.f30940c = imageView2;
        this.f30941d = view2;
    }

    public abstract void d(@Nullable MutableLiveData<Boolean> mutableLiveData);
}
